/**
 * =============================================================================
 * CATEGORY - Enumeration for Food Categories
 * =============================================================================
 * 
 * OOP CONCEPTS DEMONSTRATED:
 * 1. ENUMERATION - Type-safe constants that represent fixed set of values.
 *    Enums prevent invalid values and provide compile-time checking.
 * 
 * 2. ENCAPSULATION - Each enum has a display name field with getter method.
 * 
 * PURPOSE:
 * - Categorizes food items for easy searching and filtering
 * - Provides type safety - only valid categories can be used
 * - Enables keyword matching for buyer queries
 * 
 * =============================================================================
 */
package com.foodtender.model;

/**
 * Enum representing different food categories in the system.
 * 
 * Each category has a display name and associated keywords
 * to help match buyer queries to appropriate food items.
 */
public enum Category {
    
    // =========================================================================
    // ENUM VALUES
    // =========================================================================
    // Each value has a display name and search keywords
    
    NASI_PADANG("Nasi Padang", "padang", "rendang", "gulai"),
    NASI_GORENG("Nasi Goreng", "goreng", "fried rice", "nasgor"),
    BAKSO("Bakso", "bakso", "meatball", "baso"),
    SOTO("Soto", "soto", "soup", "sayur"),
    AYAM("Ayam", "ayam", "chicken", "nugget"),
    SEAFOOD("Seafood", "ikan", "fish", "udang", "shrimp", "seafood"),
    DESSERT("Dessert", "manis", "sweet", "cake", "es", "ice"),
    BEVERAGES("Minuman", "minum", "drink", "tea", "coffee", "kopi", "teh"),
    WARTEG("Warteg", "warteg", "warung", "tegal"),
    OTHER("Lainnya", "other", "lain");
    
    // =========================================================================
    // PRIVATE FIELDS
    // =========================================================================
    
    private final String displayName;   // Human-readable name
    private final String[] keywords;    // Keywords for search matching
    
    // =========================================================================
    // CONSTRUCTOR
    // =========================================================================
    
    /**
     * Private constructor for enum values.
     * 
     * @param displayName The human-readable display name
     * @param keywords    Keywords associated with this category
     */
    Category(String displayName, String... keywords) {
        this.displayName = displayName;
        this.keywords = keywords;
    }
    
    // =========================================================================
    // GETTER METHODS
    // =========================================================================
    
    /**
     * Gets the display name of the category.
     * @return Human-readable category name
     */
    public String getDisplayName() {
        return displayName;
    }
    
    /**
     * Gets the keywords associated with this category.
     * @return Array of search keywords
     */
    public String[] getKeywords() {
        return keywords;
    }
    
    // =========================================================================
    // STATIC METHODS
    // =========================================================================
    
    /**
     * Finds a category that matches the given search query.
     * Searches through all categories and their keywords.
     * 
     * @param query The search query from the buyer
     * @return Matching Category, or OTHER if no match found
     */
    public static Category findByKeyword(String query) {
        String lowerQuery = query.toLowerCase();
        
        for (Category category : values()) {
            // Check if category name matches
            if (lowerQuery.contains(category.displayName.toLowerCase())) {
                return category;
            }
            
            // Check keywords
            for (String keyword : category.keywords) {
                if (lowerQuery.contains(keyword.toLowerCase())) {
                    return category;
                }
            }
        }
        
        return OTHER; // Default category if no match
    }
    
    /**
     * Returns the display name when converting to string.
     * @return The display name of the category
     */
    @Override
    public String toString() {
        return displayName;
    }
}
