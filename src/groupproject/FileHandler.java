
/*
FileHandler.java
Author: Erick Semones
Date: 12/18/2026
Desc: This class handles file input and output operations
for inventory manager system.

Responsibilities:
- Save data to CSV file.
- Load data from CSV file.
*/

package groupproject;

import java.util.ArrayList;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileHandler {

    // default inventory file
    private static final String DEFAULT_FILENAME = "inventory.csv";

    // create FileHandler object
    public FileHandler() {
        // No initialization required
    }

    /*
    Saves current inventory as CSV file

    @param products ArrayList of Product objects to save
    @param filename Name of file to write to
    */
    public void saveToFile(ArrayList<Product> products, String filename) {

        // is product list empty?
        if (products == null) {
            System.out.println("Error: No inventory data to save.");
            return;
        }

        // open file and write inventory
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {

            // write each product to file
            for (Product product : products) {

                // is product empty?
                if (product != null) {
                    writer.println(product.toCSV());
                }
            }

            // are there writing errors?
            if (writer.checkError()) {
                System.out.println("Error: Could not write inventory to file.");
            } else {
                System.out.println("Success: Inventory saved to " + filename);
            }

        } catch (java.io.IOException e) {
            System.out.println("Error saving inventory: " + e.getMessage());
        }
    }

    /*
    Loads inventory from CSV file

    @param filename Name of file to read from
    @return ArrayList containing loaded product objects
    */
    public ArrayList<Product> loadFromFile(String filename) {

        // Create empty list to hold products
        ArrayList<Product> products = new ArrayList<>();

        // open file and read its contents
        try (Scanner scan = new Scanner(new File(filename))) {

            // read file one line at a time
            while (scan.hasNextLine()) {

                String line = scan.nextLine();

                // separate five product attributes
                String[] data = line.split(",", -1);

                // does line have all five attributes?
                if (data.length != 5) {
                    System.out.println("Skipping invalid inventory record: " + line);
                    continue;
                }

                try {
                    // extract & convert product info
                    String id = data[0].trim();
                    String name = data[1].trim();
                    String category = data[2].trim();
                    double price = Double.parseDouble(data[3].trim());
                    int quantity = Integer.parseInt(data[4].trim());

                    // create Product object & add to list
                    Product product = new Product(id, name, category, price, quantity);

                    products.add(product);

                } catch (NumberFormatException e) {
                    // skip records with invalid numerical values
                    System.out.println("Skipping invalid product data: " + line);
                }
            }

            System.out.println("Success: Inventory loaded from " + filename);

        } catch (FileNotFoundException e) {
            System.out.println("Inventory file not found. Starting with an empty inventory.");

        }

        // return populated product list
        return products;
    }
}
