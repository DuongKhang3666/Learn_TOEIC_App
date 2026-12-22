package com.khang.toeic.feature.questiontools

import com.khang.toeic.core.designsystem.theme.IpaTextStyle
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.khang.toeic.R

/** Text whose words can be tapped to look them up (practice/review only, never in exam mode). */
@Composable
fun LookupText(
    text: AnnotatedString,
    style: TextStyle,
    onLookup: ((String) -> Unit)?,
    modifier: Modifier = Modifier,
) {
    if (onLookup == null) {
        Text(text, style = style, modifier = modifier)
        return
    }
    var layout by remember { mutableStateOf<TextLayoutResult?>(null) }
    Text(
        text,
        style = style,
        onTextLayout = { layout = it },
        modifier = modifier.pointerInput(text) {
            detectTapGestures { position ->
                val offset = layout?.getOffsetForPosition(position) ?: return@detectTapGestures
                wordAt(text.text, offset)?.let(onLookup)
            }
        },
    )
}

/** The English word around [offset] (letters, inner apostrophes and hyphens), or null. */
internal fun wordAt(text: String, offset: Int): String? {
    fun isWordChar(c: Char) = c.isLetter() || c == '\'' || c == '’' || c == '-'
    if (text.isEmpty()) return null
    var i = offset.coerceIn(0, text.length - 1)
    if (!isWordChar(text[i]) && i > 0 && isWordChar(text[i - 1])) i -= 1
    if (!isWordChar(text[i])) return null
    var start = i
    var end = i + 1
    while (start > 0 && isWordChar(text[start - 1])) start--
    while (end < text.length && isWordChar(text[end])) end++
    return text.substring(start, end).trim('\'', '’', '-').takeIf { w -> w.any { it.isLetter() } }
}

/** Dialogs/sheets of [QuestionToolsViewModel]; place once per screen. */
@Composable
fun QuestionToolsHost(viewModel: QuestionToolsViewModel) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    state.editor?.let { editor ->
        BookmarkNoteDialog(
            editor = editor,
            onSave = viewModel::saveBookmark,
            onRemove = viewModel::removeBookmark,
            onDismiss = viewModel::dismissEditor,
        )
    }
    state.lookup?.let { lookup ->
        LookupSheet(lookup, onAdd = viewModel::addToNotebook, onDismiss = viewModel::dismissLookup)
    }
}

@Composable
private fun BookmarkNoteDialog(
    editor: BookmarkEditor,
    onSave: (String) -> Unit,
    onRemove: () -> Unit,
    onDismiss: () -> Unit,
) {
    var note by rememberSaveable(editor.questionId) { mutableStateOf(editor.note) }
    AlertDialog(
        onDismissRequest = onDismiss,
        icon = { Icon(painterResource(R.drawable.ic_bookmark), contentDescription = null) },
        title = { Text(stringResource(if (editor.exists) R.string.bookmark_note else R.string.bookmark_add)) },
        text = {
            OutlinedTextField(
                value = note,
                onValueChange = { note = it.take(500) },
                label = { Text(stringResource(R.string.bookmark_note)) },
                placeholder = { Text(stringResource(R.string.bookmark_note_hint)) },
                minLines = 2,
                modifier = Modifier.fillMaxWidth(),
            )
        },
        confirmButton = { TextButton(onClick = { onSave(note) }) { Text(stringResource(R.string.save)) } },
        dismissButton = {
            if (editor.exists) {
                TextButton(onClick = onRemove) {
                    Text(stringResource(R.string.bookmark_remove), color = MaterialTheme.colorScheme.error)
                }
            } else {
                TextButton(onClick = onDismiss) { Text(stringResource(R.string.cancel)) }
            }
        },
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun LookupSheet(lookup: LookupUi, onAdd: () -> Unit, onDismiss: () -> Unit) {
    ModalBottomSheet(onDismissRequest = onDismiss) {
        Column(
            Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .padding(bottom = 24.dp)
                .navigationBarsPadding(),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            val item = lookup.item
            when {
                lookup.loading -> CircularProgressIndicator(Modifier.align(Alignment.CenterHorizontally))
                item == null -> Text(stringResource(R.string.lookup_not_found, lookup.word), style = MaterialTheme.typography.bodyLarge)
                else -> {
                    Row(verticalAlignment = Alignment.Bottom, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(item.word, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                        Text(item.pos, style = MaterialTheme.typography.bodyMedium, fontStyle = FontStyle.Italic)
                    }
                    (item.ipaUs ?: item.ipaUk)?.let {
                        Text(it, style = MaterialTheme.typography.bodyMedium.merge(IpaTextStyle), color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Text(item.meaningVi, style = MaterialTheme.typography.titleMedium)
                    item.definitionEn?.let { Text(it, style = MaterialTheme.typography.bodyMedium) }
                    item.exampleEn?.let { Text("“$it”", style = MaterialTheme.typography.bodyMedium, fontStyle = FontStyle.Italic) }
                    item.exampleVi?.let {
                        Text(it, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    if (item.collocations.isNotEmpty()) {
                        Text(item.collocations.joinToString(" · "), style = MaterialTheme.typography.bodySmall)
                    }
                    if (lookup.inNotebook) {
                        OutlinedButton(onClick = {}, enabled = false, modifier = Modifier.fillMaxWidth()) {
                            Icon(painterResource(R.drawable.ic_check), contentDescription = null, modifier = Modifier.size(18.dp))
                            Text(stringResource(R.string.lookup_added), modifier = Modifier.padding(start = 8.dp))
                        }
                    } else {
                        Button(onClick = onAdd, modifier = Modifier.fillMaxWidth()) {
                            Icon(painterResource(R.drawable.ic_add), contentDescription = null, modifier = Modifier.size(18.dp))
                            Text(stringResource(R.string.lookup_add), modifier = Modifier.padding(start = 8.dp))
                        }
                    }
                }
            }
        }
    }
}
