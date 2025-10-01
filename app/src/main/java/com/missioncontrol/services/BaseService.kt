package com.missioncontrol.services

import android.app.Service
import android.content.Intent
import android.os.IBinder

/**
 * Base service class for background operations
 * Similar to Swift's service or manager classes
 */
abstract class BaseService : Service() {
    
    /**
     * Initialize service
     * Override this method to setup service-specific initialization
     */
    abstract fun initializeService()
    
    /**
     * Cleanup service resources
     * Override this method to cleanup when service is destroyed
     */
    abstract fun cleanupService()
    
    override fun onCreate() {
        super.onCreate()
        initializeService()
    }
    
    override fun onDestroy() {
        cleanupService()
        super.onDestroy()
    }
    
    override fun onBind(intent: Intent?): IBinder? {
        return null
    }
}
