package com.example.todosapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todosapp.data.entity.ToDo
import com.example.todosapp.data.repository.ToDoRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val repository: ToDoRepository
) : ViewModel() {
    
    private val _toDos = MutableStateFlow<List<ToDo>>(emptyList())
    val toDos: StateFlow<List<ToDo>> = _toDos.asStateFlow()
    
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()
    
    init {
        loadToDos()
    }
    
    fun loadToDos() {
        viewModelScope.launch {
            repository.getAllToDos().collect { toDoList ->
                _toDos.value = toDoList
            }
        }
    }
    
    fun searchToDos(query: String) {
        _searchQuery.value = query
        viewModelScope.launch {
            if (query.isEmpty()) {
                repository.getAllToDos().collect { toDoList ->
                    _toDos.value = toDoList
                }
            } else {
                repository.searchToDos(query).collect { toDoList ->
                    _toDos.value = toDoList
                }
            }
        }
    }
    
    fun deleteToDo(toDo: ToDo) {
        viewModelScope.launch {
            repository.deleteToDo(toDo)
        }
    }
}