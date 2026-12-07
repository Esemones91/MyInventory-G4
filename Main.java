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
    private static InventoryManager invnetory = new InventoryManager();
    private static FileHandler filehandler = new FileHandler();
    private static Scanner scan = new Scanner(System.in);

    // main constructor
    public Main() {
        
        // Initialize objects
        filehandler = new FileHandler();
        scan = new Scanner(System.in);
        filename = "inventory.csv";

        // load existing inventory data
        ArrayList<Product> products = fileHandler.loadFromFile(filename);
        
        // initialize inventory with loaded products
        inventory = new InventoryManager(products);
    }

    // Main method - program entry point
    public static void main(String[] args) {
        Main program = new Main();
        program.run();
    }

    // main program loop
    public void run() {
        boolean running = true;

        while (running) {

            displayMenu();
            Int choice = readInt("Enter your choice: ");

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
                    searchProducts();
                    break;
                case 5:
                    displayLowStock();
                    break;
                case 6:
                    saveAndExit();
                    running = false;
                    break;
                default:
                    System.out.println("Invalid selection. Please try again.");
            }
        }

        scan.close();
        System.out.println("Thank you for using Inventory Manager.");
    }

    // display menu method
    private void displayMenu() {

        System.out.println("\n======INVENTORY MANAGER===========");
        System.out.println("1. Add Item");
        System.out.println("2. View All Items");
        System.out.println("3. Update Stock");
        System.out.println("4. Search for Item");
        System.out.println("5. Low Stock Alert");
        System.out.println("6. Save & Exit");
    }

    // add new product to inventory
    private void addProduct() {
        System.out.println("\n--- Add New Item ---");

        System.out.print("Enter product ID: ");
        String id = scan.nextLine().trim();

        // check for duplicate IDs
        if (inventory.findProductByID(id) != null) {
            System.out.println("Error: A product with this ID already exists.");
            return;
        }

        System.out.print("Enter product name: ");
        String name = scan.nextLine().trim();

        System.out.print("Enter product category: ");
        String category = scan.nextLine().trim();

        double price = scan.readDouble("Enter product price: ");

        int quantity = scan.readInt("Enter product quantity: ");

        // validate product info
        if (id.isEmpty() || name.isEmpty() || category.isEmpty() || price < 0 || quantity < 0) {
            System.out.println("Error: Invalid product information");
            return;
        }
    }

    // create and add new product
    Product product = new Product(id, name, category, price, quantity);
    inventory.addProduct(product);
    System.out.println("Success: Product Added");

    // display all products
    private void viewAllProducts() {
        System.out.println("\n--- Current Inventory ---");

        ArrayList<Product> products = inventory.getProducts();

        
    }

    // method to process user's menu selection
    public static void handleMenuSelection(int choice) {

        // asdf

    }

    // Inventory Operations

    // add new product to inventory
    public static void addProduct() {
        // asdf
    }

    // display all products in inventory
    public static void viewInventory() {
        // asdf
    }
    
    // update stock quantity
    public static void updateStock() {
        // asdf
    }

    // search for a product using its ID
    public static void searchProduct() {
        // asdf
    }

    // display products with low stock
    public static void displayLowStock() {
        // asdf
    }

    // input validation

    // get valid number from user input
    public static int getIntInput(String prompt) {
        return 0;
    }

    // get valid double from user input
    public static double getDoubleInput(String prompt) {
        return 0.0;
    }




}