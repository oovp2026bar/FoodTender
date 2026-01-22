/**
 * =============================================================================
 * PRODUCT - Food Item Class
 * =============================================================================
 * 
 * OOP CONCEPTS DEMONSTRATED:
 * 1. ENCAPSULATION - All fields are private with controlled access through
 *    getter and setter methods. This protects the product data.
 * 
 * 2. ASSOCIATION - Product is ASSOCIATED with a Category through composition.
 *    The category defines what type of food this product is.
 * 
 * PURPOSE:
 * - Represents a food item that sellers can offer
 * - Contains all details: name, description, price, category
 * - Used in Offers to specify what the seller is offering
 * 
 * =============================================================================
 */
package com.foodtender.model;

import java.util.UUID;

/**
 * Product class representing a food item in the system.
 * 
 * Each product belongs to a category and has a base price
 * that sellers can adjust when creating competitive offers.
 */
public class Product {
    
    // =========================================================================
    // PRIVATE FIELDS (Encapsulation)
    // =========================================================================
    
    private String id;              // Unique product identifier
    private String name;            // Product name (e.g., "Nasi Rendang")
    private String description;     // Detailed description
    private Category category;      // Food category (enum)
    private double basePrice;       // Standard price before discounts
    private String imageUrl;        // Image URL for display
    private boolean isAvailable;    // Availability status
    private String[] keywords;      // Search keywords
    
    // =========================================================================
    // CONSTRUCTORS
    // =========================================================================
    
    /**
     * Default constructor - creates an empty product.
     */
    public Product() {
        this.id = UUID.randomUUID().toString();
        this.isAvailable = true;
    }
    
    /**
     * Basic constructor with essential fields.
     * 
     * @param name      Product name
     * @param category  Food category
     * @param basePrice Base price of the product
     */
    public Product(String name, Category category, double basePrice) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.category = category;
        this.basePrice = basePrice;
        this.isAvailable = true;
    }
    
    /**
     * Full constructor with all details.
     * 
     * @param name        Product name
     * @param description Product description
     * @param category    Food category
     * @param basePrice   Base price
     * @param imageUrl    Image URL
     * @param keywords    Search keywords
     */
    public Product(String name, String description, Category category, 
                   double basePrice, String imageUrl, String... keywords) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.description = description;
        this.category = category;
        this.basePrice = basePrice;
        this.imageUrl = imageUrl;
        this.keywords = keywords;
        this.isAvailable = true;
    }
    
    // =========================================================================
    // GETTER METHODS
    // =========================================================================
    
    /**
     * Gets the unique identifier.
     * @return Product ID
     */
    public String getId() {
        return id;
    }
    
    /**
     * Gets the product name.
     * @return Product name
     */
    public String getName() {
        return name;
    }
    
    /**
     * Gets the product description.
     * @return Product description
     */
    public String getDescription() {
        return description;
    }
    
    /**
     * Gets the product category.
     * @return Category enum value
     */
    public Category getCategory() {
        return category;
    }
    
    /**
     * Gets the base price.
     * @return Base price value
     */
    public double getBasePrice() {
        return basePrice;
    }
    
    /**
     * Gets the image URL.
     * @return Image URL string
     */
    public String getImageUrl() {
        return imageUrl;
    }
    
    /**
     * Checks if the product is available.
     * @return true if available
     */
    public boolean isAvailable() {
        return isAvailable;
    }
    
    /**
     * Gets the search keywords.
     * @return Array of keywords
     */
    public String[] getKeywords() {
        return keywords;
    }
    
    // =========================================================================
    // SETTER METHODS
    // =========================================================================
    
    /**
     * Sets the product name.
     * @param name New name
     */
    public void setName(String name) {
        this.name = name;
    }
    
    /**
     * Sets the product description.
     * @param description New description
     */
    public void setDescription(String description) {
        this.description = description;
    }
    
    /**
     * Sets the product category.
     * @param category New category
     */
    public void setCategory(Category category) {
        this.category = category;
    }
    
    /**
     * Sets the base price.
     * @param basePrice New base price
     */
    public void setBasePrice(double basePrice) {
        this.basePrice = basePrice;
    }
    
    /**
     * Sets the image URL.
     * @param imageUrl New image URL
     */
    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
    
    /**
     * Sets the availability status.
     * @param available true if available
     */
    public void setAvailable(boolean available) {
        this.isAvailable = available;
    }
    
    /**
     * Sets the search keywords.
     * @param keywords New keywords array
     */
    public void setKeywords(String... keywords) {
        this.keywords = keywords;
    }
    
    // =========================================================================
    // BUSINESS METHODS
    // =========================================================================
    
    /**
     * Checks if this product matches a search query.
     * Searches through name, description, and keywords.
     * 
     * @param query The search query
     * @return true if product matches the query
     */
    public boolean matchesQuery(String query) {
        String lowerQuery = query.toLowerCase();
        
        // Check name
        if (name != null && name.toLowerCase().contains(lowerQuery)) {
            return true;
        }
        
        // Check description
        if (description != null && description.toLowerCase().contains(lowerQuery)) {
            return true;
        }
        
        // Check keywords
        if (keywords != null) {
            for (String keyword : keywords) {
                if (keyword.toLowerCase().contains(lowerQuery) || 
                    lowerQuery.contains(keyword.toLowerCase())) {
                    return true;
                }
            }
        }
        
        // Check category
        if (category != null && category.getDisplayName().toLowerCase().contains(lowerQuery)) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Formats the price as a string with currency.
     * @return Formatted price (e.g., "Rp 15.000")
     */
    public String getFormattedPrice() {
        return String.format("Rp %,.0f", basePrice);
    }
    
    // =========================================================================
    // OVERRIDDEN METHODS
    // =========================================================================
    
    /**
     * String representation of the product.
     * @return Formatted product info
     */
    @Override
    public String toString() {
        return String.format("%s - %s (%s)", name, getFormattedPrice(), 
                category != null ? category.getDisplayName() : "Uncategorized");
    }
}
