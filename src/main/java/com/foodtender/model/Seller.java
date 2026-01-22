/**
 * =============================================================================
 * SELLER - Food Vendor Class
 * =============================================================================
 * 
 * OOP CONCEPTS DEMONSTRATED:
 * 1. INHERITANCE - Seller extends User, inheriting common properties.
 * 
 * 2. ENCAPSULATION - Private fields with controlled access.
 * 
 * 3. COMPOSITION - Seller HAS-A list of Products (owns them).
 *    The products belong to this seller and are managed by them.
 * 
 * 4. AGGREGATION - Seller creates Offers, but offers can exist
 *    independently and reference other objects.
 * 
 * PURPOSE:
 * - Represents a food seller/vendor in the tender system
 * - Sellers compete to offer the best prices to buyers
 * - Manages their own product catalog
 * 
 * =============================================================================
 */
package com.foodtender.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Seller class representing a food vendor who competes in tenders.
 * 
 * In the reverse auction model, sellers submit competitive offers
 * to win the buyer's business. The best price often wins!
 */
public class Seller extends User {
    
    // =========================================================================
    // PRIVATE FIELDS (Encapsulation)
    // =========================================================================
    
    private String shopName;            // Name of the shop/restaurant
    private String address;             // Physical address
    private double rating;              // Customer rating (1-5)
    private int totalOrders;            // Total orders completed
    private List<Product> products;     // Products owned by this seller
    private boolean isActive;           // Whether the seller is active
    private String description;         // Shop description
    
    // =========================================================================
    // CONSTRUCTORS
    // =========================================================================
    
    /**
     * Default constructor.
     */
    public Seller() {
        super();
        this.products = new ArrayList<>();
        this.isActive = true;
        this.rating = 5.0;
    }
    
    /**
     * Basic constructor with shop name.
     * 
     * @param name     Owner's name
     * @param email    Contact email
     * @param phone    Contact phone
     * @param shopName Name of the shop
     */
    public Seller(String name, String email, String phone, String shopName) {
        super(name, email, phone);
        this.shopName = shopName;
        this.products = new ArrayList<>();
        this.isActive = true;
        this.rating = 5.0;
    }
    
    /**
     * Full constructor with all details.
     * 
     * @param name        Owner's name
     * @param email       Contact email
     * @param phone       Contact phone
     * @param shopName    Name of the shop
     * @param address     Shop address
     * @param description Shop description
     */
    public Seller(String name, String email, String phone, String shopName,
                  String address, String description) {
        super(name, email, phone);
        this.shopName = shopName;
        this.address = address;
        this.description = description;
        this.products = new ArrayList<>();
        this.isActive = true;
        this.rating = 5.0;
    }
    
    // =========================================================================
    // GETTER METHODS
    // =========================================================================
    
    /**
     * Gets the shop name.
     * @return Shop name
     */
    public String getShopName() {
        return shopName;
    }
    
    /**
     * Gets the shop address.
     * @return Address string
     */
    public String getAddress() {
        return address;
    }
    
    /**
     * Gets the seller's rating.
     * @return Rating value (1-5)
     */
    public double getRating() {
        return rating;
    }
    
    /**
     * Gets the total orders count.
     * @return Number of completed orders
     */
    public int getTotalOrders() {
        return totalOrders;
    }
    
    /**
     * Gets the list of products.
     * @return List of Product objects
     */
    public List<Product> getProducts() {
        return products;
    }
    
    /**
     * Checks if the seller is active.
     * @return true if active
     */
    public boolean isActive() {
        return isActive;
    }
    
    /**
     * Gets the shop description.
     * @return Description string
     */
    public String getDescription() {
        return description;
    }
    
    // =========================================================================
    // SETTER METHODS
    // =========================================================================
    
    /**
     * Sets the shop name.
     * @param shopName New shop name
     */
    public void setShopName(String shopName) {
        this.shopName = shopName;
    }
    
    /**
     * Sets the shop address.
     * @param address New address
     */
    public void setAddress(String address) {
        this.address = address;
    }
    
    /**
     * Sets the seller's rating.
     * @param rating New rating (1-5)
     */
    public void setRating(double rating) {
        this.rating = Math.max(1, Math.min(5, rating)); // Clamp to 1-5
    }
    
    /**
     * Sets the active status.
     * @param active true if active
     */
    public void setActive(boolean active) {
        this.isActive = active;
    }
    
    /**
     * Sets the shop description.
     * @param description New description
     */
    public void setDescription(String description) {
        this.description = description;
    }
    
    // =========================================================================
    // BUSINESS METHODS
    // =========================================================================
    
    /**
     * Adds a product to the seller's catalog.
     * Demonstrates the composition relationship.
     * 
     * @param product The product to add
     */
    public void addProduct(Product product) {
        if (product != null && !products.contains(product)) {
            products.add(product);
        }
    }
    
    /**
     * Removes a product from the seller's catalog.
     * 
     * @param product The product to remove
     * @return true if removed successfully
     */
    public boolean removeProduct(Product product) {
        return products.remove(product);
    }
    
    /**
     * Creates a competitive offer for a tender request.
     * This is how sellers compete for buyer business!
     * 
     * @param request      The tender request to respond to
     * @param product      The product being offered
     * @param offeredPrice The competitive price (often lower than base price)
     * @param description  Additional offer description
     * @param deliveryTime Estimated delivery in minutes
     * @return The created Offer object
     */
    public Offer createOffer(TenderRequest request, Product product, 
                             double offeredPrice, String description, 
                             int deliveryTime) {
        Offer offer = new Offer(this, product, offeredPrice, description, deliveryTime);
        request.addOffer(offer);
        return offer;
    }
    
    /**
     * Finds products that match a buyer's query.
     * 
     * @param query The search query
     * @return List of matching products
     */
    public List<Product> findMatchingProducts(String query) {
        List<Product> matches = new ArrayList<>();
        for (Product product : products) {
            if (product.isAvailable() && product.matchesQuery(query)) {
                matches.add(product);
            }
        }
        return matches;
    }
    
    /**
     * Increments the total orders count.
     * Called when an offer is selected.
     */
    public void incrementOrders() {
        this.totalOrders++;
    }
    
    /**
     * Gets the formatted rating string with stars.
     * @return Rating string like "★ 4.5"
     */
    public String getFormattedRating() {
        return String.format("★ %.1f", rating);
    }
    
    // =========================================================================
    // OVERRIDDEN METHODS
    // =========================================================================
    
    /**
     * Returns the user type - implements abstract method from User.
     * @return "Seller"
     */
    @Override
    public String getUserType() {
        return "Seller";
    }
    
    /**
     * String representation of the seller.
     * @return Formatted seller info
     */
    @Override
    public String toString() {
        return String.format("%s (%s) - %d products", 
                shopName, getFormattedRating(), products.size());
    }
}
