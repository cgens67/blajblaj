package com.example.data

import com.google.firebase.firestore.IgnoreExtraProperties

@IgnoreExtraProperties
data class Student(
    val id: String = "",
    val name: String = "",
    val cn: String = "",
    val oldClass: String = "",
    val newClass: String = "",
    val sch: String = ""
)

@IgnoreExtraProperties
data class TeacherData(
    val g: String = "",
    val p: String = ""
)

@IgnoreExtraProperties
data class AppSettings(
    val theme: String = "dynamic",
    val maintenance: String = "false",
    val disableGlass: String = "dynamic",
    val hideTheme: String = "false",
    val hideStats: String = "false"
)

@IgnoreExtraProperties
data class SchoolInfo(
    val students: List<Student> = emptyList(),
    val teachers: Map<String, TeacherData> = emptyMap(),
    val settings: AppSettings = AppSettings()
)
