/**
 * =============================================================================
 * MAIN CONTROLLER - Chat Interface Controller
 * =============================================================================
 * 
 * OOP CONCEPTS DEMONSTRATED:
 * 1. MVC PATTERN - This is the Controller in Model-View-Controller.
 *    It mediates between the UI (View) and business logic (Model/Service).
 * 
 * 2. DEPENDENCY INJECTION - Uses TenderService for business operations.
 * 
 * 3. ENCAPSULATION - Internal state and methods are properly organized.
 * 
 * PURPOSE:
 * - Controls the main chat-based user interface
 * - Handles user input and displays results
 * - Manages the tender creation and selection flow
 * 
 * =============================================================================
 */
package com.foodtender.controller;

import com.foodtender.model.*;
import com.foodtender.service.TenderService;
import com.foodtender.view.components.MessageBubble;
import com.foodtender.view.components.OfferCard;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import java.util.ArrayList;
import java.util.List;

/**
 * Main controller for the Food Tender chat interface.
 */
public class MainController {
    
    // =========================================================================
    // CONSTANTS
    // =========================================================================
    
    private static final String PRIMARY_COLOR = "#4A90D9";
    private static final String BG_COLOR = "#F5F7FA";
    private static final String CARD_BG = "#FFFFFF";
    
    // =========================================================================
    // SERVICES
    // =========================================================================
    
    private TenderService tenderService;
    
    // =========================================================================
    // UI COMPONENTS
    // =========================================================================
    
    private BorderPane mainLayout;
    private VBox chatContainer;
    private ScrollPane chatScrollPane;
    private TextField inputField;
    private Button sendButton;
    private VBox offersContainer;
    private ScrollPane offersScrollPane;
    private Label offersTitle;
    
    // =========================================================================
    // STATE
    // =========================================================================
    
    private TenderRequest currentTender;
    private List<OfferCard> currentOfferCards;
    
    // =========================================================================
    // CONSTRUCTOR
    // =========================================================================
    
    /**
     * Creates the main controller and initializes the UI.
     */
    public MainController() {
        this.tenderService = new TenderService();
        this.currentOfferCards = new ArrayList<>();
        initializeUI();
        showWelcomeMessage();
    }
    
    // =========================================================================
    // UI INITIALIZATION
    // =========================================================================
    
    /**
     * Initializes all UI components.
     */
    private void initializeUI() {
        mainLayout = new BorderPane();
        mainLayout.setStyle("-fx-background-color: " + BG_COLOR + ";");
        
        // Create header
        createHeader();
        
        // Create main content (chat + offers)
        createMainContent();
    }
    
    /**
     * Creates the header section.
     */
    private void createHeader() {
        HBox header = new HBox();
        header.setAlignment(Pos.CENTER_LEFT);
        header.setPadding(new Insets(16, 24, 16, 24));
        header.setStyle(
            "-fx-background-color: " + PRIMARY_COLOR + "; " +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 8, 0, 0, 2);"
        );
        
        // Logo/Title
        Label titleLabel = new Label("🍽️ Food Tender");
        titleLabel.setFont(Font.font("System", FontWeight.BOLD, 22));
        titleLabel.setStyle("-fx-text-fill: white;");
        
        // Subtitle
        VBox titleBox = new VBox(2);
        Label subtitleLabel = new Label("Buyers are KINGS - Get the Best Deals!");
        subtitleLabel.setStyle("-fx-text-fill: rgba(255,255,255,0.85); -fx-font-size: 12px;");
        titleBox.getChildren().addAll(titleLabel, subtitleLabel);
        
        // Spacer
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        
        // User info
        Label userLabel = new Label("👤 " + tenderService.getCurrentBuyer().getName());
        userLabel.setStyle("-fx-text-fill: white; -fx-font-size: 14px;");
        
