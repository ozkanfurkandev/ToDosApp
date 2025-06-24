package com.example.todosapp

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.todosapp.databinding.ActivityCreateBinding
import com.example.todosapp.ui.viewmodel.CreateViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class CreateActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityCreateBinding
    private val viewModel: CreateViewModel by viewModels()
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCreateBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setupClickListeners()
        observeData()
    }
    
    private fun setupClickListeners() {
        binding.btnSave.setOnClickListener {
            val todoName = binding.etTodoName.text.toString().trim()
            if (todoName.isNotEmpty()) {
                viewModel.createToDo(todoName)
            }
        }
    }
    
    private fun observeData() {
        lifecycleScope.launch {
            viewModel.isSuccess.collect { isSuccess ->
                if (isSuccess) {
                    finish()
                }
            }
        }
    }
} 