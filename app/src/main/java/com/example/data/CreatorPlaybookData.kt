package com.example.data

data class VideoTopicIdea(
    val id: String,
    val title: String,
    val format: String,
    val pillar: String,
    val hook: String,
    val whyItWorks: String,
    val thumbnailTip: String
)

data class StrategyPlaybookItem(
    val id: String,
    val area: String,
    val diagnosis: String,
    val actionPlan: String,
    val impactLabel: String
)

data class SacredMantra(
    val id: String,
    val deity: String,
    val title: String,
    val sanskritText: String,
    val transliteration: String,
    val meaning: String
)

data class SacredReading(
    val id: String,
    val title: String,
    val subtitle: String,
    val searchKeyword: String,
    val body: String
)

data class TitleAnalysisResult(
    val score: Int,
    val lengthStatus: String,
    val strengthTags: List<String>,
    val improvements: List<String>,
    val suggestedRewrites: List<String>
)

object CreatorPlaybookData {

    val mantras = listOf(
        SacredMantra(
            id = "shiva",
            deity = "Lord Shiva",
            title = "Panchakshari Mantra",
            sanskritText = "ॐ नमः शिवाय",
            transliteration = "Om Namah Shivaya",
            meaning = "I bow to the auspicious inner Self and the five cosmic acts (Panchakritya) of Lord Shiva."
        ),
        SacredMantra(
            id = "sanwariya",
            deity = "Sanwariya Seth",
            title = "Shyam Vandana",
            sanskritText = "ॐ श्री सांवरिया सेठाय नमः",
            transliteration = "Om Shri Sanwariya Sethaya Namah",
            meaning = "Salutations to Sanwariya Seth of Mandphiya Dham, the divine guardian of devotees' faith."
        ),
        SacredMantra(
            id = "ganesh",
            deity = "Lord Ganesha",
            title = "Ganapati Mool Mantra",
            sanskritText = "ॐ गं गणपतये नमः",
            transliteration = "Om Gam Ganapataye Namah",
            meaning = "I invoke Lord Ganesha, remover of obstacles and harbinger of auspicious beginnings."
        ),
        SacredMantra(
            id = "hanuman",
            deity = "Lord Hanuman",
            title = "Sankat Mochan Dhyan",
            sanskritText = "ॐ हं हनुमते नमः",
            transliteration = "Om Ham Hanumate Namah",
            meaning = "Salutations to Maruti Nandan for fearless devotion, clarity, and inner strength."
        ),
        SacredMantra(
            id = "ram",
            deity = "Shri Ram",
            title = "Ram Tarak Mantra",
            sanskritText = "श्री राम जय राम जय जय राम",
            transliteration = "Shri Ram Jai Ram Jai Jai Ram",
            meaning = "Victory to Lord Rama, embodiment of Dharma, compassion, and Ram Rajya."
        )
    )

    val sacredReadings = listOf(
        SacredReading(
            id = "panchakritya",
            title = "Shiva Panchakritya (5 Cosmic Acts)",
            subtitle = "Creation, Preservation, Dissolution, Concealment & Grace",
            searchKeyword = "Shiv",
            body = "In Shaiva Siddhanta, Lord Shiva performs five eternal acts: Srishti (Creation from the Damaru), Sthiti (Preservation), Samhara (Transformation through fire), Tirobhava (Maya/Veiling so souls learn), and Anugraha (Divine Grace leading to liberation). Contemplating Panchakritya turns fear of change into surrender."
        ),
        SacredReading(
            id = "sanwariya_dham",
            title = "Shri Sanwariya Seth (Mandphiya)",
            subtitle = "The Divine Partner of Devotees in Chittorgarh",
            searchKeyword = "Sanwariya",
            body = "Located in Mandphiya (Chittorgarh, Rajasthan), Shri Sanwariya Sethji is revered as the 'Seth of Seths'. Devotees offer a share of their honest work and seek blessings before new journeys, trusting that Krishna balances every karmic ledger with grace."
        ),
        SacredReading(
            id = "ganesh_aarti",
            title = "Sukhkarta Dukhharta — Ganesh Aarti",
            subtitle = "Morning Serenity & Sankat Nashan",
            searchKeyword = "Ganesh",
            body = "Sukhkarta Dukhharta Varta Vighnachi, Nurvi Purvi Prem Krupa Jayachi...\nSarvangi Sundar Uti Shendurachi, Kanthi Jhalke Mal Muktafalanchi.\n\nMeaning: Giver of joy, remover of sorrow and obstacles; adorned with sacred sindoor and radiant pearls, we bow in morning stillness."
        ),
        SacredReading(
            id = "hanuman_wisdom",
            title = "Hanuman Chalisa — Hidden Psychology",
            subtitle = "Buddhihin Tanu Janike to Sankat Kate Mite Sab Peera",
            searchKeyword = "Hanuman",
            body = "Tulsidas begins the Chalisa by acknowledging human limitation ('Buddhihin') and asking for Buddhi (discernment) and Vidya (wisdom) before strength. Hanuman represents selfless action (Seva) anchored in Ram-naam—a direct antidote to modern burnout."
        )
    )

