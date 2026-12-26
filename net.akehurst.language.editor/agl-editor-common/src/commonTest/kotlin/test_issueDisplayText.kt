package net.akehurst.language.editor.common

import net.akehurst.kotlinx.issues.api.IssueCode
import net.akehurst.language.issues.api.LanguageIssue
import net.akehurst.language.issues.api.LanguageIssueKind
import net.akehurst.language.issues.api.LanguageProcessorPhase
import kotlin.test.Test
import kotlin.test.assertEquals

class test_issueDisplayText {

    @Test
    fun no_hint__message_only() {
        val issue = LanguageIssue(LanguageIssueKind.ERROR, LanguageProcessorPhase.SEMANTIC_ANALYSIS, null, null, "Cannot find 'x'")
        assertEquals("Cannot find 'x'", issueDisplayText(issue))
    }

    @Test
    fun hint__on_next_line() {
        val issue = LanguageIssue(LanguageIssueKind.ERROR, LanguageProcessorPhase.PARSE, null, IssueCode("PRS-001"), "Failed to match", "Possible fix: insert ';'")
        assertEquals("Failed to match\nPossible fix: insert ';'", issueDisplayText(issue))
    }

    @Test
    fun given_text__hint_on_next_line() {
        val issue = LanguageIssue(LanguageIssueKind.ERROR, LanguageProcessorPhase.PARSE, null, IssueCode("PRS-001"), "Failed to match", "Possible fix: insert ';'")
        assertEquals("Parse Error, expected: [';']\nPossible fix: insert ';'", issueDisplayText(issue, "Parse Error, expected: [';']"))
    }
}
