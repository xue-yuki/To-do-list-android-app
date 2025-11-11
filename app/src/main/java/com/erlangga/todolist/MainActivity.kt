package com.erlangga.todolist

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.erlangga.todolist.adapter.TaskAdapter
import com.erlangga.todolist.data.model.Task
import com.erlangga.todolist.data.model.TaskCategory
import com.erlangga.todolist.data.model.TaskIcon
import com.erlangga.todolist.data.model.TaskPriority
import com.erlangga.todolist.databinding.ActivityMainBinding
import com.erlangga.todolist.utils.DateUtils
import com.erlangga.todolist.utils.SharedPreferencesHelper

class MainActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityMainBinding
    private lateinit var taskAdapter: TaskAdapter
    private lateinit var prefsHelper: SharedPreferencesHelper
    private var tasks = mutableListOf<Task>()
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        prefsHelper = SharedPreferencesHelper(this)
        
        setupUI()
        setupRecyclerView()
        setupClickListeners()
        loadSampleData()
    }
    
    private fun setupUI() {
        // Set user info
        val username = prefsHelper.getUsername() ?: "User"
        binding.userName.text = username
        
        // Set greeting based on time
        binding.greetingText.text = DateUtils.getGreeting()
        
        // Set date information
        binding.dayName.text = DateUtils.getCurrentDayName()
        binding.dateNumber.text = DateUtils.getCurrentDayOfMonth()
        binding.monthName.text = DateUtils.getCurrentMonthName()
        
        // Set weather (mock data - in real app, this would be from API)
        binding.weatherText.text = "Cerah\nJakarta 35°"
        
        // Set streak (mock data - in real app, calculate from user activity)
        binding.streakNumber.text = "02"
        
        // Update total tasks count
        updateTaskCount()
    }
    
    private fun setupRecyclerView() {
        taskAdapter = TaskAdapter(tasks) { task, isChecked ->
            onTaskChecked(task, isChecked)
        }
        
        binding.taskRecyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = taskAdapter
        }
    }
    
    private fun setupClickListeners() {
        // New Task button
        binding.newTaskButton.setOnClickListener {
            Toast.makeText(this, "Add New Task - Coming Soon", Toast.LENGTH_SHORT).show()
        }
        
        // Filter dropdown
        binding.filterDropdown.setOnClickListener {
            Toast.makeText(this, "Filter - Coming Soon", Toast.LENGTH_SHORT).show()
        }
        
        // Notification bell
        binding.notificationBell.setOnClickListener {
            Toast.makeText(this, "Notifications - Coming Soon", Toast.LENGTH_SHORT).show()
        }
        
        // Bottom Navigation
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    // Already on home
                    true
                }
                R.id.nav_timer -> {
                    Toast.makeText(this, "Timer - Coming Soon", Toast.LENGTH_SHORT).show()
                    true
                }
                R.id.nav_profile -> {
                    Toast.makeText(this, "Profile - Coming Soon", Toast.LENGTH_SHORT).show()
                    true
                }
                else -> false
            }
        }
        
        // Productivity Cards Click Listeners
        binding.dateCard.setOnClickListener {
            Toast.makeText(this, "Calendar View - Coming Soon", Toast.LENGTH_SHORT).show()
        }
        
        binding.streakCard.setOnClickListener {
            Toast.makeText(this, "Streak Details - Coming Soon", Toast.LENGTH_SHORT).show()
        }
        
        binding.allTasksCard.setOnClickListener {
            Toast.makeText(this, "All Tasks View - Coming Soon", Toast.LENGTH_SHORT).show()
        }
    }
    
    private fun loadSampleData() {
        // Sample tasks for demonstration
        tasks.clear()
        tasks.addAll(
            listOf(
                Task(
                    id = "1",
                    title = "Matematika",
                    description = "Belajar deret aritmatika dan memahami dasar algoritma",
                    startTime = "10:00",
                    endTime = "11:30",
                    category = TaskCategory.STUDY,
                    priority = TaskPriority.HIGH,
                    iconType = TaskIcon.NOTES,
                    isCompleted = false
                ),
                Task(
                    id = "2",
                    title = "Aktivitas Sore",
                    description = "Joging 5 km, Skyping, Push Up",
                    startTime = "15:30",
                    endTime = "17:30",
                    category = TaskCategory.SPORT,
                    priority = TaskPriority.LOW,
                    iconType = TaskIcon.RUNNING,
                    isCompleted = false
                ),
                Task(
                    id = "3",
                    title = "Belanja Bulanan",
                    description = "Beli kebutuhan rumah tangga di supermarket",
                    startTime = "18:00",
                    endTime = "19:00",
                    category = TaskCategory.HOME,
                    priority = TaskPriority.MEDIUM,
                    iconType = TaskIcon.HOME,
                    isCompleted = false
                )
            )
        )
        
        taskAdapter.updateTasks(tasks)
        updateTaskCount()
    }
    
    private fun onTaskChecked(task: Task, isChecked: Boolean) {
        // Update task completion status
        task.isCompleted = isChecked
        
        // Show feedback
        val message = if (isChecked) {
            "Task completed! 🎉"
        } else {
            "Task marked as incomplete"
        }
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
        
        // Update stats (in real app, save to database)
        updateTaskCount()
    }
    
    private fun updateTaskCount() {
        val totalTasks = tasks.size
        val completedTasks = tasks.count { it.isCompleted }
        
        binding.totalTasksNumber.text = totalTasks.toString()
        
        // In a real app, you would also update streak based on daily activity
    }
}
