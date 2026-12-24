// 2.An e-commerce application stores customer orders. The orders must be displayed in the same order in which customers placed them. Duplicate order IDs should not be allowed.

//Questions:
//      1.Which Map implementation will you use?
//     2.Does it maintain insertion order?
//     3.What happens if a duplicate key is inserted?

package com.java.Assignment28_Map;

import java.util.LinkedHashMap;
import java.util.Map;

public class ECommerce {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedHashMap<Integer, String> orders = new LinkedHashMap<>();

        // Adding 5 orders
        orders.put(501, "Laptop");
        orders.put(502, "Mobile");
        orders.put(503, "Headphones");
        orders.put(504, "Keyboard");
        orders.put(505, "Mouse");

        System.out.println("Customer Orders:");

        for (Map.Entry<Integer, String> entry : orders.entrySet()) {

            System.out.println(
                entry.getKey() + " : " + entry.getValue()
            );
        }

        // Adding duplicate order ID
        orders.put(503, "Smart Watch");

        System.out.println("\nAfter Updating Order 503:");

        for (Map.Entry<Integer, String> entry : orders.entrySet()) {

            System.out.println(
                entry.getKey() + " : " + entry.getValue()
            );
        }
	}

}
