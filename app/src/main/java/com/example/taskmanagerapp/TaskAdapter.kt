package com.example.taskmanagerapp

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.RecyclerView
import com.example.taskmanagerapp.databinding.TaskItemBinding

class TaskAdapter(private var taskList: List<Task>,private val clickListener: (Task) -> Unit) : RecyclerView.Adapter<TaskAdapter.TaskViewHolder>()  {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): TaskViewHolder {
        //TODO("Not yet implemented")
        val layoutInflater = LayoutInflater.from(parent.context)
        val binding: TaskItemBinding = DataBindingUtil.inflate(layoutInflater, R.layout.task_item, parent, false)
        return TaskViewHolder(binding)



    }

    override fun onBindViewHolder(
        holder: TaskViewHolder,
        position: Int
    ) {
        holder.title.text = taskList[position].title
        holder.description.text = taskList[position].description
        if(taskList[position].isCompleted){
            holder.itemView.setBackgroundColor(android.graphics.Color.GREEN)
        }
        else{
            holder.itemView.setBackgroundColor(android.graphics.Color.RED)
        }
        holder.itemView.setOnClickListener {
            clickListener(taskList[position])
        }
        //TODO("Not yet implemented")
    }

    override fun getItemCount(): Int {
        return taskList.size
        //TODO("Not yet implemented")
    }
    fun setTaskList(taskList: List<Task>) {
        this.taskList = taskList
        //notifyDataSetChanged()
        //taskList.clear()
        //taskList.addAll(taskList)
        notifyDataSetChanged()
    }


    class TaskViewHolder(binding: TaskItemBinding) : RecyclerView.ViewHolder(binding.root) {
        //TODO("Not yet implemented")
        val title = binding.title
        val description = binding.description
        //val isCompleted = binding.isCompleted


    }
}
