/*
MyInventory-G4
Author: Jay Daniels, Matt Iossa, Erick Semones
Date: 12/01/2026
Desc: Class file handles user interface (console menus) 
and ties the other three classes together.
*/

import java.util.ArrayList;
import java.util.Scanner; 

public class Main {

    // Attributes
    private static InventoryManager invnetory = new InventoryManager();
    private static FileHandler filehandler = new FileHandler();
    private static Scanner scan = new Scanner(System.in);

    public static void main(String[] args) {
        
        // load existing invnetory data

        // run main menu

        // close Scanner when program exits
    }

    // Menu Methods

    // display menu method
    public static void displayMenu() {

        //asdf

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