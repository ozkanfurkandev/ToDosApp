package com.example.todosapp

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.todosapp.data.entity.ToDo
import com.example.todosapp.databinding.ActivityMainBinding
import com.example.todosapp.ui.adapter.ToDoAdapter
import com.example.todosapp.ui.viewmodel.MainViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch


@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityMainBinding
    private val viewModel: MainViewModel by viewModels()
    private lateinit var adapter: ToDoAdapter
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setupRecyclerView()
        setupSearchListener()
        setupClickListeners()
        observeData()
    }
    
    private fun setupRecyclerView() {
        adapter = ToDoAdapter(
            onItemClick = { toDo ->
                val intent = Intent(this, DetailActivity::class.java)
                intent.putExtra("todo_id", toDo.id)
                startActivity(intent)
            },
            onDeleteClick = { toDo ->
                showDeleteDialog(toDo)
            }
        )
        
        binding.rvTodos.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = this@MainActivity.adapter
        }
    }
    
    private fun setupSearchListener() {
        binding.etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                viewModel.searchToDos(s.toString())
            }
        })
    }
    
    private fun setupClickListeners() {
        binding.btnAddTodo.setOnClickListener {
            val intent = Intent(this, CreateActivity::class.java)
            startActivity(intent)
        }
    }
    
    private fun observeData() {
        lifecycleScope.launch {
            viewModel.toDos.collect { toDoList ->
                adapter.updateList(toDoList)
            }
        }
    }
    
    private fun showDeleteDialog(toDo: ToDo) {
        AlertDialog.Builder(this)
            .setTitle("Görevi Sil")
            .setMessage("'${toDo.name}' görevini silmek istediğinizden emin misiniz?")
            .setPositiveButton("Evet") { _, _ ->
                viewModel.deleteToDo(toDo)
            }
            .setNegativeButton("Hayır", null)
            .show()
    }
    
    override fun onResume() {
        super.onResume()
        viewModel.loadToDos()
    }
}