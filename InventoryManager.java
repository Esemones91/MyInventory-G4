/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package groupproject;

/*
 * Project: Group Project - Inventory Management System
 * Author: Jay Daniels
 * Date: December 3, 2026
 * Description: Manages products and inventory operations.
 */

import java.util.ArrayList;

public class InventoryManager {
    
    private ArrayList<Product> products;
    
    // Creates an empty inventory
    public InventoryManager(ArrayList<Product> products) {
        this.products = new ArrayList<Product>(products);
    }
    
    // Creates inventory with an existing list of products
    public InventoryManager(ArrayList<Product> products) {
        this.products = products;
    }
    
    // Adds product to inventory
    public void addProduct(Product p) {
        products.add(p);
    }
    
    // Removes a product from the inventory using its ID
    public void removeProduct(String id) {
        Product product = findProductById(id);
        
        if (product != null) {
            products.remove(product);
        }
    }
    
    // Finds and returns a product using its ID
    public Product findProductById(String id) {
        for (Product p : products) {
            if (p.getId().equals(id)) {
                return p;
            }
        }

        return null;
    }
    
    // Updates the quantity of a product
    public void updateStock(String id, int amountAddedOrRemoved) {
        Product product = findProductById(id);

        if (product != null) {
            product.setQuantity(product.getQuantity() + amountAddedOrRemoved);
        }
    }
        
    // Returns products with quantities below the threshold
    public ArrayList<Product> getLowStockItems(int threshold) {
        ArrayList<Product> lowStockItems = new ArrayList<Product>();

        for (Product p : products) {
            if (p.getQuantity() < threshold) {
                lowStockItems.add(p);
            }
        }

        return lowStockItems;
    }
    
        // Calculates the total value of all products in the inventory
    public double calculateTotalValue() {
        double total = 0.0;

        for (Product p : products) {
            total += p.getPrice() * p.getQuantity();
        }

        return total;
    }
    
}
