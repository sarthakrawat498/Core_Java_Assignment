package services;

import enums.Brand;
import product.Product;
import store.InMemoryStore;

import java.util.List;
import java.util.stream.Collectors;

public class FilterService {
    private final InMemoryStore store;

    public FilterService() {
        this.store = InMemoryStore.getInstance();
    }
    public List<Product> filterByColor(String color){
        return store.getAllProducts().stream()
                .filter(product -> product.getColor().equalsIgnoreCase(color))
                .collect(Collectors.toList());
    }
    public List<Product> filterBySize(int size){
        return store.getAllProducts().stream().
                filter(product -> product.getSize()==size)
                .collect(Collectors.toList());
    }
    public List<Product> filterByColorAndSize(String color, int size){
        return store.getAllProducts().stream()
                .filter(product -> product.getColor().equalsIgnoreCase(color) && product.getSize() == size)
                .collect(Collectors.toList());
    }
    public List<Product> filterByBrandAndColor(Brand brand, String color){
        return store.getAllProducts().stream()
                .filter(product -> product.getBrand() == brand && product.getColor().equalsIgnoreCase(color))
                .collect(Collectors.toList());
    }
    public List<Product> filterByBrandAndSize(Brand brand, int size){
        return store.getAllProducts().stream()
                .filter(product -> product.getBrand() == brand && product.getSize() == size)
                .collect(Collectors.toList());
    }
    public List<Product> getAllProducts(){
        return store.getAllProducts();
    }
}
