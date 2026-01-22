/**
 * =============================================================================
 * OFFER CARD - Custom Card Component for Displaying Offers
 * =============================================================================
 * 
 * OOP CONCEPTS DEMONSTRATED:
 * 1. INHERITANCE - Extends JavaFX VBox to create a custom card component.
 * 
 * 2. COMPOSITION - Contains multiple child components (labels, buttons).
 * 
 * 3. ENCAPSULATION - Internal layout and styling are hidden.
 * 
 * PURPOSE:
 * - Displays a seller's offer in a card format
 * - Shows product name, seller, price, discount, and delivery time
 * - Provides a "Select" button for choosing the offer
 * 
 * =============================================================================
 */
package com.foodtender.view.components;

import com.foodtender.model.Offer;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

import java.util.function.Consumer;

/**
 * Custom card component for displaying offer details.
 * 
 * Each card shows the offer from a seller and allows selection.
 */
public class OfferCard extends VBox {
    
    // =========================================================================
    // CONSTANTS
    // =========================================================================
    
    private static final String CARD_BG = "#FFFFFF";
    private static final String BORDER_COLOR = "#E0E0E0";
    private static final String PRIMARY_COLOR = "#4A90D9";
    private static final String SUCCESS_COLOR = "#4CAF50";
    private static final String TEXT_PRIMARY = "#333333";
    private static final String TEXT_SECONDARY = "#666666";
    
    // =========================================================================
    // FIELDS
    // =========================================================================
    
    private Offer offer;
    private Consumer<Offer> onSelectCallback;
    private boolean isSelected;
    
    // UI Components
    private Label productNameLabel;
    private Label sellerNameLabel;
    private Label priceLabel;
    private Label discountLabel;
    private Label deliveryLabel;
    private Label ratingLabel;
    private Button selectButton;
    
    // =========================================================================
    // CONSTRUCTOR
    // =========================================================================
    
    /**
     * Creates an offer card.
     * 
     * @param offer    The offer to display
     * @param onSelect Callback when offer is selected
     */
    public OfferCard(Offer offer, Consumer<Offer> onSelect) {
        this.offer = offer;
        this.onSelectCallback = onSelect;
        this.isSelected = offer.isSelected();
        initializeCard();
    }
    
    // =========================================================================
    // INITIALIZATION
    // =========================================================================
    
    /**
     * Initializes the card layout and components.
     */
    private void initializeCard() {
        // Configure card container
        this.setSpacing(10);
        this.setPadding(new Insets(16));
        this.setMinWidth(280);
        this.setMaxWidth(320);
        
        applyCardStyle();
        
        // Create header with product and seller
        createHeader();
        
        // Create price section
        createPriceSection();
        
        // Create info section (delivery, rating)
        createInfoSection();
        
        // Create select button
        createSelectButton();
    }
    
    /**
     * Creates the header with product and seller names.
     */
    private void createHeader() {
        VBox header = new VBox(4);
        
        // Product name
        productNameLabel = new Label(offer.getProduct().getName());
        productNameLabel.setStyle(
            "-fx-font-size: 16px; " +
            "-fx-font-weight: bold; " +
            "-fx-text-fill: " + TEXT_PRIMARY + ";"
        );
        productNameLabel.setWrapText(true);
        
        // Seller name with rating
        HBox sellerRow = new HBox(8);
        sellerRow.setAlignment(Pos.CENTER_LEFT);
        
        sellerNameLabel = new Label(offer.getSeller().getShopName());
        sellerNameLabel.setStyle(
            "-fx-font-size: 13px; " +
            "-fx-text-fill: " + TEXT_SECONDARY + ";"
        );
        
        ratingLabel = new Label(offer.getSeller().getFormattedRating());
        ratingLabel.setStyle(
            "-fx-font-size: 12px; " +
            "-fx-text-fill: #FFC107; " +
            "-fx-font-weight: bold;"
        );
        
        sellerRow.getChildren().addAll(sellerNameLabel, ratingLabel);
        
        header.getChildren().addAll(productNameLabel, sellerRow);
        this.getChildren().add(header);
    }
    
