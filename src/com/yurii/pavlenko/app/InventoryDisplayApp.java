package com.yurii.pavlenko.app;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Application for modifying a product list in-place using List.replaceAll and lambda expressions.
 */
public class InventoryDisplayApp {

    public static void main(String[] args) {
        List<String> products = new ArrayList<>(Arrays.asList(
                "milk", "cheese", "bread", "yogurt", "apple"
        ));

        System.out.println("=== Supermarket Digital Display Board ===");
        System.out.println("Original Inventory Logs (Pre-process): " + products);

        // Modifying the elements directly inside the existing array list using a method reference lambda
        products.replaceAll(String::toUpperCase);

        System.out.println("Active Loud Display (Post-process): " + products);
    }
}