        header.getChildren().addAll(titleBox, spacer, userLabel);
        mainLayout.setTop(header);
    }
    
    /**
     * Creates the main content area with chat and offers.
     */
    private void createMainContent() {
        HBox content = new HBox(0);
        content.setAlignment(Pos.TOP_LEFT);
        
        // Left side: Chat area
        VBox chatArea = createChatArea();
        HBox.setHgrow(chatArea, Priority.ALWAYS);
        
        // Right side: Offers area
        VBox offersArea = createOffersArea();
        offersArea.setMinWidth(360);
        offersArea.setPrefWidth(360);
        
        content.getChildren().addAll(chatArea, offersArea);
        mainLayout.setCenter(content);
    }
    
    /**
     * Creates the chat area with messages and input.
     */
    private VBox createChatArea() {
        VBox chatArea = new VBox(0);
        chatArea.setStyle("-fx-background-color: " + BG_COLOR + ";");
        
        // Chat messages container
        chatContainer = new VBox(8);
        chatContainer.setPadding(new Insets(16));
        chatContainer.setStyle("-fx-background-color: transparent;");
        
        chatScrollPane = new ScrollPane(chatContainer);
        chatScrollPane.setFitToWidth(true);
        chatScrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        chatScrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        chatScrollPane.setStyle(
            "-fx-background: " + BG_COLOR + "; " +
            "-fx-background-color: " + BG_COLOR + "; " +
            "-fx-border-color: transparent;"
        );
        VBox.setVgrow(chatScrollPane, Priority.ALWAYS);
        
        // Input area
        HBox inputArea = createInputArea();
        
        chatArea.getChildren().addAll(chatScrollPane, inputArea);
        return chatArea;
    }
    
    /**
     * Creates the input area with text field and send button.
     */
    private HBox createInputArea() {
        HBox inputArea = new HBox(12);
        inputArea.setAlignment(Pos.CENTER);
        inputArea.setPadding(new Insets(16, 24, 16, 24));
        inputArea.setStyle(
            "-fx-background-color: " + CARD_BG + "; " +
            "-fx-border-color: #E0E0E0; " +
            "-fx-border-width: 1 0 0 0;"
        );
        
        // Text field
        inputField = new TextField();
        inputField.setPromptText("I want... (e.g., nasi padang, ayam geprek, bakso)");
        inputField.setPrefHeight(45);
        inputField.setStyle(
            "-fx-background-color: #F0F2F5; " +
            "-fx-background-radius: 22; " +
            "-fx-border-color: transparent; " +
            "-fx-font-size: 14px; " +
            "-fx-padding: 0 20 0 20;"
        );
        HBox.setHgrow(inputField, Priority.ALWAYS);
        
        // Enter key handler
        inputField.setOnAction(e -> handleSendMessage());
        
        // Send button
        sendButton = new Button("Send");
        sendButton.setPrefHeight(45);
        sendButton.setPrefWidth(100);
        sendButton.setStyle(
            "-fx-background-color: " + PRIMARY_COLOR + "; " +
            "-fx-text-fill: white; " +
            "-fx-font-size: 14px; " +
            "-fx-font-weight: bold; " +
            "-fx-background-radius: 22; " +
            "-fx-cursor: hand;"
        );
        sendButton.setOnAction(e -> handleSendMessage());
        
        inputArea.getChildren().addAll(inputField, sendButton);
        return inputArea;
    }
    
    /**
     * Creates the offers display area.
     */
    private VBox createOffersArea() {
        VBox offersArea = new VBox(0);
        offersArea.setStyle(
            "-fx-background-color: " + CARD_BG + "; " +
            "-fx-border-color: #E0E0E0; " +
            "-fx-border-width: 0 0 0 1;"
        );
        
        // Header
        HBox header = new HBox();
        header.setAlignment(Pos.CENTER_LEFT);
        header.setPadding(new Insets(16, 20, 16, 20));
        header.setStyle("-fx-border-color: #E0E0E0; -fx-border-width: 0 0 1 0;");
        
        offersTitle = new Label("📋 Available Offers");
        offersTitle.setFont(Font.font("System", FontWeight.BOLD, 16));
        offersTitle.setStyle("-fx-text-fill: #333333;");
        
        header.getChildren().add(offersTitle);
        
        // Offers container
        offersContainer = new VBox(12);
        offersContainer.setPadding(new Insets(16));
        offersContainer.setAlignment(Pos.TOP_CENTER);
        
        // Empty state
        showEmptyOffersState();
        
        offersScrollPane = new ScrollPane(offersContainer);
        offersScrollPane.setFitToWidth(true);
        offersScrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        offersScrollPane.setStyle(
            "-fx-background: " + CARD_BG + "; " +
            "-fx-background-color: " + CARD_BG + "; " +
            "-fx-border-color: transparent;"
        );
        VBox.setVgrow(offersScrollPane, Priority.ALWAYS);
        
        offersArea.getChildren().addAll(header, offersScrollPane);
        return offersArea;
    }
    
    // =========================================================================
    // MESSAGE HANDLING
    // =========================================================================
    
    /**
     * Shows the welcome message when the app starts.
     */
    private void showWelcomeMessage() {
        addSystemMessage("🤖 FoodTender", 
            "Selamat datang di Food Tender! 👋\n\n" +
            "Saya akan membantu Anda mendapatkan makanan dengan harga TERBAIK!\n\n" +
            "Cukup ketik apa yang Anda inginkan, contoh:\n" +
            "• \"nasi padang\"\n" +
            "• \"ayam geprek\"\n" +
            "• \"bakso\"\n" +
            "• \"nasi goreng\"\n\n" +
            "Seller akan bersaing memberikan penawaran terbaik untuk Anda! 🎯"
        );
    }
    
    /**
     * Handles sending a message from the user.
     */
    private void handleSendMessage() {
        String message = inputField.getText().trim();
        if (message.isEmpty()) return;
        
        // Clear input
        inputField.clear();
        
        // Add user message to chat
        addUserMessage(message);
        
        // Process the request
        processUserRequest(message);
    }
    
    /**
     * Processes the user's food request.
     */
    private void processUserRequest(String query) {
        // Show loading message
        addSystemMessage("🔍 Mencari penawaran terbaik untuk \"" + query + "\"...");
        
        // Create tender and get offers
        Platform.runLater(() -> {
            currentTender = tenderService.createTender(query);
            List<Offer> offers = currentTender.getOffersSortedByPrice();
            
            if (offers.isEmpty()) {
                addSystemMessage("😔 Maaf, tidak ada penawaran yang cocok untuk \"" + query + "\".\n\n" +
                    "Coba cari dengan kata kunci lain seperti:\n" +
                    "• nasi padang\n" +
                    "• ayam geprek\n" +
                    "• bakso\n" +
                    "• warteg");
                showEmptyOffersState();
            } else {
                // Update chat
                Offer cheapest = offers.get(0);
                addSystemMessage("🎉 Ditemukan " + offers.size() + " penawaran!\n\n" +
                    "💰 Harga termurah: " + cheapest.getFormattedPrice() + "\n" +
                    "🏪 Dari: " + cheapest.getSeller().getShopName() + "\n\n" +
                    "Pilih penawaran terbaik di panel sebelah kanan! 👉");
                
                // Display offers
                displayOffers(offers);
            }
        });
    }
    
    /**
     * Adds a user message bubble to the chat.
     */
    private void addUserMessage(String message) {
        MessageBubble bubble = MessageBubble.userMessage(message);
        chatContainer.getChildren().add(bubble);
        scrollToBottom();
    }
    
    /**
     * Adds a system message bubble to the chat.
     */
    private void addSystemMessage(String message) {
        MessageBubble bubble = MessageBubble.systemMessage(message);
        chatContainer.getChildren().add(bubble);
        scrollToBottom();
    }
    
    /**
     * Adds a system message with sender to the chat.
     */
    private void addSystemMessage(String sender, String message) {
        MessageBubble bubble = MessageBubble.systemMessage(sender, message);
        chatContainer.getChildren().add(bubble);
        scrollToBottom();
    }
    
    /**
     * Scrolls the chat to the bottom.
     */
    private void scrollToBottom() {
        Platform.runLater(() -> chatScrollPane.setVvalue(1.0));
    }
    
    // =========================================================================
    // OFFERS HANDLING
    // =========================================================================
    
    /**
     * Displays the offers in the offers panel.
     */
    private void displayOffers(List<Offer> offers) {
        offersContainer.getChildren().clear();
        currentOfferCards.clear();
        
        // Update title
        offersTitle.setText("📋 " + offers.size() + " Offers (Cheapest First)");
        
        // Create offer cards
        for (int i = 0; i < offers.size(); i++) {
            Offer offer = offers.get(i);
            
            // Add ranking badge for top 3
            if (i == 0) {
                Label badge = new Label("🥇 BEST PRICE");
                badge.setStyle(
                    "-fx-background-color: #FFD700; " +
                    "-fx-text-fill: #333; " +
                    "-fx-padding: 4 12 4 12; " +
                    "-fx-background-radius: 12; " +
                    "-fx-font-size: 11px; " +
                    "-fx-font-weight: bold;"
                );
                offersContainer.getChildren().add(badge);
            } else if (i == 1) {
                Label badge = new Label("🥈 2nd Best");
                badge.setStyle(
                    "-fx-background-color: #C0C0C0; " +
                    "-fx-text-fill: #333; " +
                    "-fx-padding: 4 12 4 12; " +
                    "-fx-background-radius: 12; " +
                    "-fx-font-size: 11px; " +
                    "-fx-font-weight: bold;"
                );
                offersContainer.getChildren().add(badge);
            } else if (i == 2) {
                Label badge = new Label("🥉 3rd Best");
                badge.setStyle(
                    "-fx-background-color: #CD7F32; " +
                    "-fx-text-fill: white; " +
                    "-fx-padding: 4 12 4 12; " +
                    "-fx-background-radius: 12; " +
                    "-fx-font-size: 11px; " +
                    "-fx-font-weight: bold;"
                );
                offersContainer.getChildren().add(badge);
            }
            
            OfferCard card = new OfferCard(offer, this::handleOfferSelected);
            currentOfferCards.add(card);
            offersContainer.getChildren().add(card);
        }
    }
    
    /**
     * Handles when an offer is selected.
     */
    private void handleOfferSelected(Offer offer) {
        // Select the offer
        tenderService.selectOffer(currentTender, offer);
        
        // Update all cards
        for (OfferCard card : currentOfferCards) {
            if (card.getOffer().equals(offer)) {
                card.markAsSelected();
            }
        }
        
        // Show confirmation message
        addSystemMessage("✅ Pesanan Dikonfirmasi!", 
            "Anda memilih:\n\n" +
            "🍽️ " + offer.getProduct().getName() + "\n" +
            "🏪 " + offer.getSeller().getShopName() + "\n" +
            "💰 " + offer.getFormattedPrice() + "\n" +
            (offer.hasDiscount() ? "🎁 " + offer.getFormattedDiscount() + "\n" : "") +
            "🚚 Estimasi: " + offer.getFormattedDeliveryTime() + "\n\n" +
            "Terima kasih telah menggunakan Food Tender! 🙏\n\n" +
            "Ketik lagi untuk mencari makanan lainnya! 😊"
        );
    }
    
    /**
     * Shows empty state for offers panel.
     */
    private void showEmptyOffersState() {
        offersContainer.getChildren().clear();
        
        VBox emptyState = new VBox(12);
        emptyState.setAlignment(Pos.CENTER);
        emptyState.setPadding(new Insets(40, 20, 40, 20));
        
        Label icon = new Label("🍜");
        icon.setStyle("-fx-font-size: 48px;");
        
        Label message = new Label("No Offers Yet");
        message.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #666;");
        
        Label hint = new Label("Type what you want in the chat\nto see offers from sellers!");
        hint.setStyle("-fx-font-size: 13px; -fx-text-fill: #999; -fx-text-alignment: center;");
        hint.setWrapText(true);
        
        emptyState.getChildren().addAll(icon, message, hint);
        offersContainer.getChildren().add(emptyState);
    }
    
    // =========================================================================
    // PUBLIC ACCESS
    // =========================================================================
    
    /**
     * Gets the main layout pane.
     * @return The BorderPane main layout
     */
    public BorderPane getMainLayout() {
        return mainLayout;
    }
}
