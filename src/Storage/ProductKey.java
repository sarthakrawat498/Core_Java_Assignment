package Storage;

import enums.Brand;
import java.util.Objects;

public final class ProductKey {

    private final int id;
    private final Brand brand;

    public ProductKey(int id, Brand brand) {
        this.id = id;
        this.brand = brand;
    }

    public int getId() {
        return id;
    }

    public Brand getBrand() {
        return brand;
    }
//internally used during get,put and containsKey operations to ensure correct key lookup and avoid duplicates
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof ProductKey)) return false;
        ProductKey that = (ProductKey) obj;
        return id == that.id && brand == that.brand;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, brand);
    }

    @Override
    public String toString() {
        return "Storage.ProductKey{" +
                "id=" + id +
                ", brand=" + brand +
                '}';
    }
}