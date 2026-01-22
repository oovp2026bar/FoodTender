/**
 * =============================================================================
 * BUYER - The KING of the System
 * =============================================================================
 * 
 * OOP CONCEPTS DEMONSTRATED:
 * 1. INHERITANCE - Buyer extends the abstract User class, inheriting all
 *    common properties (id, name, email, phone) and implementing abstract methods.
 * 
 * 2. ENCAPSULATION - Private fields with public getters/setters.
 * 
 * 3. COMPOSITION - Buyer HAS-A list of TenderRequests (tender history).
 *    This represents a "whole-part" relationship where the buyer owns tenders.
 * 
 * PURPOSE:
 * - Represents the buyer in the Food Tender system
 * - Buyers are the "KING" - the system focuses on finding them the best deals
 * - Can create tender requests and select winning offers
 * 
 * =============================================================================
 */
package com.foodtender.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Buyer class representing a customer who wants to purchase food.
 * 
 * In the tender model, the buyer creates requests and sellers compete
 * to offer the best price. The buyer always gets the best deal!
 */
public class Buyer extends User {
    
    // =========================================================================
    // PRIVATE FIELDS (Encapsulation)
    // =========================================================================
    
    /**
     * History of all tender requests made by this buyer.
     * This demonstrates COMPOSITION - the buyer owns these tenders.
     */
    private List<TenderRequest> tenderHistory;
    
    /**
     * Buyer's preferred delivery location.
     */
    private String preferredLocation;
    
    /**
     * Maximum budget the buyer typically wants to spend.
     */
    private double maxBudget;
    
    // =========================================================================
    // CONSTRUCTORS
    // =========================================================================
    
    /**
     * Default constructor - creates a buyer with empty history.
     */
    public Buyer() {
        super();
        this.tenderHistory = new ArrayList<>();
    }
    
    /**
     * Constructor with basic user information.
     * 
     * @param name  Buyer's full name
     * @param email Buyer's email address
     * @param phone Buyer's phone number
     */
    public Buyer(String name, String email, String phone) {
        super(name, email, phone);
        this.tenderHistory = new ArrayList<>();
    }
    
    /**
     * Full constructor with all details including location and budget.
     * 
     * @param name              Buyer's full name
     * @param email             Buyer's email address
     * @param phone             Buyer's phone number
     * @param preferredLocation Default delivery location
     * @param maxBudget         Maximum budget preference
     */
    public Buyer(String name, String email, String phone, 
                 String preferredLocation, double maxBudget) {
        super(name, email, phone);
        this.tenderHistory = new ArrayList<>();
        this.preferredLocation = preferredLocation;
        this.maxBudget = maxBudget;
    }
    
    // =========================================================================
    // GETTER METHODS
    // =========================================================================
    
    /**
     * Gets the history of all tender requests made by this buyer.
     * @return List of TenderRequest objects
     */
    public List<TenderRequest> getTenderHistory() {
        return tenderHistory;
    }
    
    /**
     * Gets the buyer's preferred delivery location.
     * @return Preferred location string
     */
    public String getPreferredLocation() {
        return preferredLocation;
    }
    
    /**
     * Gets the buyer's maximum budget preference.
     * @return Maximum budget amount
     */
    public double getMaxBudget() {
        return maxBudget;
    }
    
    // =========================================================================
    // SETTER METHODS
    // =========================================================================
    
    /**
     * Sets the buyer's preferred delivery location.
     * @param preferredLocation The new preferred location
     */
    public void setPreferredLocation(String preferredLocation) {
        this.preferredLocation = preferredLocation;
    }
    
    /**
     * Sets the buyer's maximum budget preference.
     * @param maxBudget The new maximum budget
     */
    public void setMaxBudget(double maxBudget) {
        this.maxBudget = maxBudget;
    }
    
    // =========================================================================
    // BUSINESS METHODS
    // =========================================================================
    
    /**
     * Creates a new tender request for the buyer.
     * This is the main action a buyer takes - requesting food!
     * 
     * @param query           What the buyer wants (e.g., "nasi padang")
     * @param category        The food category
     * @param maxBudget       Maximum budget for this request
     * @param additionalNotes Any special requirements
     * @return The newly created TenderRequest
     */
    public TenderRequest createTenderRequest(String query, Category category, 
                                              double maxBudget, String additionalNotes) {
        TenderRequest tender = new TenderRequest(this, query, category, 
                                                  maxBudget, additionalNotes);
        tenderHistory.add(tender);
        return tender;
    }
    
    /**
     * Selects the winning offer from a tender request.
     * This completes the tender and awards it to the chosen seller.
     * 
     * @param tender The tender request to complete
     * @param offer  The winning offer selected by the buyer
     */
    public void selectOffer(TenderRequest tender, Offer offer) {
        if (tenderHistory.contains(tender)) {
            tender.selectWinningOffer(offer);
        }
    }
    
    /**
     * Gets the count of completed tenders.
     * @return Number of completed tender requests
     */
    public int getCompletedTendersCount() {
        return (int) tenderHistory.stream()
                .filter(t -> t.getStatus() == TenderStatus.COMPLETED)
                .count();
    }
    
    /**
     * Gets the count of active (open) tenders.
     * @return Number of active tender requests
     */
    public int getActiveTendersCount() {
        return (int) tenderHistory.stream()
                .filter(t -> t.getStatus().isActive())
                .count();
    }
    
    // =========================================================================
    // OVERRIDDEN METHODS
    // =========================================================================
    
    /**
     * Returns the user type - implements abstract method from User.
     * @return "Buyer"
     */
    @Override
    public String getUserType() {
        return "Buyer";
    }
    
    /**
     * String representation of the buyer.
     * @return Formatted buyer information
     */
    @Override
    public String toString() {
        return String.format("Buyer: %s (Completed: %d, Active: %d)", 
                getName(), getCompletedTendersCount(), getActiveTendersCount());
    }
}
