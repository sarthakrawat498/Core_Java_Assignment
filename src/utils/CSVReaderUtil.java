package utils;

import enums.Brand;
import enums.Type;
import exceptions.FileProcessingException;
import exceptions.InvalidInputException;
import factory.ProductFactory;
import product.Product;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CSVReaderUtil {
    private static final int PUMA_COLUMN_COUNT = 5;
    private static final int NIKE_COLUMN_COUNT = 6;
    private CSVReaderUtil(){}

    private static boolean isHeaderLine(String line){
        String upperLine = line.toUpperCase();
        return upperLine.contains("ID") && upperLine.contains("BRAND") && upperLine.contains("COLOR") && upperLine.contains("SIZE") && upperLine.contains("TYPE");
    }
    private static Product parsePumaLine(String line){
        String[] columns = line.split(",");
        ValidationUtil.validateCsvRowLength(columns, PUMA_COLUMN_COUNT, "PUMA");

        int validatedId = ValidationUtil.parseAndValidateId(columns[0].trim());
        Brand validatedBrand = ValidationUtil.validateBrand(columns[1].trim());

        String validatedColor = columns[2].trim();
        ValidationUtil.validateColor(validatedColor);

        int validatedSize = ValidationUtil.validateSize(columns[3].trim());
        Type validatedType = ValidationUtil.validateType(columns[4].trim());

        return ProductFactory.createProduct(validatedId, validatedBrand, validatedColor, validatedSize, validatedType, null );
    }
    public static List<Product> readPumaLine(File file){
        List<Product> products = new ArrayList<>();
        int lineNumber = 0 ;
        try(BufferedReader reader = new BufferedReader(new FileReader(file))){
            String line;
            boolean isFirstLine = true;
            while((line = reader.readLine()) != null){
                lineNumber++;

                if(isFirstLine && isHeaderLine(line)){
                    isFirstLine = false;
                    continue;
                }
                isFirstLine = false;

                if(line.trim().isEmpty())continue;

                try{
                    Product product = parsePumaLine(line);
                    products.add(product);
                }catch (InvalidInputException e){
                    System.err.println("Warning : Skipping invalid line " + lineNumber + " in file " + file.getName() +" : " + e.getMessage());
                }
            }
        }catch (IOException e){
            throw new FileProcessingException("Failed to read Puma CSV File: " + file.getName(),e);
        }
        return products;
    }
    private static Product parseNikeLine(String line){
        String[] columns = line.split(",");
        ValidationUtil.validateCsvRowLength(columns,NIKE_COLUMN_COUNT, "NIKE");

        int validatedId = ValidationUtil.parseAndValidateId(columns[0].trim());
        Brand validatedBrand = ValidationUtil.validateBrand(columns[1].trim());

        String validatedColor = columns[2].trim();
        ValidationUtil.validateColor(validatedColor);

        int validatedSize = ValidationUtil.validateSize(columns[3].trim());
        Type validatedType = ValidationUtil.validateType(columns[4].trim());
        double validatedPrice = ValidationUtil.validatePrice(columns[5].trim());

        return ProductFactory.createProduct(validatedId, validatedBrand, validatedColor, validatedSize, validatedType, validatedPrice );
    }
    public static List<Product> readNikeLine(File file){
        List<Product> products = new ArrayList<>();
        int lineNumber = 0 ;
        try(BufferedReader reader = new BufferedReader(new FileReader(file))){
            String line;
            boolean isFirstLine = true;
            while((line = reader.readLine()) != null){
                lineNumber++;

                if(isFirstLine && isHeaderLine(line)){
                    isFirstLine = false;
                    continue;
                }
                isFirstLine = false;

                if(line.trim().isEmpty())continue;

                try{
                    Product product = parseNikeLine(line);
                    products.add(product);
                }catch (InvalidInputException e){
                    System.err.println("Warning : Skipping invalid line " + lineNumber + " in file " + file.getName() +" : " + e.getMessage());
                }
            }
        }catch (IOException e){
            throw new FileProcessingException("Failed to read Nike CSV File: " + file.getName(),e);
        }
        return products;
    }
}
