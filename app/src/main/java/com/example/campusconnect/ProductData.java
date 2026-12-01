
package com.example.campusconnect;

import java.util.ArrayList;

public class ProductData {

    public static ArrayList<Product> getProducts() {

        ArrayList<Product> products = new ArrayList<>();

        products.add(new Product(
                "Laptop",
                "Electronics",
                "Rs. 45,000"
        ));

        products.add(new Product(
                "Calculator",
                "Accessories",
                "Rs. 1,500"
        ));

        products.add(new Product(
                "Programming Book",
                "Books",
                "Rs. 800"
        ));

        products.add(new Product(
                "Headphones",
                "Electronics",
                "Rs. 2,500"
        ));

        products.add(new Product(
                "Backpack",
                "Accessories",
                "Rs. 2,000"
        ));

        products.add(new Product(
                "Wrist Watch",
                "Accessories",
                "Rs. 3,500"
        ));

        return products;
    }
}
