/**
 * =============================================================================
 * TENDER REQUEST - Buyer's Food Request
 * =============================================================================
 * 
 * OOP CONCEPTS DEMONSTRATED:
 * 1. ENCAPSULATION - Private fields with controlled access.
 * 
 * 2. AGGREGATION - TenderRequest HAS-A collection of Offers.
 *    Offers belong to this tender but can exist independently.
 * 
 * 3. ASSOCIATION - TenderRequest is ASSOCIATED with a Buyer.
 *    The tender references the buyer who created it.
 * 
 * 4. COMPOSITION - TenderRequest owns the selectedOffer reference.
 * 
 * PURPOSE:
 * - Represents a buyer's request for food in the tender system
 * - Collects competitive offers from multiple sellers
 * - Tracks the tender lifecycle from creation to completion
 * 
 * =============================================================================
 */
package com.foodtender.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/**
 * TenderRequest class representing a buyer's food request.
 * 
 * When a buyer creates a tender, sellers compete by submitting offers.
 * The buyer then selects the best offer to complete the tender.
 */
public class TenderRequest {
    
    // =========================================================================
    // PRIVATE FIELDS (Encapsulation)
    // =========================================================================
    
    private String id;                      // Unique tender identifier
    private Buyer buyer;                    // The buyer who created this tender
    private String query;                   // What the buyer wants (e.g., "nasi padang")
    private Category preferredCategory;     // Preferred food category
    private double maxBudget;               // Maximum budget the buyer will pay
    private String additionalNotes;         // Special requirements or notes
    private LocalDateTime createdAt;        // When the tender was created
    private LocalDateTime expiresAt;        // When the tender expires
    private TenderStatus status;            // Current status of the tender
    private List<Offer> receivedOffers;     // All offers received from sellers
    private Offer selectedOffer;            // The winning offer (if selected)
    
    // =========================================================================
    // CONSTRUCTORS
    // =========================================================================
    
    /**
     * Default constructor.
     */
    public TenderRequest() {
        this.id = UUID.randomUUID().toString();
        this.createdAt = LocalDateTime.now();
        this.expiresAt = createdAt.plusHours(1); // Default 1 hour expiry
        this.status = TenderStatus.OPEN;
        this.receivedOffers = new ArrayList<>();
    }
    
    /**
     * Constructor with buyer and query.
     * 
     * @param buyer The buyer creating this tender
     * @param query What the buyer wants
     */
    public TenderRequest(Buyer buyer, String query) {
        this();
        this.buyer = buyer;
        this.query = query;
        this.preferredCategory = Category.findByKeyword(query);
    }
    
    /**
     * Full constructor with all details.
     * 
     * @param buyer           The buyer creating this tender
     * @param query           What the buyer wants
     * @param category        Preferred category
     * @param maxBudget       Maximum budget
     * @param additionalNotes Special requirements
     */
    public TenderRequest(Buyer buyer, String query, Category category,
                         double maxBudget, String additionalNotes) {
        this();
        this.buyer = buyer;
        this.query = query;
        this.preferredCategory = category != null ? category : Category.findByKeyword(query);
        this.maxBudget = maxBudget;
        this.additionalNotes = additionalNotes;
    }
    
    // =========================================================================
    // GETTER METHODS
    // =========================================================================
    
    /**
     * Gets the unique identifier.
     * @return Tender ID
     */
    public String getId() {
        return id;
    }
    
    /**
     * Gets the buyer who created this tender.
     * @return Buyer object
     */
    public Buyer getBuyer() {
        return buyer;
    }
    
    /**
     * Gets the search query.
     * @return Query string
     */
    public String getQuery() {
        return query;
    }
    
    /**
     * Gets the preferred category.
     * @return Category enum value
     */
    public Category getPreferredCategory() {
        return preferredCategory;
    }
    
    /**
     * Gets the maximum budget.
     * @return Budget value
     */
    public double getMaxBudget() {
        return maxBudget;
    }
    
    /**
     * Gets the additional notes.
     * @return Notes string
     */
    public String getAdditionalNotes() {
        return additionalNotes;
    }
    
    /**
     * Gets the creation timestamp.
     * @return Creation LocalDateTime
     */
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    /**
     * Gets the expiration timestamp.
     * @return Expiration LocalDateTime
     */
    public LocalDateTime getExpiresAt() {
        return expiresAt;
    }
    
    /**
     * Gets the current status.
     * @return TenderStatus enum value
     */
    public TenderStatus getStatus() {
        return status;
    }
    