    val tenVideoIdeas = listOf(
        VideoTopicIdea(
            id = "idea_1",
            title = "Sanwariya Seth Mandphiya: 5 Untold Miracles & The True Story of Bholaram",
            format = "Long-form (8–12 min)",
            pillar = "Sanwariya Seth",
            hook = "Open in 0:05 with why traders make Krishna their official business partner in Mandphiya.",
            whyItWorks = "Sanwariya Seth searches spike heavily around Ekadashi & Shukla Paksha; storytelling + temple history earns high watch time.",
            thumbnailTip = "Dark temple aura + glowing Sanwariya Seth darshan + 3-word Hindi/English hook: 'MANDPHIYA MYSTERY'."
        ),
        VideoTopicIdea(
            id = "idea_2",
            title = "Shiva's Panchakritya Decoded: The 5 Cosmic Acts That Control Your Life",
            format = "Long-form (7–10 min)",
            pillar = "Shiva & Philosophy",
            hook = "Show the Damaru and Agni symbol: 'Every rise and fall in your career follows these 5 laws of Mahadev.'",
            whyItWorks = "Deepens your existing Panchakritya theme for younger spiritual seekers who love visual philosophy.",
            thumbnailTip = "Minimalist Nataraja / Trishul silhouette with 5 glowing Sanskrit icons."
        ),
        VideoTopicIdea(
            id = "idea_3",
            title = "5-Minute Morning Ganesh Aarti + Mantra Loop for Peace Before Work",
            format = "Audio-Visual Loop + 60s Short",
            pillar = "Aarti & Shorts",
            hook = "Start immediately with bell chime + diya close-up—zero intro talk.",
            whyItWorks = "Morning Aarti viewers replay the same video daily, boosting session time and returning-viewer metrics.",
            thumbnailTip = "Warm glowing diya + Ganesha idol + clean badge 'MORNING PEACE 5 MIN'."
        ),
        VideoTopicIdea(
            id = "idea_4",
            title = "Why Hanuman Chalisa Starts With 'Buddhihin': The Secret Modern Minds Miss",
            format = "Long-form (6–9 min)",
            pillar = "Hanuman & Ram",
            hook = "Compare ego-driven hustle with Hanuman's calm surrender before crossing the ocean.",
            whyItWorks = "Line-by-line psychological breakdowns of Hanuman Chalisa consistently rank in evergreen Hindi/Hinglish search.",
            thumbnailTip = "Calm sunrise Hanuman silhouette + bold yellow text 'HIDDEN MEANING'."
        ),
        VideoTopicIdea(
            id = "idea_5",
            title = "Facing Layoffs & Career Fear? 3 Gita Verses That Reset Your Mind",
            format = "Long-form + 3 Shorts clips",
            pillar = "Life & Wisdom",
            hook = "Bridge your corporate commentary audience into Bhakti: 'When the job market shakes, here is Krishna's anchor.'",
            whyItWorks = "Unifies your corporate/life commentary and spiritual content instead of splitting your subscriber base.",
            thumbnailTip = "Split contrast: stressed office desk fading into calm golden Gita glow."
        ),
        VideoTopicIdea(
            id = "idea_6",
            title = "108 Om Namah Shivaya Chant — Pradosh & Somvar Meditation Session",
            format = "Long-form Meditation (18–25 min)",
            pillar = "Shiva & Philosophy",
            hook = "Display a visual 108-bead mala counter on screen so viewers chant along seamlessly.",
            whyItWorks = "High retention and repeat listens every Monday (Somvar) and Pradosh Vrat.",
            thumbnailTip = "Deep indigo-maroon sanctum + Rudraksha mala + '108 CHANTS'."
        ),
        VideoTopicIdea(
            id = "idea_7",
            title = "What Was Real 'Ram Rajya'? 5 Leadership & Governance Lessons From Valmiki Ramayana",
            format = "Long-form Essay (10 min)",
            pillar = "Hanuman & Ram",
            hook = "Move past slogans into actual verses from Ayodhya Kanda on justice, wealth, and empathy.",
            whyItWorks = "Builds authority and sparks thoughtful comments from educated viewers.",
            thumbnailTip = "Ancient scroll texture + Shri Ram bow silhouette + '5 TIMELESS LAWS'."
        ),
        VideoTopicIdea(
            id = "idea_8",
            title = "Mandphiya Se Khatu Shyam Tak: Why Devotees Call Krishna 'Seth' & 'Haare Ka Sahara'",
            format = "Long-form (8 min)",
            pillar = "Sanwariya Seth",
            hook = "Trace the Rajasthani Bhakti tradition connecting Sanwariya Seth and Khatu Shyamji.",
            whyItWorks = "Captures cross-interest audiences from two massive North Indian devotional pilgrimages.",
            thumbnailTip = "Dual temple shrine framing + warm gold border."
        ),
        VideoTopicIdea(
            id = "idea_9",
            title = "Evening Sandhya Aarti & Shankhnaad (60s Vertical Serenity Short)",
            format = "YouTube Short (45–58 sec)",
            pillar = "Aarti & Shorts",
            hook = "Pure temple bells, shankh sound, and slow-motion camphor flame at dusk.",
            whyItWorks = "Shorts act as top-of-funnel discovery; link the related full 10-min Aarti video in the Short's 'Related Video' field.",
            thumbnailTip = "High-contrast vertical frame with glowing camphor aarti thali."
        ),
        VideoTopicIdea(
            id = "idea_10",
            title = "Why 90% People Chant Mantras Wrong (And How Breath + Bhav Changes Everything)",
            format = "Long-form Guide (7 min)",
            pillar = "Life & Wisdom",
            hook = "Demonstrate mechanical fast chanting vs slow diaphragmatic Japa with meaning.",
            whyItWorks = "Curiosity-driven educational hook attracts new subscribers who practice daily puja.",
            thumbnailTip = "Close-up prayer beads + crisp 'STOP DOING THIS' / 'RIGHT WAY' contrast."
        )
    )

