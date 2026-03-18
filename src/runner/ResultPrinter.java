package runner;

import product.NikeProduct;
import product.Product;

import java.util.List;

public class ResultPrinter {
    public static void print(List<Product> products){
        System.out.println("\n--- Search Results ---");

        if (products.isEmpty()) {
            System.out.println("No items found matching your criteria.");
        } else {
            System.out.println("Found " + products.size() + " item(s):\n");
            int count = 1;
            for (Product product : products) {
                System.out.print("item" + count + " -> ");
                System.out.print("id = " + product.getId());
                System.out.print(", brand = " + product.getBrand());
                System.out.print(", color = " + product.getColor());
                System.out.print(", size = " + product.getSize());
                System.out.print(", type = " + product.getType());

                // If it's a Nike item, display price
                if (product instanceof NikeProduct) {
                    NikeProduct nikeItem = (NikeProduct) product;
                    System.out.print(", price = " + nikeItem.getPrice());
                }

                System.out.println();
                count++;
            }
        }
    }
}