    /**
     * Gets all received offers.
     * @return List of Offer objects
     */
    public List<Offer> getReceivedOffers() {
        return receivedOffers;
    }
    
    /**
     * Gets the selected winning offer.
     * @return Selected Offer or null if not yet selected
     */
    public Offer getSelectedOffer() {
        return selectedOffer;
    }
    
    // =========================================================================
    // SETTER METHODS
    // =========================================================================
    
    /**
     * Sets the query.
     * @param query New query string
     */
    public void setQuery(String query) {
        this.query = query;
    }
    
    /**
     * Sets the preferred category.
     * @param category New category
     */
    public void setPreferredCategory(Category category) {
        this.preferredCategory = category;
    }
    
    /**
     * Sets the maximum budget.
     * @param maxBudget New budget
     */
    public void setMaxBudget(double maxBudget) {
        this.maxBudget = maxBudget;
    }
    
    /**
     * Sets the additional notes.
     * @param additionalNotes New notes
     */
    public void setAdditionalNotes(String additionalNotes) {
        this.additionalNotes = additionalNotes;
    }
    
    /**
     * Sets the status.
     * @param status New status
     */
    public void setStatus(TenderStatus status) {
        this.status = status;
    }
    
    // =========================================================================
    // BUSINESS METHODS
    // =========================================================================
    
    /**
     * Adds an offer to this tender.
     * Only accepts offers when tender is OPEN.
     * 
     * @param offer The offer to add
     * @return true if offer was added successfully
     */
    public boolean addOffer(Offer offer) {
        if (status == TenderStatus.OPEN && offer != null) {
            receivedOffers.add(offer);
            return true;
        }
        return false;
    }
    
    /**
     * Selects the winning offer and completes the tender.
     * This is the core action that ends the tender!
     * 
     * @param offer The winning offer
     * @return true if selection was successful
     */
    public boolean selectWinningOffer(Offer offer) {
        if (!status.isFinalized() && receivedOffers.contains(offer)) {
            // Mark previous selection as not selected (if any)
            if (selectedOffer != null) {
                selectedOffer = null;
            }
            
            // Mark new offer as selected
            offer.markAsSelected();
            this.selectedOffer = offer;
            this.status = TenderStatus.COMPLETED;
            return true;
        }
        return false;
    }
    
    /**
     * Gets offers sorted by price (cheapest first).
     * This helps buyers find the best deals!
     * 
     * @return Sorted list of offers
     */
    public List<Offer> getOffersSortedByPrice() {
        List<Offer> sorted = new ArrayList<>(receivedOffers);
        Collections.sort(sorted); // Uses Offer's compareTo method
        return sorted;
    }
    
    /**
     * Gets the cheapest offer.
     * @return Cheapest offer or null if no offers
     */
    public Offer getCheapestOffer() {
        List<Offer> sorted = getOffersSortedByPrice();
        return sorted.isEmpty() ? null : sorted.get(0);
    }
    
    /**
     * Gets offers within the buyer's budget.
     * 
     * @return List of affordable offers
     */
    public List<Offer> getOffersWithinBudget() {
        if (maxBudget <= 0) {
            return receivedOffers;
        }
        
        List<Offer> affordable = new ArrayList<>();
        for (Offer offer : receivedOffers) {
            if (offer.getOfferedPrice() <= maxBudget) {
                affordable.add(offer);
            }
        }
        Collections.sort(affordable);
        return affordable;
    }
    
    /**
     * Gets the number of offers received.
     * @return Count of offers
     */
    public int getOfferCount() {
        return receivedOffers.size();
    }
    
    /**
     * Checks if the tender is still accepting offers.
     * @return true if OPEN status
     */
    public boolean isAcceptingOffers() {
        return status == TenderStatus.OPEN;
    }
    
    /**
     * Cancels the tender.
     * @return true if cancelled successfully
     */
    public boolean cancel() {
        if (!status.isFinalized()) {
            this.status = TenderStatus.CANCELLED;
            return true;
        }
        return false;
    }
    
    /**
     * Gets the formatted max budget.
     * @return Formatted budget string
     */
    public String getFormattedBudget() {
        if (maxBudget <= 0) return "No limit";
        return String.format("Max Rp %,.0f", maxBudget);
    }
    
    // =========================================================================
    // OVERRIDDEN METHODS
    // =========================================================================
    
    /**
     * String representation of the tender.
     * @return Formatted tender info
     */
    @Override
    public String toString() {
        return String.format("Tender: \"%s\" [%s] - %d offers received", 
                query, status.getDisplayName(), receivedOffers.size());
    }
}
