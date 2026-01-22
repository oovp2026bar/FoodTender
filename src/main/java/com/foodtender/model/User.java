/**
 * =============================================================================
 * USER - Abstract Base Class
 * =============================================================================
 * 
 * OOP CONCEPTS DEMONSTRATED:
 * 1. ABSTRACTION - This is an abstract class that cannot be instantiated directly.
 *    It defines the common structure for all user types (Buyer, Seller).
 * 
 * 2. ENCAPSULATION - All fields are private, with public getter methods.
 *    This protects the internal state and allows controlled access.
 * 
 * PURPOSE:
 * - Provides a common template for all user types in the system
 * - Contains shared attributes like id, name, email, and phone
 * - Forces subclasses to implement specific behavior
 * 
 * =============================================================================
 */
package com.foodtender.model;

import java.util.UUID;

/**
 * Abstract base class representing a user in the Food Tender system.
 * 
 * This class demonstrates ABSTRACTION by defining common properties
 * and behavior for all user types without providing complete implementation.
 */
public abstract class User {
    
    // =========================================================================
    // PRIVATE FIELDS (Encapsulation)
    // =========================================================================
    // These fields are private to protect internal state.
    // Only accessible through getter methods.
    
    private String id;          // Unique identifier for the user
    private String name;        // Full name of the user
    private String email;       // Email address for contact
    private String phone;       // Phone number for contact
    
    // =========================================================================
    // CONSTRUCTORS
    // =========================================================================
    
    /**
     * Default constructor - generates a unique ID automatically.
     */
    protected User() {
        this.id = UUID.randomUUID().toString();
    }
    
    /**
     * Parameterized constructor for creating a user with all details.
     * 
     * @param name  The user's full name
     * @param email The user's email address
     * @param phone The user's phone number
     */
    protected User(String name, String email, String phone) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.email = email;
        this.phone = phone;
    }
    
    // =========================================================================
    // GETTER METHODS (Encapsulation - controlled read access)
    // =========================================================================
    
    /**
     * Gets the unique identifier of the user.
     * @return The user's unique ID
     */
    public String getId() {
        return id;
    }
    
    /**
     * Gets the name of the user.
     * @return The user's full name
     */
    public String getName() {
        return name;
    }
    
    /**
     * Gets the email address of the user.
     * @return The user's email
     */
    public String getEmail() {
        return email;
    }
    
    /**
     * Gets the phone number of the user.
     * @return The user's phone number
     */
    public String getPhone() {
        return phone;
    }
    
    // =========================================================================
    // SETTER METHODS (Encapsulation - controlled write access)
    // =========================================================================
    
    /**
     * Sets the name of the user.
     * @param name The new name to set
     */
    public void setName(String name) {
        this.name = name;
    }
    
    /**
     * Sets the email address of the user.
     * @param email The new email to set
     */
    public void setEmail(String email) {
        this.email = email;
    }
    
    /**
     * Sets the phone number of the user.
     * @param phone The new phone number to set
     */
    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    // =========================================================================
    // ABSTRACT METHOD (Forces subclasses to implement)
    // =========================================================================
    
    /**
     * Abstract method to get the type of user.
     * Each subclass must implement this to identify its type.
     * 
     * @return A string representing the user type
     */
    public abstract String getUserType();
    
    // =========================================================================
    // OVERRIDDEN METHODS
    // =========================================================================
    
    /**
     * Returns a string representation of the user.
     * @return String with user details
     */
    @Override
    public String toString() {
        return String.format("%s [ID: %s, Name: %s, Email: %s]", 
                getUserType(), id, name, email);
    }
}
