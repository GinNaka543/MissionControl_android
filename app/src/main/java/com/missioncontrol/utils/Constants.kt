package com.missioncontrol.utils

/**
 * Application constants
 * Similar to Swift's constants or enums
 */
object Constants {
    
    // App Information
    const val APP_NAME = "Mission Control"
    const val APP_VERSION = "1.0.0"
    
    // Network
    const val BASE_URL = "https://api.missioncontrol.com"
    const val TIMEOUT_SECONDS = 30L
    
    // Storage
    const val PREF_NAME = "mission_control_prefs"
    const val DATABASE_NAME = "mission_control.db"
    const val DATABASE_VERSION = 1
    
    // UI
    const val ANIMATION_DURATION = 300L
    const val DEBOUNCE_DELAY = 500L
}
