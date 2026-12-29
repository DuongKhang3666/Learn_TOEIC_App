package com.khang.toeic.feature.extras

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import com.khang.toeic.R
import com.khang.toeic.core.data.ExtrasRepository
import com.khang.toeic.core.designsystem.component.BackTopBar
import com.khang.toeic.core.designsystem.component.staggeredEnter
import com.khang.toeic.core.model.GuideBlock
import com.khang.toeic.core.model.GuideSection
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GuideViewModel @Inject constructor(extras: ExtrasRepository) : ViewModel() {
    private val _sections = MutableStateFlow<List<GuideSection>?>(null)
    val sections: StateFlow<List<GuideSection>?> = _sections

    init {
        viewModelScope.launch { _sections.value = extras.guide() }
    }
}

/** In-app guide (guide.json, shared with the web version). [onGo] opens a screen by target key. */
@Composable
fun GuideScreen(onBack: () -> Unit, onGo: (String) -> Unit, viewModel: GuideViewModel = hiltViewModel()) {
    val sections by viewModel.sections.collectAsStateWithLifecycle()
    Scaffold(topBar = { BackTopBar(stringResource(R.string.guide_title), onBack) }) { padding ->
        val list = sections
        if (list == null) {
            Loading(Modifier.padding(padding))
            return@Scaffold
        }
        LazyColumn(
            Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            itemsIndexed(list, key = { _, s -> s.id }) { i, s ->
                GuideCard(s, initiallyOpen = i == 0, onGo = onGo, modifier = Modifier.staggeredEnter(i))
            }
        }
    }
}

@Composable
private fun GuideCard(section: GuideSection, initiallyOpen: Boolean, onGo: (String) -> Unit, modifier: Modifier = Modifier) {
    var open by rememberSaveable(section.id) { mutableStateOf(initiallyOpen) }
    val turn by animateFloatAsState(if (open) 180f else 0f, label = "chevron")
    Card(onClick = { open = !open }, modifier = modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(section.title, style = MaterialTheme.typography.titleMedium)
                    Text(section.sub, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Icon(painterResource(R.drawable.ic_expand_more), null, Modifier.rotate(turn))
            }
            AnimatedVisibility(open) {
                Column(Modifier.padding(top = 12.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    section.blocks.forEach { GuideBlockView(it, onGo) }
                }
            }
        }
    }
}

@Composable
private fun GuideBlockView(block: GuideBlock, onGo: (String) -> Unit) {
    block.p?.let { Text(it, style = MaterialTheme.typography.bodyMedium) }
    block.steps?.forEachIndexed { i, step ->
        Row {
            Text("${i + 1}.", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold, modifier = Modifier.width(24.dp))
            Text(step, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
        }
    }
    block.list?.forEach { pair ->
        Column {
            Text(pair.getOrElse(0) { "" }, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
            Text(pair.getOrElse(1) { "" }, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
    block.go?.forEach { link ->
        OutlinedCard(onClick = { onGo(link.getOrElse(2) { "" }) }, modifier = Modifier.fillMaxWidth()) {
            Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(link.getOrElse(0) { "" }, style = MaterialTheme.typography.titleSmall)
                    link.getOrNull(1)?.takeIf { it.isNotBlank() }?.let {
                        Text(it, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
                Spacer(Modifier.width(8.dp))
                Icon(painterResource(R.drawable.ic_chevron_right), null)
            }
        }
    }
}
