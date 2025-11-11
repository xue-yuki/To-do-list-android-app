package com.erlangga.todolist.utils

import java.text.SimpleDateFormat
import java.util.*

object DateUtils {
    
    fun getCurrentDayName(): String {
        val calendar = Calendar.getInstance()
        val dayOfWeek = calendar.get(Calendar.DAY_OF_WEEK)
        return when (dayOfWeek) {
            Calendar.MONDAY -> "Monday"
            Calendar.TUESDAY -> "Tuesday"
            Calendar.WEDNESDAY -> "Wednesday"
            Calendar.THURSDAY -> "Thursday"
            Calendar.FRIDAY -> "Friday"
            Calendar.SATURDAY -> "Saturday"
            Calendar.SUNDAY -> "Sunday"
            else -> "Monday"
        }
    }
    
    fun getCurrentDayOfMonth(): String {
        val calendar = Calendar.getInstance()
        return calendar.get(Calendar.DAY_OF_MONTH).toString()
    }
    
    fun getCurrentMonthName(): String {
        val calendar = Calendar.getInstance()
        val month = calendar.get(Calendar.MONTH)
        return when (month) {
            Calendar.JANUARY -> "jan"
            Calendar.FEBRUARY -> "feb"
            Calendar.MARCH -> "mar"
            Calendar.APRIL -> "apr"
            Calendar.MAY -> "may"
            Calendar.JUNE -> "jun"
            Calendar.JULY -> "jul"
            Calendar.AUGUST -> "aug"
            Calendar.SEPTEMBER -> "sep"
            Calendar.OCTOBER -> "oct"
            Calendar.NOVEMBER -> "nov"
            Calendar.DECEMBER -> "dec"
            else -> "jan"
        }
    }
    
    fun getGreeting(): String {
        val calendar = Calendar.getInstance()
        val hour = calendar.get(Calendar.HOUR_OF_DAY)
        return when (hour) {
            in 0..11 -> "Good Morning!"
            in 12..17 -> "Good Afternoon!"
            else -> "Good Evening!"
        }
    }
}


