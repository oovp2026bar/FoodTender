/**
 * =============================================================================
 * TENDER SERVICE - Business Logic for Tenders
 * =============================================================================
 * 
 * OOP CONCEPTS DEMONSTRATED:
 * 1. SINGLE RESPONSIBILITY PRINCIPLE - This service handles ONLY tender
 *    business logic, keeping concerns separated.
 * 
 * 2. DEPENDENCY INJECTION - Uses DataProvider to get data, promoting
 *    loose coupling and easier testing.
 * 
 * PURPOSE:
 * - Central business logic for tender operations
 * - Creates tenders, finds offers, manages tender lifecycle
 * - Acts as the bridge between UI and data layer
 * 
 * =============================================================================
 */
package com.foodtender.service;

import com.foodtender.model.*;
import java.util.List;

/**
 * Service class handling all tender-related business operations.
 */
public class TenderService {
    
    // =========================================================================
    // DEPENDENCIES
    // =========================================================================
    
    private final DataProvider dataProvider;
    private final Buyer currentBuyer;
    
    // =========================================================================
    // CONSTRUCTOR
    // =========================================================================
    
    /**
     * Constructor with dependency injection.
     */
    public TenderService() {
        this.dataProvider = DataProvider.getInstance();
        this.currentBuyer = dataProvider.getDefaultBuyer();
    }
    
    /**
     * Constructor with custom buyer.
     * @param buyer The buyer to use
     */
    public TenderService(Buyer buyer) {
        this.dataProvider = DataProvider.getInstance();
        this.currentBuyer = buyer;
    }
    
    // =========================================================================
    // TENDER OPERATIONS
    // =========================================================================
    
    /**
     * Creates a new tender from a buyer's query.
     * This is the main entry point for the tender process!
     * 
     * @param query What the buyer wants (e.g., "nasi padang")
     * @return The created TenderRequest with offers
     */
    public TenderRequest createTender(String query) {
        return createTender(query, 0, null);
    }
    
    /**
     * Creates a tender with budget and notes.
     * 
     * @param query     What the buyer wants
     * @param maxBudget Maximum budget (0 for no limit)
     * @param notes     Additional requirements
     * @return The created TenderRequest with offers
     */
    public TenderRequest createTender(String query, double maxBudget, String notes) {
        // Detect category from query
        Category category = Category.findByKeyword(query);
        
        // Create the tender request
        TenderRequest tender = currentBuyer.createTenderRequest(
            query, category, maxBudget, notes
        );
        
        // Generate offers from sellers
        dataProvider.generateOffersForTender(tender);
        
        return tender;
    }
    
    /**
     * Gets all offers for a tender, sorted by price.
     * 
     * @param tender The tender request
     * @return Sorted list of offers (cheapest first)
     */
    public List<Offer> getOffersSortedByPrice(TenderRequest tender) {
        return tender.getOffersSortedByPrice();
    }
    
    /**
     * Gets offers within budget.
     * 
     * @param tender The tender request
     * @return List of affordable offers
     */
    public List<Offer> getAffordableOffers(TenderRequest tender) {
        return tender.getOffersWithinBudget();
    }
    
    /**
     * Selects a winning offer for the tender.
     * Completes the tender and awards it to the seller.
     * 
     * @param tender The tender request
     * @param offer  The winning offer
     * @return true if selection successful
     */
    public boolean selectOffer(TenderRequest tender, Offer offer) {
        return tender.selectWinningOffer(offer);
    }
    
    /**
     * Cancels a tender.
     * 
     * @param tender The tender to cancel
     * @return true if cancelled successfully
     */
    public boolean cancelTender(TenderRequest tender) {
        return tender.cancel();
    }
    
    /**
     * Gets the cheapest offer for a tender.
     * 
     * @param tender The tender request
     * @return The cheapest offer, or null if no offers
     */
    public Offer getCheapestOffer(TenderRequest tender) {
        return tender.getCheapestOffer();
    }
    
    // =========================================================================
    // SEARCH OPERATIONS
    // =========================================================================
    
    /**
     * Searches for products matching a query.
     * 
     * @param query Search query
     * @return List of matching products
     */
    public List<Product> searchProducts(String query) {
        return dataProvider.findProducts(query);
    }
    
    /**
     * Gets all available sellers.
     * 
     * @return List of sellers
     */
    public List<Seller> getAllSellers() {
        return dataProvider.getAllSellers();
    }
    
    /**
     * Gets the current buyer.
     * 
     * @return Current buyer object
     */
    public Buyer getCurrentBuyer() {
        return currentBuyer;
    }
    
    /**
     * Gets the buyer's tender history.
     * 
     * @return List of past tender requests
     */
    public List<TenderRequest> getTenderHistory() {
        return currentBuyer.getTenderHistory();
    }
}
