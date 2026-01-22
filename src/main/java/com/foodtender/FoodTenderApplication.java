/**
 * =============================================================================
 * FOOD TENDER APPLICATION - Main Entry Point
 * =============================================================================
 * 
 * OOP CONCEPTS DEMONSTRATED:
 * 1. INHERITANCE - Extends JavaFX Application class.
 * 
 * 2. ENCAPSULATION - Application setup is contained within this class.
 * 
 * 3. MVC ARCHITECTURE - Uses MainController to separate concerns.
 * 
 * PURPOSE:
 * - Main entry point for the Food Tender application
 * - Sets up the JavaFX stage and scene
 * - Initializes the controller and displays the UI
 * 
 * ABOUT THE APPLICATION:
 * Food Tender is a buyer-focused food ordering platform where:
 * - Buyers are KINGS - they get the best deals
 * - Sellers COMPETE (tender/reverse auction) to offer lowest prices
 * - Chat-based interface for intuitive food requests
 * 
 * =============================================================================
 */
package com.foodtender;

import com.foodtender.controller.MainController;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

/**
 * Main application class for Food Tender.
 * 
 * This is the entry point that starts the JavaFX application.
 */
public class FoodTenderApplication extends Application {
    
    // =========================================================================
    // CONSTANTS
    // =========================================================================
    
    private static final String APP_TITLE = "Food Tender - Buyers are KINGS!";
    private static final int WINDOW_WIDTH = 1100;
    private static final int WINDOW_HEIGHT = 700;
    private static final int MIN_WIDTH = 900;
    private static final int MIN_HEIGHT = 600;
    
    // =========================================================================
    // APPLICATION LIFECYCLE
    // =========================================================================
    
    /**
     * Starts the JavaFX application.
     * 
     * This method is called by the JavaFX runtime when the application
     * is launched. It sets up the main window (Stage) and displays it.
     * 
     * @param primaryStage The primary stage provided by JavaFX
     */
    @Override
    public void start(Stage primaryStage) {
        try {
            // Create the main controller (initializes all UI)
            MainController controller = new MainController();
            
            // Create the scene
            Scene scene = new Scene(controller.getMainLayout(), WINDOW_WIDTH, WINDOW_HEIGHT);
            
            // Apply global CSS styling
            applyGlobalStyles(scene);
            
            // Configure the stage (window)
            configureStage(primaryStage, scene);
            
            // Show the window
            primaryStage.show();
            
            System.out.println("===========================================");
            System.out.println("   FOOD TENDER APPLICATION STARTED");
            System.out.println("   Buyers are KINGS - Get the Best Deals!");
            System.out.println("===========================================");
            
        } catch (Exception e) {
            System.err.println("Error starting application: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Configures the main stage (window) properties.
     * 
     * @param stage The stage to configure
     * @param scene The scene to display
     */
    private void configureStage(Stage stage, Scene scene) {
        // Set the scene
        stage.setScene(scene);
        
        // Set window title
        stage.setTitle(APP_TITLE);
        
        // Set minimum size
        stage.setMinWidth(MIN_WIDTH);
        stage.setMinHeight(MIN_HEIGHT);
        
        // Center on screen
        stage.centerOnScreen();
    }
    
    /**
     * Applies global CSS styles to the scene.
     * 
     * @param scene The scene to style
     */
    private void applyGlobalStyles(Scene scene) {
        // Add inline global styles
        String globalCss = """
            .root {
                -fx-font-family: 'Segoe UI', 'SF Pro Display', 'Helvetica Neue', sans-serif;
                -fx-background-color: #F5F7FA;
            }
            
            .scroll-pane {
                -fx-background-color: transparent;
            }
            
            .scroll-pane > .viewport {
                -fx-background-color: transparent;
            }
            
            .scroll-bar {
                -fx-background-color: transparent;
            }
            
            .scroll-bar .thumb {
                -fx-background-color: #CCCCCC;
                -fx-background-radius: 4;
            }
            
            .scroll-bar .thumb:hover {
                -fx-background-color: #AAAAAA;
            }
            
            .scroll-bar .increment-button,
            .scroll-bar .decrement-button {
                -fx-background-color: transparent;
                -fx-padding: 0;
            }
            
            .scroll-bar .increment-arrow,
            .scroll-bar .decrement-arrow {
                -fx-shape: "";
                -fx-padding: 0;
            }
            
            .text-field:focused {
                -fx-background-color: #E8ECF0;
            }
            
            .button:hover {
                -fx-opacity: 0.9;
            }
            
            .button:pressed {
                -fx-opacity: 0.8;
            }
            """;
        
        // Note: In a production app, you'd load this from an external CSS file
        // For simplicity, we're using inline styles in the components
    }
    
    /**
     * Called when the application should stop.
     * Clean up resources here if needed.
     */
    @Override
    public void stop() {
        System.out.println("Food Tender Application closed. Thank you!");
    }
    
    // =========================================================================
    // MAIN METHOD
    // =========================================================================
    
    /**
     * Main entry point for the application.
     * 
     * This method launches the JavaFX application by calling
     * the Application.launch() method which eventually calls start().
     * 
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        // Launch the JavaFX application
        launch(args);
    }
}
