package com.missioncontrol.models

/**
 * Base model class for data structures
 * Similar to Swift's base model or struct
 */
abstract class BaseModel {
    
    /**
     * Convert model to JSON string
     * Override this method to provide JSON serialization
     */
    abstract fun toJson(): String
    
    /**
     * Create model from JSON string
     * Override this method to provide JSON deserialization
     */
    abstract fun fromJson(json: String): BaseModel
    
    /**
     * Validate model data
     * Override this method to add validation logic
     */
    abstract fun isValid(): Boolean
}
