/**
 * =============================================================================
 * DATA PROVIDER - Sample Data for Demonstration
 * =============================================================================
 * 
 * OOP CONCEPTS DEMONSTRATED:
 * 1. SINGLETON PATTERN - Only one instance of DataProvider exists.
 *    Ensures consistent data access throughout the application.
 * 
 * 2. FACTORY PATTERN - Creates and configures complex objects
 *    (Sellers, Products, Offers) for the application.
 * 
 * PURPOSE:
 * - Provides sample data for the Food Tender application
 * - Creates realistic sellers, products, and pre-made offers
 * - Simulates a populated marketplace for demonstration
 * 
 * =============================================================================
 */
package com.foodtender.service;

import com.foodtender.model.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DataProvider class that provides sample data for the application.
 * 
 * Uses the Singleton pattern to ensure only one data source exists.
 */
public class DataProvider {
    
    // =========================================================================
    // SINGLETON IMPLEMENTATION
    // =========================================================================
    
    private static DataProvider instance;
    
    /**
     * Gets the singleton instance of DataProvider.
     * @return The single DataProvider instance
     */
    public static DataProvider getInstance() {
        if (instance == null) {
            instance = new DataProvider();
        }
        return instance;
    }
    
    // =========================================================================
    // DATA STORAGE
    // =========================================================================
    
    private List<Seller> sellers;
    private List<Product> allProducts;
    private Buyer defaultBuyer;
    
    // =========================================================================
    // CONSTRUCTOR (Private for Singleton)
    // =========================================================================
    
    /**
     * Private constructor - initializes all sample data.
     */
    private DataProvider() {
        sellers = new ArrayList<>();
        allProducts = new ArrayList<>();
        initializeData();
    }
    
    // =========================================================================
    // DATA INITIALIZATION
    // =========================================================================
    
    /**
     * Initializes all sample data including sellers, products.
     */
    private void initializeData() {
        // Create the default buyer
        defaultBuyer = new Buyer("Ahmad", "ahmad@email.com", "+62812345678", 
                                  "Jakarta Selatan", 50000);
        
        // Create sellers with their products
        createPadangASeller();
        createPadangXSeller();
        createWartegSeller();
        createAyamGeprekSeller();
        createBaksoMalangSeller();
    }
    
    /**
     * Creates Padang A seller with Rendang specialty.
     */
    private void createPadangASeller() {
        Seller seller = new Seller(
            "Pak Haji", "padanga@email.com", "+62811111111",
            "RM Padang Sederhana A", 
            "Jl. Sudirman No. 10", 
            "Masakan Padang asli Bukittinggi sejak 1985"
        );
        seller.setRating(4.8);
        
        // Add products
        Product nasiRendang = new Product(
            "Nasi Rendang", 
            "Nasi putih dengan rendang daging sapi empuk dan bumbu rempah khas",
            Category.NASI_PADANG, 25000, null,
            "rendang", "padang", "daging", "sapi"
        );
        
        Product nasiAyamPop = new Product(
            "Nasi Ayam Pop",
            "Ayam pop lembut dengan sambal hijau dan nasi",
            Category.NASI_PADANG, 22000, null,
            "ayam", "pop", "padang"
        );
        
        Product nasiGulaiKepala = new Product(
            "Nasi Gulai Kepala Ikan",
            "Kepala ikan kakap dengan gulai kuning khas Padang",
            Category.NASI_PADANG, 28000, null,
            "gulai", "ikan", "kepala"
        );
        
        seller.addProduct(nasiRendang);
        seller.addProduct(nasiAyamPop);
        seller.addProduct(nasiGulaiKepala);
        
        sellers.add(seller);
        allProducts.addAll(seller.getProducts());
    }
    
