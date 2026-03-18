package product;

import enums.Brand;
import enums.Type;

public class NikeProduct extends Product {
    private double price;
    public NikeProduct(int id, String color, int size,Type type, double price) {
        super(id, color, size,Brand.NIKE, type);
        this.price=price;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
    public String toString() {
        return super.toString() + ", price = " + this.price;
    }

}