    val strategyPlaybook = listOf(
        StrategyPlaybookItem(
            id = "niche_focus",
            area = "1. Niche Coherence (Critical Algorithm Fix)",
            diagnosis = "Mixing pure devotional bhajans/aartis with unrelated corporate layoffs or YouTube creator commentary confuses YouTube's recommendation engine, lowering CTR among subscribers.",
            actionPlan = "Keep 100% of uploads under the Bhakti Dhara umbrella. Whenever you address modern career stress, layoffs, or creator burnout, frame it explicitly through Bhagavad Gita, Hanuman Chalisa, or Dharma wisdom.",
            impactLabel = "High Impact • CTR & Retention"
        ),
        StrategyPlaybookItem(
            id = "shorts_funnel",
            area = "2. Shorts-to-Long-Form Funnel",
            diagnosis = "Devotional Shorts (like Ganesh Aarti) bring fast views and reach, but Shorts viewers rarely convert to long-form watch hours without a bridge.",
            actionPlan = "For every 8–12 min Katha, Philosophy, or Mantra video, cut 2 vertical 45-second Shorts (a powerful quote or visual aarti moment) and attach the long video via YouTube Studio's 'Related Video' link.",
            impactLabel = "Subscriber Conversion"
        ),
        StrategyPlaybookItem(
            id = "title_packaging",
            area = "3. Bilingual Hinglish + Curiosity Packaging",
            diagnosis = "Purely poetic titles ('A Divine Moment of Serenity...') have low search volume and unclear value on a small phone screen.",
            actionPlan = "Front-load searchable deity/topic keywords in the first 40 characters, followed by a curiosity or emotional benefit hook (e.g., 'Sanwariya Seth Mandphiya: Why Lakhs Offer Business Partnership').",
            impactLabel = "Search + Browse Discovery"
        ),
        StrategyPlaybookItem(
            id = "cadence_calendar",
            area = "4. Sacred Weekly Cadence",
            diagnosis = "Sporadic uploads lose momentum between festivals.",
            actionPlan = "Lock a predictable rhythm tied to Hindu weekdays: Monday (Shiva Tattva / Panchakritya), Tuesday/Saturday (Hanuman Chalisa / Ram Katha), Wednesday (Ganesh Aarti Short), Friday/Ekadashi (Sanwariya Seth / Gita Wisdom).",
            impactLabel = "Returning Viewers"
        ),
        StrategyPlaybookItem(
            id = "community_engagement",
            area = "5. Comment & Community Tab Rituals",
            diagnosis = "Passive viewers watch and scroll away unless invited into devotional participation.",
            actionPlan = "Pin a devotional Sankalpa comment on every upload (e.g., 'Comment Jai Shri Sanwariya Seth if you watched till the end') and run weekly Community Polls asking which temple story or chalisa breakdown to cover next.",
            impactLabel = "2x–3x Comment Velocity"
        )
    )

