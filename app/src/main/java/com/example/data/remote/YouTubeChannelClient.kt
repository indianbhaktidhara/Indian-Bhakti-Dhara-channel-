package com.example.data.remote

import com.example.data.model.BhaktiVideo
import com.example.data.model.ChannelInfo
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import org.xmlpull.v1.XmlPullParser
import org.xmlpull.v1.XmlPullParserFactory
import java.io.StringReader
import java.text.SimpleDateFormat
import java.util.Locale
import java.util.TimeZone
import java.util.concurrent.TimeUnit

data class YouTubeSyncResult(
    val channelInfo: ChannelInfo,
    val videos: List<BhaktiVideo>
)

class YouTubeChannelClient(
    private val client: OkHttpClient = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(15, TimeUnit.SECONDS)
        .followRedirects(true)
        .build()
) {
    companion object {
        const val CHANNEL_HANDLE = "@indianbhaktidhara"
        const val CHANNEL_URL = "https://www.youtube.com/@indianbhaktidhara"
        const val SUBSCRIBE_URL = "https://www.youtube.com/@indianbhaktidhara?sub_confirmation=1"
        private const val USER_AGENT =
            "Mozilla/5.0 (Linux; Android 14; Pixel 8) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/126.0.0.0 Mobile Safari/537.36"

        private val CHANNEL_ID_PATTERNS = listOf(
            Regex("""feeds/videos\.xml\?channel_id=(UC[A-Za-z0-9_-]{22})"""),
            Regex(""""externalId"\s*:\s*"(UC[A-Za-z0-9_-]{22})""""),
            Regex(""""channelId"\s*:\s*"(UC[A-Za-z0-9_-]{22})""""),
            Regex(""""browseId"\s*:\s*"(UC[A-Za-z0-9_-]{22})""""),
            Regex("""itemprop="channelId"\s+content="(UC[A-Za-z0-9_-]{22})"""")
        )
    }

    suspend fun fetchChannelFeed(knownChannelId: String? = null): Result<YouTubeSyncResult> =
        withContext(Dispatchers.IO) {
            runCatching {
                val resolvedId = knownChannelId?.takeIf { it.startsWith("UC") && it.length == 24 }
                    ?: resolveChannelId()
                    ?: error("Could not resolve channel ID for $CHANNEL_HANDLE")

                val rssUrl = "https://www.youtube.com/feeds/videos.xml?channel_id=$resolvedId"
                val xmlBody = fetchText(rssUrl)
                parseAtomFeed(resolvedId, xmlBody)
            }
        }

    private fun resolveChannelId(): String? {
        val candidateUrls = listOf(
            CHANNEL_URL,
            "$CHANNEL_URL/videos"
        )
        for (url in candidateUrls) {
            val html = runCatching { fetchText(url) }.getOrNull() ?: continue
            for (pattern in CHANNEL_ID_PATTERNS) {
                val match = pattern.find(html)
                if (match != null) {
                    return match.groupValues[1]
                }
            }
        }
        return null
    }

    private fun fetchText(url: String): String {
        val request = Request.Builder()
            .url(url)
            .header("User-Agent", USER_AGENT)
            .header("Accept-Language", "en-US,en;q=0.9,hi;q=0.8")
            .build()

        client.newCall(request).execute().use { response ->
            if (!response.isSuccessful) {
                error("HTTP ${response.code} while requesting $url")
            }
            return response.body?.string() ?: error("Empty response body from $url")
        }
    }

    private fun parseAtomFeed(channelId: String, xml: String): YouTubeSyncResult {
        val factory = XmlPullParserFactory.newInstance().apply {
            isNamespaceAware = true
        }
        val parser = factory.newPullParser()
        parser.setInput(StringReader(xml))

        var channelTitle = "Indian Bhakti Dhara"
        val videos = mutableListOf<BhaktiVideo>()

        var inEntry = false
        var videoId = ""
        var title = ""
        var description = ""
        var publishedIso = ""
        var thumbnailUrl = ""
        var watchUrl = ""
        var viewCount = 0L

        var eventType = parser.eventType
        while (eventType != XmlPullParser.END_DOCUMENT) {
            when (eventType) {
                XmlPullParser.START_TAG -> {
                    val tagName = parser.name
                    when (tagName) {
                        "entry" -> {
                            inEntry = true
                            videoId = ""
                            title = ""
                            description = ""
                            publishedIso = ""
                            thumbnailUrl = ""
                            watchUrl = ""
                            viewCount = 0L
                        }
                        "title" -> {
                            val text = parser.nextText().trim()
                            if (inEntry) {
                                title = text
                            } else if (text.isNotBlank()) {
                                channelTitle = text
                            }
                        }
                        "videoId" -> if (inEntry) {
                            videoId = parser.nextText().trim()
                        }
                        "published" -> if (inEntry) {
                            publishedIso = parser.nextText().trim()
                        }
                        "description" -> if (inEntry) {
                            description = parser.nextText().trim()
                        }
                        "link" -> if (inEntry) {
                            val rel = parser.getAttributeValue(null, "rel")
                            val href = parser.getAttributeValue(null, "href").orEmpty()
                            if (rel == "alternate" && href.isNotBlank()) {
                                watchUrl = href
                            }
                        }
                        "thumbnail" -> if (inEntry) {
                            val url = parser.getAttributeValue(null, "url").orEmpty()
                            if (url.isNotBlank()) {
                                thumbnailUrl = url
                            }
                        }
                        "statistics" -> if (inEntry) {
                            val viewsAttr = parser.getAttributeValue(null, "views")
                            viewCount = viewsAttr?.toLongOrNull() ?: 0L
                        }
                    }
                }
                XmlPullParser.END_TAG -> {
                    if (parser.name == "entry" && inEntry) {
                        inEntry = false
                        if (videoId.isNotBlank() && title.isNotBlank()) {
                            val resolvedThumb = thumbnailUrl.ifBlank {
                                "https://i.ytimg.com/vi/$videoId/hqdefault.jpg"
                            }
                            val resolvedWatch = watchUrl.ifBlank {
                                "https://www.youtube.com/watch?v=$videoId"
                            }
                            val isShort = title.contains("#short", ignoreCase = true) ||
                                description.contains("#short", ignoreCase = true) ||
                                resolvedWatch.contains("/shorts/", ignoreCase = true)
                            videos.add(
                                BhaktiVideo(
                                    videoId = videoId,
                                    title = title,
                                    description = description,
                                    publishedIso = publishedIso,
                                    publishedEpochMillis = parseIsoTimestamp(publishedIso),
                                    thumbnailUrl = resolvedThumb,
                                    watchUrl = resolvedWatch,
                                    viewCount = viewCount,
                                    category = classifyVideo(title, description, isShort),
                                    isShort = isShort
                                )
                            )
                        }
                    }
                }
            }
            eventType = parser.next()
        }

        val info = ChannelInfo(
            handle = CHANNEL_HANDLE,
            channelId = channelId,
            channelTitle = channelTitle,
            channelUrl = CHANNEL_URL,
            lastSyncedAt = System.currentTimeMillis()
        )
        return YouTubeSyncResult(channelInfo = info, videos = videos)
    }

    private fun classifyVideo(title: String, description: String, isShort: Boolean): String {
        val text = "$title $description".lowercase(Locale.ROOT)
        return when {
            text.contains("sanwariya") || text.contains("sawariya") ||
                text.contains("mandphiya") || text.contains("krishna") ||
                text.contains("shyam") || text.contains("radha") -> "Sanwariya Seth"
            text.contains("shiv") || text.contains("mahadev") ||
                text.contains("panchakritya") || text.contains("bholenath") ||
                text.contains("om namah") -> "Shiva & Philosophy"
            text.contains("hanuman") || text.contains("ram") ||
                text.contains("chalisa") || text.contains("ayodhya") -> "Hanuman & Ram"
            text.contains("aarti") || text.contains("ganesh") || isShort -> "Aarti & Shorts"
            else -> "Life & Wisdom"
        }
    }

    private fun parseIsoTimestamp(iso: String): Long {
        if (iso.isBlank()) return 0L
        val normalized = iso.replace("Z", "+0000").replace(Regex("([+-]\\d{2}):(\\d{2})$"), "$1$2")
        val patterns = listOf(
            "yyyy-MM-dd'T'HH:mm:ssZ",
            "yyyy-MM-dd'T'HH:mm:ss.SSSZ"
        )
        for (pattern in patterns) {
            runCatching {
                val sdf = SimpleDateFormat(pattern, Locale.US).apply {
                    timeZone = TimeZone.getTimeZone("UTC")
                }
                return sdf.parse(normalized)?.time ?: 0L
            }
        }
        return 0L
    }
}
