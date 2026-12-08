/* 
MyInventory-G4
Author: Matthew Iossa
Date: 12/01/2026
Description: Blueprint for a single product/item
*/

public class Product {
    
    private String id;
    private String name;
    private String category;
    private double price;
    private int quantity;

    // empty product constructor
    public Product() {
        this.id = " ";
        this.name = " ";
        this.category = " ";
        this.price = 0;
        this.quantity = 0;
    }

    // product constructor. Creates a product
    
    public Product(String id, String name, String category, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }

    // Getter for ID
    public String getId() {
        return id;
    }
    
    // Setter for ID
    public void setId(String id) {
        this.id = id;
    }

    // Getter for name 
    public String getName() {
        return name;
    }
    
    // Setter for name
    public void setName(String name) {
        this.name = name;
    }

    // getter for category
    public String getCategory() {
        return category;
    }
    
    // Setter for category
    public void setCategory(String category) {
        this.category = category;
    }

    // Getter for price
    public double getPrice() {
        return price;
    }
    
    // Setter for price
    public void setPrice(double price) {
        this.price = price;
    }

    // Getter for quanitity 
    public int getQuantity() {
        return quantity;
    }

    // Setter for quantity
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // To string. Will need to be formatted 
    @Override
    public String toString() {
         return String.format("ID: %-6s | Name: %-15s | Category: %-12s | Price: $%.2f | Qty: %d",
                id, name, category, price, quantity);
    }

    // Returns the product as CSV
    public String toCSV() {
        return id + "," + name + "," + category + "," + price + "," + quantity;
    }
}
