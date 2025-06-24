package com.example.todosapp.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.todosapp.data.entity.ToDo
import com.example.todosapp.databinding.ItemTodoBinding

class ToDoAdapter(
    private val onItemClick: (ToDo) -> Unit,
    private val onDeleteClick: (ToDo) -> Unit
) : RecyclerView.Adapter<ToDoAdapter.ToDoViewHolder>() {
    
    private var toDoList = listOf<ToDo>()
    
    fun updateList(newList: List<ToDo>) {
        toDoList = newList
        notifyDataSetChanged()
    }
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ToDoViewHolder {
        val binding = ItemTodoBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ToDoViewHolder(binding)
    }
    
    override fun onBindViewHolder(holder: ToDoViewHolder, position: Int) {
        holder.bind(toDoList[position])
    }
    
    override fun getItemCount(): Int = toDoList.size
    
    inner class ToDoViewHolder(
        private val binding: ItemTodoBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        
        fun bind(toDo: ToDo) {
            binding.tvTodoName.text = toDo.name
            
            binding.root.setOnClickListener {
                onItemClick(toDo)
            }
            
            binding.btnDelete.setOnClickListener {
                onDeleteClick(toDo)
            }
        }
    }
} 