/**
 * =============================================================================
 * MESSAGE BUBBLE - Custom Chat Message Component
 * =============================================================================
 * 
 * OOP CONCEPTS DEMONSTRATED:
 * 1. INHERITANCE - Extends JavaFX HBox to create a custom component.
 * 
 * 2. ENCAPSULATION - Internal styling and layout are hidden from external code.
 * 
 * PURPOSE:
 * - Custom UI component for displaying chat messages
 * - Different styles for user messages vs system messages
 * - Creates the chat-based interface experience
 * 
 * =============================================================================
 */
package com.foodtender.view.components;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;

/**
 * Custom message bubble component for the chat interface.
 */
public class MessageBubble extends HBox {
    
    // =========================================================================
    // CONSTANTS
    // =========================================================================
    
    private static final String USER_BG_COLOR = "#4A90D9";
    private static final String SYSTEM_BG_COLOR = "#F0F0F0";
    private static final String USER_TEXT_COLOR = "#FFFFFF";
    private static final String SYSTEM_TEXT_COLOR = "#333333";
    
    // =========================================================================
    // FIELDS
    // =========================================================================
    
    private boolean isUserMessage;
    private VBox bubbleContainer;
    private Label senderLabel;
    private TextFlow messageFlow;
    
    // =========================================================================
    // CONSTRUCTORS
    // =========================================================================
    
    /**
     * Creates a message bubble.
     * 
     * @param message       The message text
     * @param isUserMessage true if from user, false if from system
     */
    public MessageBubble(String message, boolean isUserMessage) {
        this.isUserMessage = isUserMessage;
        initializeComponent(message);
    }
    
    /**
     * Creates a message bubble with sender name.
     * 
     * @param sender        Sender name
     * @param message       The message text
     * @param isUserMessage true if from user
     */
    public MessageBubble(String sender, String message, boolean isUserMessage) {
        this.isUserMessage = isUserMessage;
        initializeComponent(sender, message);
    }
    
    // =========================================================================
    // INITIALIZATION
    // =========================================================================
    
    /**
     * Initializes the component with just a message.
     */
    private void initializeComponent(String message) {
        initializeComponent(null, message);
    }
    
    /**
     * Initializes the component with sender and message.
     */
    private void initializeComponent(String sender, String message) {
        // Configure main container
        this.setMaxWidth(Double.MAX_VALUE);
        this.setPadding(new Insets(5, 15, 5, 15));
        
        // Set alignment based on message type
        if (isUserMessage) {
            this.setAlignment(Pos.CENTER_RIGHT);
        } else {
            this.setAlignment(Pos.CENTER_LEFT);
        }
        
        // Create bubble container
        bubbleContainer = new VBox(5);
        bubbleContainer.setMaxWidth(400);
        bubbleContainer.setPadding(new Insets(12, 16, 12, 16));
        
        // Apply bubble styling
        applyBubbleStyle();
        
        // Add sender label if provided
        if (sender != null && !sender.isEmpty()) {
            senderLabel = new Label(sender);
            senderLabel.setStyle(
                "-fx-font-size: 11px; " +
                "-fx-font-weight: bold; " +
                "-fx-text-fill: " + (isUserMessage ? "rgba(255,255,255,0.8)" : "#666666") + ";"
            );
            bubbleContainer.getChildren().add(senderLabel);
        }
        
        // Create message text
        Text messageText = new Text(message);
        messageText.setStyle(
            "-fx-fill: " + (isUserMessage ? USER_TEXT_COLOR : SYSTEM_TEXT_COLOR) + "; " +
            "-fx-font-size: 14px;"
        );
        
        messageFlow = new TextFlow(messageText);
        messageFlow.setMaxWidth(380);
        
        bubbleContainer.getChildren().add(messageFlow);
        this.getChildren().add(bubbleContainer);
    }
    
    /**
     * Applies visual styling to the bubble.
     */
    private void applyBubbleStyle() {
        String bgColor = isUserMessage ? USER_BG_COLOR : SYSTEM_BG_COLOR;
        String borderRadius = isUserMessage ? "18 18 4 18" : "18 18 18 4";
        
        bubbleContainer.setStyle(
            "-fx-background-color: " + bgColor + "; " +
            "-fx-background-radius: " + borderRadius + "; " +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 4, 0, 0, 2);"
        );
    }
    
    // =========================================================================
    // FACTORY METHODS
    // =========================================================================
    
    /**
     * Creates a user message bubble.
     * 
     * @param message The user's message
     * @return MessageBubble styled for user
     */
    public static MessageBubble userMessage(String message) {
        return new MessageBubble(message, true);
    }
    
    /**
     * Creates a system message bubble.
     * 
     * @param message The system message
     * @return MessageBubble styled for system
     */
    public static MessageBubble systemMessage(String message) {
        return new MessageBubble(message, false);
    }
    
    /**
     * Creates a system message with sender.
     * 
     * @param sender  Sender name (e.g., "🤖 FoodTender")
     * @param message The message
     * @return MessageBubble styled for system with sender
     */
    public static MessageBubble systemMessage(String sender, String message) {
        return new MessageBubble(sender, message, false);
    }
}
