package com.cristian.profileapp.model

data class StudentProfile(
    val fullName: String,
    val academicProgram: String,
    val semester: String,
    val description: String,
    val age: Int,
    val city: String,
    val email: String,
    val hobbies: List<String>,
    val pastimes: List<String>,
    val sports: List<String>,
    val interests: List<String>
)