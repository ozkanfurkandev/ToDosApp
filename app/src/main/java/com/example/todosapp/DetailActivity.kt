package com.example.todosapp

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.todosapp.databinding.ActivityDetailBinding
import com.example.todosapp.ui.viewmodel.DetailViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class DetailActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityDetailBinding
    private val viewModel: DetailViewModel by viewModels()
    private var todoId: Int = 0
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        todoId = intent.getIntExtra("todo_id", 0)
        if (todoId == 0) {
            finish()
            return
        }
        
        setupClickListeners()
        observeData()
        viewModel.loadToDo(todoId)
    }
    
    private fun setupClickListeners() {
        binding.btnUpdate.setOnClickListener {
            val todoName = binding.etTodoName.text.toString().trim()
            if (todoName.isNotEmpty()) {
                viewModel.updateToDo(todoName)
            }
        }
        
        binding.btnDelete.setOnClickListener {
            showDeleteDialog()
        }
    }
    
    private fun observeData() {
        lifecycleScope.launch {
            viewModel.toDo.collect { toDo ->
                toDo?.let {
                    binding.etTodoName.setText(it.name)
                }
            }
        }
        
        lifecycleScope.launch {
            viewModel.isSuccess.collect { isSuccess ->
                if (isSuccess) {
                    finish()
                }
            }
        }
    }
    
    private fun showDeleteDialog() {
        AlertDialog.Builder(this)
            .setTitle("Görevi Sil")
            .setMessage("Bu görevi silmek istediğinizden emin misiniz?")
            .setPositiveButton("Evet") { _, _ ->
                viewModel.deleteToDo()
            }
            .setNegativeButton("Hayır", null)
            .show()
    }
} 