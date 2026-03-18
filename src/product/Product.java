package product;

import Storage.ProductKey;
import enums.Brand;
import enums.Type;

public abstract class Product {
    private int id;
    private String color;
    private int size;
    private Brand brand;
    private Type type;

    public Product(int id, String color, int size, Brand brand, Type type) {
        this.id = id;
        this.color = color;
        this.size = size;
        this.brand = brand;
        this.type = type;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public Brand getBrand() {
        return brand;
    }

    public void setBrand(Brand brand) {
        this.brand = brand;
    }

    public Type getType() {
        return type;
    }

    public void setType(Type type) {
        this.type = type;
    }

    public ProductKey getKey(){
        return new ProductKey(this.id,this.brand);
    }
    @Override
    public String toString() {
        return "id = "+this.id+", brand = "+ this.brand+", color = "+this.color+", size = "+this.size+", type = "+this.type;
    }
}