    /**
     * Creates Padang X seller - more affordable option.
     */
    private void createPadangXSeller() {
        Seller seller = new Seller(
            "Bu Minang", "padangx@email.com", "+62822222222",
            "Warung Padang X",
            "Jl. Thamrin No. 25",
            "Masakan Padang murah meriah, porsi puas!"
        );
        seller.setRating(4.5);
        
        Product nasiRendang = new Product(
            "Nasi Rendang Spesial",
            "Rendang daging sapi dengan sambal ijo dan daun singkong",
            Category.NASI_PADANG, 20000, null,
            "rendang", "padang", "murah"
        );
        
        Product nasiAyamBalado = new Product(
            "Nasi Ayam Balado",
            "Ayam goreng dengan sambal balado pedas",
            Category.NASI_PADANG, 18000, null,
            "ayam", "balado", "pedas"
        );
        
        Product nasiTelurBalado = new Product(
            "Nasi Telur Balado",
            "Telur dadar dengan sambal balado",
            Category.NASI_PADANG, 15000, null,
            "telur", "balado", "murah"
        );
        
        seller.addProduct(nasiRendang);
        seller.addProduct(nasiAyamBalado);
        seller.addProduct(nasiTelurBalado);
        
        sellers.add(seller);
        allProducts.addAll(seller.getProducts());
    }
    
    /**
     * Creates Warteg seller - most economical option.
     */
    private void createWartegSeller() {
        Seller seller = new Seller(
            "Mang Udin", "warteg@email.com", "+62833333333",
            "Warteg Bahari",
            "Jl. Gatot Subroto No. 5",
            "Warteg legendaris sejak 1990, nasi kenyang harga merakyat"
        );
        seller.setRating(4.3);
        
        Product nasiAyamGoreng = new Product(
            "Nasi Ayam Goreng",
            "Ayam goreng crispy dengan nasi hangat dan sambal",
            Category.WARTEG, 15000, null,
            "ayam", "goreng", "warteg", "murah"
        );
        
        Product nasiTelur = new Product(
            "Nasi Telur Dadar",
            "Telur dadar tebal dengan nasi dan sayur",
            Category.WARTEG, 12000, null,
            "telur", "murah", "hemat"
        );
        
        Product nasiTempe = new Product(
            "Nasi Tempe Orek",
            "Tempe orek manis dengan nasi dan sayur",
            Category.WARTEG, 10000, null,
            "tempe", "vegetarian", "murah"
        );
        
        Product nasiIkanAsin = new Product(
            "Nasi Ikan Asin",
            "Ikan asin goreng dengan sambal dan lalapan",
            Category.WARTEG, 13000, null,
            "ikan", "asin", "murah"
        );
        
        seller.addProduct(nasiAyamGoreng);
        seller.addProduct(nasiTelur);
        seller.addProduct(nasiTempe);
        seller.addProduct(nasiIkanAsin);
        
        sellers.add(seller);
        allProducts.addAll(seller.getProducts());
    }
    
    /**
     * Creates Ayam Geprek seller.
     */
    private void createAyamGeprekSeller() {
        Seller seller = new Seller(
            "Kang Geprek", "geprek@email.com", "+62844444444",
            "Ayam Geprek Bensu",
            "Jl. Senayan No. 15",
            "Ayam geprek paling pedas se-Jakarta!"
        );
        seller.setRating(4.6);
        
        Product geprekOriginal = new Product(
            "Ayam Geprek Original",
            "Ayam geprek level 1-5 dengan nasi",
            Category.AYAM, 18000, null,
            "ayam", "geprek", "pedas"
        );
        
        Product geprekMozza = new Product(
            "Ayam Geprek Mozzarella",
            "Ayam geprek dengan lelehan keju mozzarella",
            Category.AYAM, 25000, null,
            "ayam", "geprek", "keju", "mozzarella"
        );
        
        Product geprekSambalMatah = new Product(
            "Ayam Geprek Sambal Matah",
            "Ayam geprek dengan sambal matah Bali",
            Category.AYAM, 20000, null,
            "ayam", "geprek", "sambal", "matah", "bali"
        );
        
        seller.addProduct(geprekOriginal);
        seller.addProduct(geprekMozza);
        seller.addProduct(geprekSambalMatah);
        
        sellers.add(seller);
        allProducts.addAll(seller.getProducts());
    }
    
