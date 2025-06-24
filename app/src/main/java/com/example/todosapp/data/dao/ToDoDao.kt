package com.example.todosapp.data.dao

import androidx.room.*
import com.example.todosapp.data.entity.ToDo
import kotlinx.coroutines.flow.Flow

@Dao
interface ToDoDao {
    
    @Query("SELECT * FROM toDos ORDER BY id DESC")
    fun getAllToDos(): Flow<List<ToDo>>
    
    @Query("SELECT * FROM toDos WHERE name LIKE '%' || :searchQuery || '%' ORDER BY id DESC")
    fun searchToDos(searchQuery: String): Flow<List<ToDo>>
    
    @Insert
    suspend fun insertToDo(toDo: ToDo)
    
    @Update
    suspend fun updateToDo(toDo: ToDo)
    
    @Delete
    suspend fun deleteToDo(toDo: ToDo)
    
    @Query("SELECT * FROM toDos WHERE id = :id")
    suspend fun getToDoById(id: Int): ToDo?
} 