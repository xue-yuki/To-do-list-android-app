package com.erlangga.todolist.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.erlangga.todolist.R
import com.erlangga.todolist.data.model.Task
import com.erlangga.todolist.data.model.TaskCategory
import com.erlangga.todolist.data.model.TaskIcon
import com.erlangga.todolist.data.model.TaskPriority

class TaskAdapter(
    private var tasks: List<Task>,
    private val onTaskChecked: (Task, Boolean) -> Unit
) : RecyclerView.Adapter<TaskAdapter.TaskViewHolder>() {

    inner class TaskViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val taskIconCard: CardView = itemView.findViewById(R.id.taskIconCard)
        val taskIcon: ImageView = itemView.findViewById(R.id.taskIcon)
        val taskTitle: TextView = itemView.findViewById(R.id.taskTitle)
        val taskDescription: TextView = itemView.findViewById(R.id.taskDescription)
        val taskTime: TextView = itemView.findViewById(R.id.taskTime)
        val categoryBadge: TextView = itemView.findViewById(R.id.categoryBadge)
        val priorityBadge: TextView = itemView.findViewById(R.id.priorityBadge)
        val taskCheckbox: CheckBox = itemView.findViewById(R.id.taskCheckbox)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_task, parent, false)
        return TaskViewHolder(view)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        val task = tasks[position]
        
        holder.taskTitle.text = task.title
        holder.taskDescription.text = task.description
        holder.taskTime.text = task.getTimeRange()
        holder.categoryBadge.text = task.category.displayName
        holder.taskCheckbox.isChecked = task.isCompleted
        
        // Set task icon
        val iconRes = when (task.iconType) {
            TaskIcon.NOTES -> android.R.drawable.ic_menu_agenda
            TaskIcon.RUNNING -> android.R.drawable.ic_menu_directions
            TaskIcon.BRIEFCASE -> android.R.drawable.ic_menu_info_details
            TaskIcon.HOME -> android.R.drawable.ic_menu_myplaces
            TaskIcon.OTHER -> android.R.drawable.ic_menu_help
        }
        holder.taskIcon.setImageResource(iconRes)
        
        // Set priority badge
        when (task.priority) {
            TaskPriority.HIGH -> {
                holder.priorityBadge.text = "High"
                holder.priorityBadge.setBackgroundResource(R.drawable.badge_high)
            }
            TaskPriority.MEDIUM -> {
                holder.priorityBadge.text = "Medium"
                holder.priorityBadge.setBackgroundResource(R.drawable.badge_medium)
            }
            TaskPriority.LOW -> {
                holder.priorityBadge.text = "Low"
                holder.priorityBadge.setBackgroundResource(R.drawable.badge_low)
            }
        }
        
        // Checkbox listener
        holder.taskCheckbox.setOnCheckedChangeListener { _, isChecked ->
            task.isCompleted = isChecked
            onTaskChecked(task, isChecked)
        }
    }

    override fun getItemCount(): Int = tasks.size
    
    fun updateTasks(newTasks: List<Task>) {
        tasks = newTasks
        notifyDataSetChanged()
    }
}


