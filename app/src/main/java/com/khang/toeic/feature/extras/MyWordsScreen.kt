package com.khang.toeic.feature.extras

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import com.khang.toeic.R
import com.khang.toeic.core.data.MyWordsRepository
import com.khang.toeic.core.data.VocabStudyRepository
import com.khang.toeic.core.designsystem.component.BackTopBar
import com.khang.toeic.core.model.VocabItem
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MyWordsViewModel @Inject constructor(
    private val repository: MyWordsRepository,
    private val cards: VocabStudyRepository,
) : ViewModel() {
    val words: StateFlow<List<VocabItem>?> = repository.observe()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    /** Bundled words spelled like the one being typed. */
    private val _existing = MutableStateFlow<List<VocabItem>>(emptyList())
    val existing: StateFlow<List<VocabItem>> = _existing
    private var lookupJob: Job? = null

    fun lookup(word: String) {
        lookupJob?.cancel()
        lookupJob = viewModelScope.launch {
            delay(250)
            _existing.value = repository.findExisting(word).filter { it.topic != MyWordsRepository.TOPIC }
        }
    }

    fun add(word: String, meaning: String, pos: String, example: String, exampleVi: String) {
        viewModelScope.launch { repository.add(word, meaning, pos, example, exampleVi) }
    }

    fun addExisting(id: String) {
        viewModelScope.launch { cards.add(id) }
    }

    fun delete(id: String) {
        viewModelScope.launch { repository.delete(id) }
    }

    fun resetLookup() {
        _existing.value = emptyList()
    }
}

@Composable
fun MyWordsScreen(onBack: () -> Unit, onOpenWord: (String) -> Unit, viewModel: MyWordsViewModel = hiltViewModel()) {
    val words by viewModel.words.collectAsStateWithLifecycle()
    var adding by rememberSaveable { mutableStateOf(false) }
    val snackbar = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val addedText = stringResource(R.string.mywords_added)
    Scaffold(
        topBar = { BackTopBar(stringResource(R.string.mywords_title), onBack) },
        snackbarHost = { SnackbarHost(snackbar) },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { adding = true },
                icon = { Icon(painterResource(R.drawable.ic_playlist_add), null) },
                text = { Text(stringResource(R.string.mywords_add)) },
            )
        },
    ) { padding ->
        val list = words
        if (list == null) {
            Loading(Modifier.padding(padding))
            return@Scaffold
        }
        LazyColumn(
            Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 96.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            item {
                Text(stringResource(R.string.mywords_sub), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            if (list.isEmpty()) {
                item { Text(stringResource(R.string.mywords_empty), style = MaterialTheme.typography.bodyLarge, modifier = Modifier.padding(vertical = 24.dp)) }
            }
            items(list, key = { it.id }) { w ->
                Card(onClick = { onOpenWord(w.id) }, modifier = Modifier.fillMaxWidth()) {
                    Row(Modifier.padding(start = 16.dp, top = 8.dp, bottom = 8.dp, end = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text("${w.word} (${w.pos})", style = MaterialTheme.typography.titleSmall)
                            Text(w.meaningVi, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        IconButton(onClick = { viewModel.delete(w.id) }) {
                            Icon(painterResource(R.drawable.ic_delete), stringResource(R.string.mywords_delete))
                        }
                    }
                }
            }
        }
    }
    if (adding) {
        AddWordDialog(
            viewModel = viewModel,
            onDismiss = {
                adding = false
                viewModel.resetLookup()
            },
            onAdded = {
                adding = false
                viewModel.resetLookup()
                scope.launch { snackbar.showSnackbar(addedText) }
            },
        )
    }
}

@Composable
private fun AddWordDialog(viewModel: MyWordsViewModel, onDismiss: () -> Unit, onAdded: () -> Unit) {
    var word by rememberSaveable { mutableStateOf("") }
    var meaning by rememberSaveable { mutableStateOf("") }
    var pos by rememberSaveable { mutableStateOf("") }
    var example by rememberSaveable { mutableStateOf("") }
    var exampleVi by rememberSaveable { mutableStateOf("") }
    val existing by viewModel.existing.collectAsStateWithLifecycle()
    LaunchedEffect(word) { viewModel.lookup(word) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(R.string.mywords_add)) },
        text = {
            Column(Modifier.verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(word, { word = it }, label = { Text(stringResource(R.string.mywords_word)) }, singleLine = true, modifier = Modifier.fillMaxWidth())
                if (existing.isNotEmpty()) {
                    Text(stringResource(R.string.mywords_exists), style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                    existing.take(3).forEach { v ->
                        Card(Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(10.dp)) {
                                Text("${v.word} (${v.pos}): ${v.meaningVi}", style = MaterialTheme.typography.bodyMedium)
                                OutlinedButton(onClick = {
                                    viewModel.addExisting(v.id)
                                    onAdded()
                                }) { Text(stringResource(R.string.mywords_add_existing)) }
                            }
                        }
                    }
                }
                OutlinedTextField(meaning, { meaning = it }, label = { Text(stringResource(R.string.mywords_meaning)) }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(pos, { pos = it }, label = { Text(stringResource(R.string.mywords_pos)) }, singleLine = true, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(example, { example = it }, label = { Text(stringResource(R.string.mywords_example)) }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(exampleVi, { exampleVi = it }, label = { Text(stringResource(R.string.mywords_example_vi)) }, modifier = Modifier.fillMaxWidth())
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    viewModel.add(word, meaning, pos, example, exampleVi)
                    onAdded()
                },
                enabled = word.isNotBlank() && meaning.isNotBlank(),
            ) { Text(stringResource(R.string.mywords_save)) }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text(stringResource(R.string.cancel)) } },
    )
}
