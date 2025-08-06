package com.example.taskmanagerapp

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.taskmanagerapp.ListTaskAdapter.TaskViewHolder
import com.example.taskmanagerapp.databinding.TaskItemBinding

/*class ListTaskAdapter {
}*/
class ListTaskAdapter(private var taskList: List<Task>,private val clickListener: (Task) -> Unit) :
    ListAdapter<Task, ListTaskAdapter.TaskViewHolder>(
        object : DiffUtil.ItemCallback<Task>() {
            override fun areItemsTheSame(
                oldItem: Task, newItem: Task,
            ): Boolean =
                //TODO("Not yet implemented")
                oldItem == newItem

            override fun areContentsTheSame(
                oldItem: Task, newItem: Task,
            ): Boolean =
                //TODO("Not yet implemented")
                oldItem == newItem

        }) {
    /*override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): RecyclerView.ViewHolder {
        //TODO("Not yet implemented")
        /*return TaskAdapter.TaskViewHolder(
            LayoutInflater.from(parent.context)
                .inflate(R.layout.task_item, parent, false)
        )*/
        val layoutInflater = LayoutInflater.from(parent.context)
        val binding: TaskItemBinding = DataBindingUtil.inflate(layoutInflater, R.layout.task_item, parent, false)
        return TaskViewHolder(binding)
    }

    /*override fun onBindViewHolder(
        holder: RecyclerView.ViewHolder,
        position: Int
    ) {
        TODO("Not yet implemented")
    }*/

    override fun onBindViewHolder(
        holder: RecyclerView.ViewHolder,
        position: Int
    ) {
        //TODO("Not yet implemented")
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

    }*/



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
        //TODO("Not yet implemented")
        holder.title.text = getItem(position).title
        holder.description.text = getItem(position).description
        if(getItem(position).isCompleted){
            holder.itemView.setBackgroundColor(android.graphics.Color.GREEN)
        }
        else{
            holder.itemView.setBackgroundColor(android.graphics.Color.RED)
        }

        holder.itemView.setOnClickListener {
            clickListener(getItem(position))
        }


    }
    init {
        submitList(taskList)
    }
    fun setTaskList(taskList: List<Task>) {
        //this.taskList = taskList
        //notifyDataSetChanged()
        //taskList.clear()
        //taskList.addAll(taskList)
        //notifyDataSetChanged()
        submitList(taskList)

    }

    class TaskViewHolder(binding: TaskItemBinding) : RecyclerView.ViewHolder(binding.root) {
        //TODO("Not yet implemented")
        val title = binding.title
        val description = binding.description
        //val isCompleted = binding.isCompleted


    }


    /*override fun onCreateViewHolder(
        parent: ViewGroup, viewType: Int,
    ): TransactionViewHolder =
        TransactionViewHolder(
            LayoutInflater.from(parent.context)
                .inflate(R.layout.item_transaction, parent, false)
        )

    override fun onBindViewHolder(holder: TransactionViewHolder, position: Int) {
        val t = getItem(position)
        // holder… stays the same
    }

    fun add(transaction: Transaction) {
        submitList(currentList + transaction)
    }*/

    // ViewHolder stays the same
    /*class TaskViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

    }*/

}