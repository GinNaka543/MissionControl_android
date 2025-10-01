package com.missioncontrol.views

import androidx.appcompat.app.AppCompatActivity

/**
 * Base Activity class for common functionality across all activities
 * Similar to Swift's UIViewController base class
 */
abstract class BaseActivity : AppCompatActivity() {
    
    /**
     * Initialize views and setup UI components
     * Override this method to setup specific UI elements
     */
    protected abstract fun setupViews()
    
    /**
     * Setup click listeners and other interactions
     * Override this method to handle user interactions
     */
    protected abstract fun setupListeners()
    
    /**
     * Initialize data and view models
     * Override this method to setup data sources
     */
    protected abstract fun setupData()
}
