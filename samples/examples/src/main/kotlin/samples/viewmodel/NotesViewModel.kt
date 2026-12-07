package samples.viewmodel

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.input.clearText
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/** Everything the screen shows, in one immutable value. */
data class NotesUiState(
    val notes: List<Note> = emptyList(),
    val loading: Boolean = false,
)

data class Note(val id: Int, val text: String)

/** Where notes are stored. In an app: a database or a server. */
interface NotesRepository {
    suspend fun load(): List<Note>
    suspend fun save(notes: List<Note>)
}

/**
 * Holds the screen's state and does its work. It outlives the composables:
 * on Android it survives rotation, and its coroutines keep running while the screen is rebuilt.
 */
class NotesViewModel(private val repository: NotesRepository) : ViewModel() {

    // Private and changeable inside; public and read-only outside.
    private val _uiState = MutableStateFlow(NotesUiState(loading = true))
    val uiState: StateFlow<NotesUiState> = _uiState.asStateFlow()

    init {
        // viewModelScope is cancelled when the ViewModel is cleared.
        viewModelScope.launch {
            val notes = repository.load()
            _uiState.update { it.copy(notes = notes, loading = false) }
        }
    }

    /** Events from the screen: plain functions. */
    fun add(text: String) {
        if (text.isBlank()) return
        _uiState.update { state ->
            state.copy(notes = state.notes + Note(id = (state.notes.maxOfOrNull { it.id } ?: 0) + 1, text = text))
        }
        viewModelScope.launch { repository.save(_uiState.value.notes) }
    }

    fun delete(id: Int) {
        _uiState.update { state -> state.copy(notes = state.notes.filterNot { it.id == id }) }
        viewModelScope.launch { repository.save(_uiState.value.notes) }
    }
}

/** The screen's entry point: gets the ViewModel and passes state and events down. */
@Composable
fun NotesRoute(repository: NotesRepository) {
    // Created on first use, then the same instance until its owner is cleared.
    val viewModel = viewModel { NotesViewModel(repository) }
    // Collects only while the screen is visible.
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    NotesScreen(
        uiState = uiState,
        onAdd = viewModel::add,
        onDelete = viewModel::delete,
    )
}

/** The UI itself. It knows nothing about the ViewModel, so it is easy to preview and test. */
@Composable
fun NotesScreen(uiState: NotesUiState, onAdd: (String) -> Unit, onDelete: (Int) -> Unit) {
    val newNote = rememberTextFieldState()
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Notes", style = MaterialTheme.typography.headlineSmall)
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(state = newNote, label = { Text("New note") }, modifier = Modifier.weight(1f))
            FilledIconButton(onClick = {
                onAdd(newNote.text.toString())
                newNote.clearText()
            }) { Icon(Icons.Filled.Add, "Add") }
        }
        if (uiState.loading) {
            LinearProgressIndicator(Modifier.fillMaxWidth())
        }
        LazyColumn {
            items(uiState.notes, key = { it.id }) { note ->
                ListItem(
                    headlineContent = { Text(note.text) },
                    trailingContent = {
                        IconButton(onClick = { onDelete(note.id) }) { Icon(Icons.Filled.Delete, "Delete") }
                    },
                )
            }
        }
    }
}

/* ---------------- Only for the picture ---------------- */

private class SampleRepository : NotesRepository {
    override suspend fun load() = listOf(Note(1, "Buy oat milk"), Note(2, "Call Ada about Friday"), Note(3, "Book train tickets"))
    override suspend fun save(notes: List<Note>) {}
}

// example: viewmodel.notes
// title: A notes screen whose state lives in a NotesViewModel
@Composable
fun ViewModelNotes() {
    Box(Modifier.width(360.dp).height(380.dp)) { NotesRoute(SampleRepository()) }
}
