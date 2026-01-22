/**
 * Module descriptor for the Food Tender application.
 * 
 * This file defines the module dependencies and exports for JavaFX.
 */
module com.foodtender {
    // JavaFX dependencies
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    
    // Export packages for JavaFX access
    exports com.foodtender;
    exports com.foodtender.model;
    exports com.foodtender.service;
    exports com.foodtender.controller;
    exports com.foodtender.view.components;
    
    // Open packages to JavaFX for reflection
    opens com.foodtender to javafx.fxml;
    opens com.foodtender.controller to javafx.fxml;
}