    fun analyzeTitle(rawTitle: String): TitleAnalysisResult {
        val title = rawTitle.trim()
        if (title.isEmpty()) {
            return TitleAnalysisResult(
                score = 0,
                lengthStatus = "Enter a video title to score CTR potential",
                strengthTags = emptyList(),
                improvements = listOf("Include a deity/topic keyword in the first 35 characters."),
                suggestedRewrites = emptyList()
            )
        }

        var score = 38
        val strengths = mutableListOf<String>()
        val improvements = mutableListOf<String>()

        val len = title.length
        val lengthStatus = when {
            len in 42..68 -> {
                score += 20
                strengths += "Optimal mobile length ($len chars)"
                "Ideal length ($len chars — fits cleanly without truncation)"
            }
            len < 42 -> {
                score += 8
                improvements += "Too short ($len chars): add a specific curiosity hook or benefit."
                "Short ($len chars — room to add hook or keyword)"
            }
            else -> {
                score += 10
                improvements += "Long ($len chars): YouTube mobile truncates after ~65 chars; move key words earlier."
                "Long ($len chars — risk of mobile truncation)"
            }
        }

        val lower = title.lowercase()
        val deityKeywords = listOf(
            "shiv", "mahadev", "panchakritya", "sanwariya", "sawariya", "krishna",
            "ganesh", "ganpati", "hanuman", "chalisa", "ram", "gita", "aarti",
            "mantra", "bhajan", "mandphiya", "katha", "bhakti"
        )
        if (deityKeywords.any { lower.contains(it) }) {
            score += 18
            strengths += "Strong devotional search keyword"
        } else {
            improvements += "Include a clear devotional anchor (e.g., Shiv, Sanwariya Seth, Hanuman Chalisa, Ganesh Aarti)."
        }

        val hookSignals = listOf(
            "why", "secret", "untold", "meaning", "decoded", "miracle",
            "story", "how", "3 ", "5 ", "7 ", "108", "peace", "morning",
            "क्यों", "रहस्य", "कथा", "अर्थ", "चमत्कार"
        )
        if (hookSignals.any { lower.contains(it) }) {
            score += 14
            strengths += "Clear curiosity or utility hook"
        } else {
            improvements += "Add a curiosity/value trigger ('Why...', '5 Lessons...', 'Hidden Meaning', 'Story of...')."
        }

        if (title.contains(":") || title.contains("|") || title.contains("—") || title.contains("-")) {
            score += 10
            strengths += "Clean 2-part scannable structure"
        } else {
            improvements += "Use a ':' or '|' separator to split the Topic Keyword from the Curiosity Hook."
        }

        val finalScore = score.coerceIn(0, 100)
        val cleanTopic = title.replace(Regex("#\\w+"), "").trim().take(42)
        val rewrites = listOf(
            "$cleanTopic: Untold Spiritual Meaning & Story",
            "Why $cleanTopic Matters Today | Indian Bhakti Dhara",
            "$cleanTopic — 5 Sacred Insights for Peace & Devotion"
        )

        return TitleAnalysisResult(
            score = finalScore,
            lengthStatus = lengthStatus,
            strengthTags = strengths,
            improvements = improvements,
            suggestedRewrites = rewrites
        )
    }
}
