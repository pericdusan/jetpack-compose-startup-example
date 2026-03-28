package com.example.androidstartup.data

data class DevicePreferences(
    var token: String,
    var refreshToken: String,
    var username: String,
    var userEmail: String,
    var userPicture: String,
    var isDarkTheme: Boolean,
    var role: String,
)
