/**
 * Copyright (C) 2026 Dr. David H. Akehurst (http://dr.david.h.akehurst.net)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *         http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package net.akehurst.language.editor.common

import net.akehurst.language.issues.api.LanguageIssue

/**
 * The text an editor shows for [issue]: [text] (by default the issue's message),
 * followed by the issue's hint on the next line when it has one (David, 26 Dec 2026).
 */
fun issueDisplayText(issue: LanguageIssue, text: String = issue.message): String = when (val hint = issue.hint) {
    null -> text
    else -> "$text\n$hint"
}
