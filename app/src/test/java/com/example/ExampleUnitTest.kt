package com.example

import com.example.data.CreatorPlaybookData
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {
    @Test
    fun playbookHasTenVideoIdeas() {
        assertEquals(10, CreatorPlaybookData.tenVideoIdeas.size)
        assertTrue(CreatorPlaybookData.strategyPlaybook.isNotEmpty())
    }

    @Test
    fun titleAnalyzerScoresWellFormattedDevotionalTitleHigher() {
        val weak = CreatorPlaybookData.analyzeTitle("Test video")
        val strong = CreatorPlaybookData.analyzeTitle(
            "Sanwariya Seth Mandphiya: Why Lakhs Offer Business Partnership"
        )
        assertTrue(strong.score > weak.score)
        assertTrue(strong.score >= 80)
    }
}
