/**
 * =============================================================================
 * TENDER STATUS - Enumeration for Tender Lifecycle States
 * =============================================================================
 * 
 * OOP CONCEPTS DEMONSTRATED:
 * 1. ENUMERATION - Fixed set of states for tender lifecycle management.
 *    Provides type safety and prevents invalid status values.
 * 
 * PURPOSE:
 * - Tracks the current state of a tender request
 * - Enables state-based logic in the application
 * - Provides clear visual indicators in the UI
 * 
 * =============================================================================
 */
package com.foodtender.model;

/**
 * Enum representing the lifecycle states of a Tender Request.
 * 
 * A tender goes through these states:
 * OPEN -> IN_PROGRESS -> COMPLETED (or CANCELLED/EXPIRED)
 */
public enum TenderStatus {
    
    // =========================================================================
    // ENUM VALUES
    // =========================================================================
    
    /**
     * OPEN - The tender is newly created and accepting offers.
     * Sellers can submit their competitive offers at this stage.
     */
    OPEN("Open", "🟢", "#4CAF50"),
    
    /**
     * IN_PROGRESS - Offers are being reviewed by the buyer.
     * No new offers can be submitted.
     */
    IN_PROGRESS("In Progress", "🟡", "#FFC107"),
    
    /**
     * COMPLETED - The buyer has selected a winning offer.
     * The tender is successfully closed.
     */
    COMPLETED("Completed", "✅", "#2196F3"),
    
    /**
     * CANCELLED - The buyer cancelled the tender.
     * No offer was selected.
     */
    CANCELLED("Cancelled", "❌", "#F44336"),
    
    /**
     * EXPIRED - The tender expired without selection.
     * Time limit was reached.
     */
    EXPIRED("Expired", "⏰", "#9E9E9E");
    
    // =========================================================================
    // PRIVATE FIELDS
    // =========================================================================
    
    private final String displayName;   // Human-readable name
    private final String icon;          // Emoji icon for UI
    private final String colorHex;      // Color code for styling
    
    // =========================================================================
    // CONSTRUCTOR
    // =========================================================================
    
    /**
     * Private constructor for enum values.
     * 
     * @param displayName Human-readable status name
     * @param icon        Emoji icon for visual representation
     * @param colorHex    Hex color code for styling
     */
    TenderStatus(String displayName, String icon, String colorHex) {
        this.displayName = displayName;
        this.icon = icon;
        this.colorHex = colorHex;
    }
    
    // =========================================================================
    // GETTER METHODS
    // =========================================================================
    
    /**
     * Gets the display name of the status.
     * @return Human-readable status name
     */
    public String getDisplayName() {
        return displayName;
    }
    
    /**
     * Gets the icon for the status.
     * @return Emoji icon string
     */
    public String getIcon() {
        return icon;
    }
    
    /**
     * Gets the color hex code for the status.
     * @return Hex color code (e.g., "#4CAF50")
     */
    public String getColorHex() {
        return colorHex;
    }
    
    /**
     * Checks if the tender is still active (can receive actions).
     * @return true if OPEN or IN_PROGRESS
     */
    public boolean isActive() {
        return this == OPEN || this == IN_PROGRESS;
    }
    
    /**
     * Checks if the tender is finalized (no more changes possible).
     * @return true if COMPLETED, CANCELLED, or EXPIRED
     */
    public boolean isFinalized() {
        return this == COMPLETED || this == CANCELLED || this == EXPIRED;
    }
    
    /**
     * Returns the display name with icon.
     * @return Formatted string like "🟢 Open"
     */
    @Override
    public String toString() {
        return icon + " " + displayName;
    }
}