    /**
     * Creates Bakso seller.
     */
    private void createBaksoMalangSeller() {
        Seller seller = new Seller(
            "Pak Malang", "bakso@email.com", "+62855555555",
            "Bakso Malang Cak To",
            "Jl. Kemang No. 8",
            "Bakso Malang asli, pentol besar isi daging!"
        );
        seller.setRating(4.7);
        
        Product baksoKomplit = new Product(
            "Bakso Komplit",
            "Bakso urat, bakso halus, tahu, siomay, mie, bihun",
            Category.BAKSO, 20000, null,
            "bakso", "komplit", "malang"
        );
        
        Product baksoUrat = new Product(
            "Bakso Urat Jumbo",
            "Bakso urat besar dengan kuah kaldu sapi",
            Category.BAKSO, 18000, null,
            "bakso", "urat", "jumbo"
        );
        
        Product mieAyamBakso = new Product(
            "Mie Ayam Bakso",
            "Mie ayam dengan bakso halus",
            Category.BAKSO, 16000, null,
            "mie", "ayam", "bakso"
        );
        
        seller.addProduct(baksoKomplit);
        seller.addProduct(baksoUrat);
        seller.addProduct(mieAyamBakso);
        
        sellers.add(seller);
        allProducts.addAll(seller.getProducts());
    }
    
    // =========================================================================
    // PUBLIC ACCESS METHODS
    // =========================================================================
    
    /**
     * Gets all registered sellers.
     * @return List of all sellers
     */
    public List<Seller> getAllSellers() {
        return sellers;
    }
    
    /**
     * Gets all available products across all sellers.
     * @return List of all products
     */
    public List<Product> getAllProducts() {
        return allProducts;
    }
    
    /**
     * Gets the default buyer for the application.
     * @return Default Buyer object
     */
    public Buyer getDefaultBuyer() {
        return defaultBuyer;
    }
    
    /**
     * Finds products that match a query.
     * 
     * @param query Search query
     * @return List of matching products
     */
    public List<Product> findProducts(String query) {
        List<Product> matches = new ArrayList<>();
        for (Product product : allProducts) {
            if (product.matchesQuery(query)) {
                matches.add(product);
            }
        }
        return matches;
    }
    
    /**
     * Generates offers from all sellers for a tender request.
     * Simulates sellers competing for the buyer's business!
     * 
     * @param tender The tender request
     * @return List of generated offers
     */
    public List<Offer> generateOffersForTender(TenderRequest tender) {
        List<Offer> offers = new ArrayList<>();
        String query = tender.getQuery().toLowerCase();
        
        for (Seller seller : sellers) {
            if (!seller.isActive()) continue;
            
            // Find matching products from this seller
            List<Product> matchingProducts = seller.findMatchingProducts(query);
            
            for (Product product : matchingProducts) {
                // Calculate a competitive price (5-15% discount from base)
                double discountPercent = 5 + Math.random() * 10;
                double offeredPrice = product.getBasePrice() * (1 - discountPercent / 100);
                offeredPrice = Math.round(offeredPrice / 1000) * 1000; // Round to nearest 1000
                
                // Ensure minimum price
                if (offeredPrice < 5000) offeredPrice = 5000;
                
                // Random delivery time 10-30 minutes
                int deliveryTime = 10 + (int)(Math.random() * 20);
                
                String description = String.format("Promo spesial dari %s! %s", 
                        seller.getShopName(), product.getDescription());
                
                Offer offer = seller.createOffer(tender, product, offeredPrice, 
                                                  description, deliveryTime);
                offers.add(offer);
            }
        }
        
        return offers;
    }
}
