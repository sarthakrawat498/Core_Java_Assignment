package product;

import enums.Brand;
import enums.Type;

public class PumaProduct extends Product {

    public PumaProduct(int id, String color, int size, Type type) {
        super(id, color, size, Brand.PUMA, type);
    }
}
