package com.deepskilling.inventory;

public class InventoryDemo {
    public static void main(String[] args) {
        Inventory inv = new Inventory();
        inv.add(new Product("P1", "Laptop", 10, 55000));
        inv.add(new Product("P2", "Mouse", 100, 450));
        inv.add(new Product("P3", "Keyboard", 50, 1200));

        System.out.println("All: " + inv.all());
        inv.update("P2", 90, 499);
        System.out.println("After update P2: " + inv.get("P2"));

        inv.delete("P3");
        System.out.println("After delete P3, size = " + inv.size());
    }
}
