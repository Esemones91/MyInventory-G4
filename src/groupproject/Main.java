
/*
Main.java
Author: Jay Daniels, Matt Iossa, Erick Semones
Date: 12/18/2026
Desc: Class file handles user interface (console menus)
and ties the other three classes together.
*/


package groupproject;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    // Attributes
    private InventoryManager inventory;
    private FileHandler fileHandler;
    private Scanner scan;
    private String filename;

    // Main constructor
    public Main() {

        fileHandler = new FileHandler();
        scan = new Scanner(System.in);
        filename = "inventory.csv";

        // Load existing inventory data
        ArrayList<Product> products =
                fileHandler.loadFromFile(filename);

        if (products == null) {
            products = new ArrayList<>();
        }

        inventory = new InventoryManager(products);
    }

    // Main method
    public static void main(String[] args) {
        Main program = new Main();
        program.run();
    }

    // Main program loop
    public void run() {

        boolean running = true;

        while (running) {

            displayMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    addProduct();
                    break;

                case 2:
                    viewAllProducts();
                    break;

                case 3:
                    updateStock();
                    break;

                case 4:
                    searchProduct();
                    break;

                case 5:
                    displayLowStock();
                    break;

                case 6:
                    saveAndExit();
                    running = false;
                    break;

                default:
                    System.out.println(
                        "Invalid selection. Please try again.");
            }
        }

        scan.close();

        System.out.println(
            "Thank you for using Inventory Manager.");
    }

    // Display menu
    private void displayMenu() {

        System.out.println("\n====== INVENTORY MANAGER ======");
        System.out.println("1. Add Item");
        System.out.println("2. View All Items");
        System.out.println("3. Update Stock");
        System.out.println("4. Search for Item");
        System.out.println("5. Low Stock Alert");
        System.out.println("6. Save & Exit");
    }

    // Add new product
    private void addProduct() {

        System.out.println("\n--- Add New Item ---");

        System.out.print("Enter product ID: ");
        String id = scan.nextLine().trim();

        if (id.isEmpty()) {
            System.out.println("Error: Product ID cannot be empty.");
            return;
        }

        if (inventory.findProductById(id) != null) {
            System.out.println(
                "Error: A product with this ID already exists.");
            return;
        }

        System.out.print("Enter product name: ");
        String name = scan.nextLine().trim();

        System.out.print("Enter product category: ");
        String category = scan.nextLine().trim();

        double price = readDouble("Enter product price: ");

        int quantity = readInt("Enter product quantity: ");

        if (name.isEmpty() || category.isEmpty()
                || price < 0 || quantity < 0) {

            System.out.println(
                "Error: Invalid product information.");
            return;
        }

        Product product =
                new Product(id, name, category, price, quantity);

        inventory.addProduct(product);

        System.out.println("Success: Product Added.");
    }

    // Display all products
    private void viewAllProducts() {

        System.out.println("\n--- Current Inventory ---");

        ArrayList<Product> products = inventory.getProducts();

        System.out.println("Products found: " + products.size());

        if (products.isEmpty()) {
            System.out.println("Inventory is currently empty.");
            return;
        }

        // Display each product
        for (int i = 0; i < products.size(); i++) {

            Product product = products.get(i);

            System.out.println("Product ID: " + product.getId());
            System.out.println("Name: " + product.getName());
            System.out.println("Category: " + product.getCategory());
            System.out.println("Price: " + product.getPrice());
            System.out.println("Quantity: " + product.getQuantity());

            System.out.println("----------------------");
        }

        // Display total inventory value
        System.out.printf(
            "Total Inventory Value: $%.2f%n",
            inventory.calculateTotalValue());
    }

    // Update product stock
    private void updateStock() {

        System.out.println("\n--- Update Stock ---");

        System.out.print("Enter product ID: ");
        String id = scan.nextLine().trim();

        Product product = inventory.findProductById(id);

        if (product == null) {
            System.out.println("Product not found.");
            return;
        }

        System.out.println(
            "Current quantity: " + product.getQuantity());

        int amount = readInt(
            "Enter quantity to add (positive) or remove (negative): ");

        if (product.getQuantity() + amount < 0) {
            System.out.println("Error: Insufficient stock.");
            return;
        }

        inventory.updateStock(id, amount);

        System.out.println("Stock successfully updated.");
        System.out.println(
            "New quantity: " + product.getQuantity());
    }

    // Search for product by ID
    private void searchProduct() {

        System.out.println("\n--- Search Inventory ---");

        System.out.print("Enter product ID: ");
        String id = scan.nextLine().trim();

        Product product = inventory.findProductById(id);

        if (product != null) {
            System.out.println("Product found:");
            System.out.println(product);
        } else {
            System.out.println("Product not found.");
        }
    }

    // Display low stock products
    private void displayLowStock() {

        System.out.println("\n--- Low Stock Alert ---");

        int threshold =
                readInt("Enter low stock threshold: ");

        if (threshold < 0) {
            System.out.println(
                "Error: Threshold cannot be negative.");
            return;
        }

        ArrayList<Product> lowStock =
                inventory.getLowStockItems(threshold);

        if (lowStock.isEmpty()) {
            System.out.println(
                "No products below specified threshold.");
            return;
        }

        System.out.println("Products with low stock:");

        for (Product product : lowStock) {
            System.out.println(product);
        }
    }

    // Save inventory and exit
    private void saveAndExit() {

        System.out.println("\nSaving Inventory...");

        fileHandler.saveToFile(
            inventory.getProducts(), filename);

        System.out.println("Inventory saved.");
    }

    // Read integer input
    private int readInt(String prompt) {

        while (true) {

            System.out.print(prompt);
            String input = scan.nextLine();

            try {
                return Integer.parseInt(input.trim());

            } catch (NumberFormatException e) {

                System.out.println(
                    "Please enter a valid whole number.");
            }
        }
    }

    // Read decimal input
    private double readDouble(String prompt) {

        while (true) {

            System.out.print(prompt);
            String input = scan.nextLine();

            try {

                double value =
                        Double.parseDouble(input.trim());

                if (Double.isFinite(value) && value >= 0) {
                    return value;
                }

                System.out.println(
                    "Please enter a valid nonnegative number.");

            } catch (NumberFormatException e) {

                System.out.println(
                    "Please enter a valid number.");
            }
        }
    }
}

