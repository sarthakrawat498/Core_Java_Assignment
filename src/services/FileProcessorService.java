package services;

import enums.Brand;
import exceptions.FileProcessingException;
import product.Product;
import store.InMemoryStore;
import utils.CSVReaderUtil;

import java.io.File;
import java.util.List;

public class FileProcessorService {
    private final InMemoryStore store;

    public FileProcessorService() {
        this.store = InMemoryStore.getInstance();
    }
    public int processPumaFile(File file){
        try{
            System.out.println("Processing Puma File : " + file.getName());
            List<Product> products = CSVReaderUtil.readPumaLine(file);
            int addedCount = store.addProducts(products);
            System.out.println("Added " + addedCount + " new Puma products from " + file.getName());
            return addedCount;
        }catch(FileProcessingException e){
            System.out.println("Error processing Puma File : " + file.getName() + " : " + e.getMessage());
            return 0;
        }
    }
    public int processNikeFile(File file){
        try{
            System.out.println("Processing Nike File : " + file.getName());
            List<Product> products = CSVReaderUtil.readNikeLine(file);
            int addedCount = store.addProducts(products);
            System.out.println("Added " + addedCount + " new Nike products from " + file.getName());
            return addedCount;
        }catch(FileProcessingException e){
            System.out.println("Error processing Nike File : " + file.getName() + " : " + e.getMessage());
            return 0;
        }
    }
    public int processFile(File file, Brand brand){
        if(brand == Brand.PUMA){
            return processPumaFile(file);
        }else if(brand == Brand.NIKE){
            return processNikeFile(file);
        }else{
            throw new IllegalArgumentException("Unsupported brand : " + brand);
        }
    }
}
