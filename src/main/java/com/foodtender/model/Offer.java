/**
 * =============================================================================
 * OFFER - Seller's Competitive Bid
 * =============================================================================
 * 
 * OOP CONCEPTS DEMONSTRATED:
 * 1. ENCAPSULATION - All fields private with controlled access.
 * 
 * 2. ASSOCIATION - Offer is ASSOCIATED with both Seller and Product.
 *    The offer references them but doesn't own them - they exist independently.
 * 
 * 3. AGGREGATION - Offer is part of a TenderRequest's collection,
 *    but can exist independently as well.
 * 
 * PURPOSE:
 * - Represents a seller's competitive bid for a buyer's tender
 * - Contains the offered price, product details, and delivery time
 * - Key component of the reverse auction mechanism
 * 
 * =============================================================================
 */
package com.foodtender.model;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Offer class representing a seller's response to a tender request.
 * 
 * Sellers create offers to compete for buyers. The offer with the
 * best price/value typically wins the tender.
 */
public class Offer implements Comparable<Offer> {
    
    // =========================================================================
    // PRIVATE FIELDS (Encapsulation)
    // =========================================================================
    
    private String id;                      // Unique offer identifier
    private Seller seller;                  // The seller making this offer
    private Product product;                // The product being offered
    private double offeredPrice;            // The competitive price
    private String description;             // Additional offer description
    private int estimatedDeliveryMinutes;   // Delivery time estimate
    private LocalDateTime createdAt;        // When the offer was created
    private boolean isSelected;             // Whether this offer was chosen
    
    // =========================================================================
    // CONSTRUCTORS
    // =========================================================================
    
    /**
     * Default constructor.
     */
    public Offer() {
        this.id = UUID.randomUUID().toString();
        this.createdAt = LocalDateTime.now();
        this.isSelected = false;
    }
    
    /**
     * Full constructor with all offer details.
     * 
     * @param seller       The seller making the offer
     * @param product      The product being offered
     * @param offeredPrice The competitive price
     * @param description  Additional description
     * @param deliveryTime Estimated delivery in minutes
     */
    public Offer(Seller seller, Product product, double offeredPrice,
                 String description, int deliveryTime) {
        this.id = UUID.randomUUID().toString();
        this.seller = seller;
        this.product = product;
        this.offeredPrice = offeredPrice;
        this.description = description;
        this.estimatedDeliveryMinutes = deliveryTime;
        this.createdAt = LocalDateTime.now();
        this.isSelected = false;
    }
    
    // =========================================================================
    // GETTER METHODS
    // =========================================================================
    
    /**
     * Gets the unique identifier.
     * @return Offer ID
     */
    public String getId() {
        return id;
    }
    
    /**
     * Gets the seller who made this offer.
     * @return Seller object
     */
    public Seller getSeller() {
        return seller;
    }
    
    /**
     * Gets the product being offered.
     * @return Product object
     */
    public Product getProduct() {
        return product;
    }
    
    /**
     * Gets the offered price.
     * @return Price value
     */
    public double getOfferedPrice() {
        return offeredPrice;
    }
    
    /**
     * Gets the offer description.
     * @return Description string
     */
    public String getDescription() {
        return description;
    }
    
    /**
     * Gets the estimated delivery time.
     * @return Delivery time in minutes
     */
    public int getEstimatedDeliveryMinutes() {
        return estimatedDeliveryMinutes;
    }
    
    /**
     * Gets the creation timestamp.
     * @return LocalDateTime when offer was created
     */
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    /**
     * Checks if this offer was selected as the winner.
     * @return true if selected
     */
    public boolean isSelected() {
        return isSelected;
    }
    
    // =========================================================================
    // SETTER METHODS
    // =========================================================================
    
    /**
     * Sets the seller.
     * @param seller Seller object
     */
    public void setSeller(Seller seller) {
        this.seller = seller;
    }
    
    /**
     * Sets the product.
     * @param product Product object
     */
    public void setProduct(Product product) {
        this.product = product;
    }
    
    /**
     * Sets the offered price.
     * @param offeredPrice New price
     */
    public void setOfferedPrice(double offeredPrice) {
        this.offeredPrice = offeredPrice;
    }
    
    /**
     * Sets the offer description.
     * @param description New description
     */
    public void setDescription(String description) {
        this.description = description;
    }
    
    /**
     * Sets the estimated delivery time.
     * @param minutes Delivery time in minutes
     */
    public void setEstimatedDeliveryMinutes(int minutes) {
        this.estimatedDeliveryMinutes = minutes;
    }
    
    // =========================================================================
    // BUSINESS METHODS
    // =========================================================================
    
    /**
     * Marks this offer as the selected winner.
     * Called when a buyer chooses this offer.
     */
    public void markAsSelected() {
        this.isSelected = true;
        if (seller != null) {
            seller.incrementOrders();
        }
    }
    
    /**
     * Calculates the discount from the base price.
     * Shows how much the buyer saves!
     * 
     * @return Discount amount (positive if offer is lower than base price)
     */
    public double getDiscount() {
        if (product == null) return 0;
        return product.getBasePrice() - offeredPrice;
    }
    
    /**
     * Calculates the discount percentage.
     * 
     * @return Discount percentage (e.g., 10.5 for 10.5%)
     */
    public double getDiscountPercentage() {
        if (product == null || product.getBasePrice() == 0) return 0;
        return (getDiscount() / product.getBasePrice()) * 100;
    }
    
    /**
     * Checks if there is a discount on this offer.
     * @return true if offered price is less than base price
     */
    public boolean hasDiscount() {
        return getDiscount() > 0;
    }
    
    /**
     * Gets the formatted offered price with currency.
     * @return Formatted price string (e.g., "Rp 15.000")
     */
    public String getFormattedPrice() {
        return String.format("Rp %,.0f", offeredPrice);
    }
    
    /**
     * Gets the formatted discount string.
     * @return Discount string (e.g., "Save Rp 2.000 (10%)")
     */
    public String getFormattedDiscount() {
        if (!hasDiscount()) return "";
        return String.format("Save Rp %,.0f (%.0f%%)", 
                getDiscount(), getDiscountPercentage());
    }
    
    /**
     * Gets the formatted delivery time.
     * @return Delivery time string (e.g., "15 min" or "1 hr 15 min")
     */
    public String getFormattedDeliveryTime() {
        if (estimatedDeliveryMinutes < 60) {
            return estimatedDeliveryMinutes + " min";
        } else {
            int hours = estimatedDeliveryMinutes / 60;
            int mins = estimatedDeliveryMinutes % 60;
            return hours + " hr" + (mins > 0 ? " " + mins + " min" : "");
        }
    }
    
    // =========================================================================
    // COMPARABLE IMPLEMENTATION (for sorting by price)
    // =========================================================================
    
    /**
     * Compares offers by price (ascending - cheapest first).
     * This enables sorting offers by price for the buyer!
     * 
     * @param other The other offer to compare
     * @return negative if this is cheaper, positive if more expensive
     */
    @Override
    public int compareTo(Offer other) {
        return Double.compare(this.offeredPrice, other.offeredPrice);
    }
    
    // =========================================================================
    // OVERRIDDEN METHODS
    // =========================================================================
    
    /**
     * String representation of the offer.
     * @return Formatted offer info
     */
    @Override
    public String toString() {
        return String.format("%s from %s - %s %s", 
                product != null ? product.getName() : "Unknown",
                seller != null ? seller.getShopName() : "Unknown",
                getFormattedPrice(),
                hasDiscount() ? "(" + getFormattedDiscount() + ")" : "");
    }
}
