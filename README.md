# MyInventory-G4
Contributors: Jay Daniels, Matthew Iossa, & Erick Semones
C211 Java Project. Inventory Manager designed to handle inventory operations.

## Product.java 
Contributor: Matt Iossa
Class file contains blueprint for single item. 
**Attributes** 
1. String id
2. String name
3. String category
4. double price
5. int quantity

**Methods** 
1. Constructor - initialize all fields. 
2. Getters & Setters
3. toString() - cleanly formatted for console printing 
4. toCSV() -  easily format product as comma-separated string 
```
"101, Laptop, Electronics, 999.99, 5"
```

## InventoryManager.java
Contributor: Jay Daniels

Class file holds ArrayList<Product> & contains all core logic. 

**Attributes** 
1. ArrayList<Product> products 

**Methods**
1. addProduct(Product p)
2. removeProduct(String id)
3. findProductById(String id) (returns the Product object or null)
4. updateStock(String id, int amountAddedOrRemoved)
5. getLowStockItems(int threshold) (returns a filtered ArrayList<Product>) 
6. calculateTotalValue() (loops through and sums price * quantity) 

## FileHandler.java 
Contributor: Erick Semones
Class file dedicated to file i/o operations. 

**Methods**
1. saveToFile(ArrayList<Product> products, String filename): Uses PrintWriter or FileWriter to write each product's toCSV() string to a .txt or .csv file. 
2. loadFromFile(String filename): Uses Scanner or BufferedReader to read the file line-by-line, split by commas (line.split(",")), create Product objects, and return the populated ArrayList<Product>. 

## Main.java 
Contributor: Jay Daniels, Matthew Iossa, & Erick Semones
Class file handles user interface (console menus) and ties the other three classes together.

**Responsibilities**
1. Creates an instance of InventoryManager and FileHandler.
2. Loads existing data on startup.
3. Runs a while loop with a Scanner to display menu options (1. Add Item, 2. View All, 3. Update Stock, 4. Search, 5. Low Stock Alert, 6. Save & Exit).
4. Handles basic input validation