    /**
     * Creates the price section with discount badge.
     */
    private void createPriceSection() {
        VBox priceSection = new VBox(4);
        
        // Main price
        priceLabel = new Label(offer.getFormattedPrice());
        priceLabel.setStyle(
            "-fx-font-size: 22px; " +
            "-fx-font-weight: bold; " +
            "-fx-text-fill: " + PRIMARY_COLOR + ";"
        );
        
        priceSection.getChildren().add(priceLabel);
        
        // Discount badge (if applicable)
        if (offer.hasDiscount()) {
            HBox discountBox = new HBox(8);
            discountBox.setAlignment(Pos.CENTER_LEFT);
            
            // Original price (strikethrough)
            Label originalPrice = new Label(offer.getProduct().getFormattedPrice());
            originalPrice.setStyle(
                "-fx-font-size: 12px; " +
                "-fx-text-fill: #999999; " +
                "-fx-strikethrough: true;"
            );
            
            // Discount percentage
            discountLabel = new Label(String.format("-%.0f%%", offer.getDiscountPercentage()));
            discountLabel.setStyle(
                "-fx-font-size: 11px; " +
                "-fx-text-fill: white; " +
                "-fx-background-color: " + SUCCESS_COLOR + "; " +
                "-fx-background-radius: 4; " +
                "-fx-padding: 2 6 2 6; " +
                "-fx-font-weight: bold;"
            );
            
            discountBox.getChildren().addAll(originalPrice, discountLabel);
            priceSection.getChildren().add(discountBox);
        }
        
        this.getChildren().add(priceSection);
    }
    
    /**
     * Creates the info section with delivery time.
     */
    private void createInfoSection() {
        HBox infoSection = new HBox(16);
        infoSection.setAlignment(Pos.CENTER_LEFT);
        
        // Delivery time
        Label deliveryIcon = new Label("🚚");
        deliveryLabel = new Label(offer.getFormattedDeliveryTime());
        deliveryLabel.setStyle(
            "-fx-font-size: 12px; " +
            "-fx-text-fill: " + TEXT_SECONDARY + ";"
        );
        
        HBox deliveryBox = new HBox(4);
        deliveryBox.setAlignment(Pos.CENTER_LEFT);
        deliveryBox.getChildren().addAll(deliveryIcon, deliveryLabel);
        
        infoSection.getChildren().add(deliveryBox);
        
        this.getChildren().add(infoSection);
    }
    
    /**
     * Creates the select button.
     */
    private void createSelectButton() {
        // Spacer
        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);
        this.getChildren().add(spacer);
        
        // Button
        selectButton = new Button(isSelected ? "✓ Selected" : "Select This Offer");
        selectButton.setMaxWidth(Double.MAX_VALUE);
        selectButton.setPadding(new Insets(10, 16, 10, 16));
        
        updateButtonStyle();
        
        // Click handler
        selectButton.setOnAction(e -> {
            if (onSelectCallback != null && !isSelected) {
                onSelectCallback.accept(offer);
            }
        });
        
        this.getChildren().add(selectButton);
    }
    
    // =========================================================================
    // STYLING
    // =========================================================================
    
    /**
     * Applies the card container style.
     */
    private void applyCardStyle() {
        String borderColor = isSelected ? PRIMARY_COLOR : BORDER_COLOR;
        String shadow = isSelected ? "0.15" : "0.08";
        
        this.setStyle(
            "-fx-background-color: " + CARD_BG + "; " +
            "-fx-background-radius: 12; " +
            "-fx-border-color: " + borderColor + "; " +
            "-fx-border-width: " + (isSelected ? "2" : "1") + "; " +
            "-fx-border-radius: 12; " +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0," + shadow + "), 8, 0, 0, 2);"
        );
    }
    
    /**
     * Updates the button style based on selection state.
     */
    private void updateButtonStyle() {
        if (isSelected) {
            selectButton.setStyle(
                "-fx-background-color: " + SUCCESS_COLOR + "; " +
                "-fx-text-fill: white; " +
                "-fx-font-size: 14px; " +
                "-fx-font-weight: bold; " +
                "-fx-background-radius: 8; " +
                "-fx-cursor: default;"
            );
            selectButton.setDisable(true);
        } else {
            selectButton.setStyle(
                "-fx-background-color: " + PRIMARY_COLOR + "; " +
                "-fx-text-fill: white; " +
                "-fx-font-size: 14px; " +
                "-fx-font-weight: bold; " +
                "-fx-background-radius: 8; " +
                "-fx-cursor: hand;"
            );
        }
    }
    
    // =========================================================================
    // PUBLIC METHODS
    // =========================================================================
    
    /**
     * Marks this card as selected.
     */
    public void markAsSelected() {
        this.isSelected = true;
        selectButton.setText("✓ Selected");
        updateButtonStyle();
        applyCardStyle();
    }
    
    /**
     * Gets the offer displayed in this card.
     * @return The Offer object
     */
    public Offer getOffer() {
        return offer;
    }
}
