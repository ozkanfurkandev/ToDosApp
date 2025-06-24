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
class DetailViewModel @Inject constructor(
    private val repository: ToDoRepository
) : ViewModel() {
    
    private val _toDo = MutableStateFlow<ToDo?>(null)
    val toDo: StateFlow<ToDo?> = _toDo.asStateFlow()
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    
    private val _isSuccess = MutableStateFlow(false)
    val isSuccess: StateFlow<Boolean> = _isSuccess.asStateFlow()
    
    fun loadToDo(id: Int) {
        _isLoading.value = true
        viewModelScope.launch {
            try {
                val toDo = repository.getToDoById(id)
                _toDo.value = toDo
            } catch (e: Exception) {
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun updateToDo(name: String) {
        val currentToDo = _toDo.value ?: return
        if (name.trim().isEmpty()) {
            return
        }
        
        _isLoading.value = true
        viewModelScope.launch {
            try {
                val updatedToDo = currentToDo.copy(name = name.trim())
                repository.updateToDo(updatedToDo)
                _toDo.value = updatedToDo
                _isSuccess.value = true
            } catch (e: Exception) {
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun deleteToDo() {
        val currentToDo = _toDo.value ?: return
        
        _isLoading.value = true
        viewModelScope.launch {
            try {
                repository.deleteToDo(currentToDo)
                _isSuccess.value = true
            } catch (e: Exception) {
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun resetSuccess() {
        _isSuccess.value = false
    }
} 