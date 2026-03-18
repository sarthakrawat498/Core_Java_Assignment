package Storage;

import enums.Brand;
import product.Product;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryStorage {
    private static volatile InMemoryStorage instance = null ;
    private final ConcurrentHashMap<ProductKey, Product> productMap ;
    private  InMemoryStorage(){
       productMap = new ConcurrentHashMap<>();
    }
    public static InMemoryStorage getInstance(){
        if(instance == null){
            synchronized (InMemoryStorage.class){
                if(instance== null){
                    instance = new InMemoryStorage();
                }
            }
        }
        return instance;
    }
    public boolean productExists(int id, Brand brand){
        return productMap.containsKey(new ProductKey(id,brand));
    }
//    public boolean addProduct(Product product){
//        if (product == null) {
//            throw new IllegalArgumentException("Product cannot be null");
//        }
//        boolean isExists = productExists(product.getId(), product.getBrand());
//        if (isExists)return false;
//        else {
//            productMap.put(new ProductKey(product.getId(), product.getBrand()), product);
//            return true;
//        }
//    }
    public boolean addProduct(Product product){
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null");
        }

        return productMap.putIfAbsent(product.getKey(), product) == null;
    }
    public int addProducts(Collection<? extends Product> products){
        int addedCount = 0;
        for(Product product : products){
            if(addProduct(product)){
                addedCount++;
            }
        }
        return addedCount;
    }
    public List<Product> getAllProducts(){
        return new ArrayList<>(productMap.values());
    }
    public int getProductCount(){
        return productMap.size();
    }
    public void clear(){
        productMap.clear();
    }
}
