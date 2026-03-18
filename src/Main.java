import product.Product;
import utils.CSVReaderUtil;

import java.io.File;
import java.util.ArrayList;
import java.io.IOException;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
//        List<Product> list = new ArrayList<>(CSVReaderUtil.readPumaLine(new File("CSV_files/puma-1.csv")));
//        for(Product product : list){
//            System.out.println(product);
//        }
        List<Product> list = new ArrayList<>(CSVReaderUtil.readNikeLine(new File("CSV_files/nike-1.csv")));
        for(Product product : list){
            System.out.println(product);
        }
    }
}