package com.inventory;

public class Main {

    public static void main(String[] args) {

        InventoryManager manager = new InventoryManager();

      
        Product p1 = new Product(101, "Laptop", 10, 55000);
        Product p2 = new Product(102, "Mouse", 50, 500);

       
        manager.addProduct(p1);
        manager.addProduct(p2);

        System.out.println("\nInventory List:");
        manager.displayInventory();

       
        manager.updateProduct(101, 8, 54000);

        
        manager.deleteProduct(102);

        System.out.println("\nUpdated Inventory:");
        manager.displayInventory();
    }
}
