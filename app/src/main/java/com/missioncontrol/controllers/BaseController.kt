package com.missioncontrol.controllers

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

/**
 * Base controller class for business logic
 * Similar to Swift's view controller or coordinator
 */
abstract class BaseController : ViewModel() {
    
    /**
     * Initialize controller
     * Override this method to setup initial state
     */
    abstract fun initialize()
    
    /**
     * Cleanup resources
     * Override this method to cleanup when controller is destroyed
     */
    abstract fun cleanup()
    
    /**
     * Execute operation in background
     * @param operation The operation to execute
     */
    protected fun executeInBackground(operation: suspend () -> Unit) {
        viewModelScope.launch {
            operation()
        }
    }
}
