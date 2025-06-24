package com.example.todosapp.data.repository

import com.example.todosapp.data.dao.ToDoDao
import com.example.todosapp.data.entity.ToDo
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ToDoRepository @Inject constructor(
    private val toDoDao: ToDoDao
) {
    
    fun getAllToDos(): Flow<List<ToDo>> {
        return toDoDao.getAllToDos()
    }
    
    fun searchToDos(searchQuery: String): Flow<List<ToDo>> {
        return toDoDao.searchToDos(searchQuery)
    }
    
    suspend fun insertToDo(toDo: ToDo) {
        toDoDao.insertToDo(toDo)
    }
    
    suspend fun updateToDo(toDo: ToDo) {
        toDoDao.updateToDo(toDo)
    }
    
    suspend fun deleteToDo(toDo: ToDo) {
        toDoDao.deleteToDo(toDo)
    }
    
    suspend fun getToDoById(id: Int): ToDo? {
        return toDoDao.getToDoById(id)
    }
} 