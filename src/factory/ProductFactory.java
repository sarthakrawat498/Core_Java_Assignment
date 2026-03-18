package factory;

import enums.Brand;
import enums.Type;
import product.Product;
import product.PumaProduct;
import product.NikeProduct;

public class ProductFactory {
    public static Product createProduct(int id, Brand brand, String color, int size, Type type, Double price){
        if(brand == Brand.PUMA){
            return new PumaProduct(id,color,size,type);
        }else if(brand == Brand.NIKE){
            if(price == null){
                throw new IllegalArgumentException("Price must be provided for Nike Items");
            }
            return new NikeProduct(id,color,size,type,price);
        }else{
            throw new IllegalArgumentException("Unsupported brand : " + brand);
        }
    }
}
