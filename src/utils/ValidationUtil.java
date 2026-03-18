package utils;

import enums.Brand;
import enums.Type;
import exceptions.InvalidInputException;

public class ValidationUtil {
    private ValidationUtil(){

    }
    public static void validateId(String id){
        if(id==null || id.trim().isEmpty() ){
            throw  new InvalidInputException("ID cannot be null or empty");
        }
    }
    public static int parseAndValidateId(String id){
        validateId(id);
        try{
            int parsedId = Integer.parseInt(id);
            if(parsedId <= 0){
                throw new InvalidInputException("ID must be greater than 0");
            }
            return parsedId;
        }catch(NumberFormatException e){
            throw new InvalidInputException("ID must be a valid number");
        }
    }
    public static Brand validateBrand(String brand){
        if(brand == null || brand.trim().isEmpty()){
            throw new InvalidInputException("Brand cannot be null or empty");
        }
        try{
            return Brand.valueOf(brand.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new InvalidInputException("Invalid brand : " + brand + " Must be NIKE or PUMA");
        }
    }
    public static void validateColor(String color){
        if(color == null || color.trim().isEmpty()){
            throw new InvalidInputException("Color must not be null or empty");
        }
        if(!color.matches("^[a-zA-Z]+$")){
            throw new InvalidInputException("Color must contain only alphabetic characters (no numbers || special characters allowed) :" + color);
        }
    }
    public static void validateSize(int size){
        if(size <= ConstantsUtil.MIN_SIZE || size > ConstantsUtil.MAX_SIZE){
            throw new InvalidInputException(String.format("Size must be in the range of %d and %d. Entered by user : %d",ConstantsUtil.MIN_SIZE,ConstantsUtil.MAX_SIZE, size));
        }
    }
    public static int validateSize(String sizeString){
        if(sizeString == null || sizeString.trim().isEmpty()){
            throw new InvalidInputException("Size cannot be null or empty.");
        }
        try{
            int size = Integer.parseInt(sizeString.trim());
            validateSize(size);
            return size;
        }catch (InvalidInputException e){
            throw new InvalidInputException("Size must be a valid Integer : " + sizeString);
        }
    }
    public static Type validateType(String itemType){
        if(itemType == null || itemType.trim().isEmpty()){
            throw new InvalidInputException("Item Type cannot be null or empty");
        }
        try {
            return Type.valueOf(itemType.trim().toUpperCase());
        }catch (InvalidInputException e){
            throw new InvalidInputException("Invalid type : " + itemType + " Must be Shoe or Shirt");
        }
    }
    public static void validatePrice(double price){
        if (price == 0) {
            throw new InvalidInputException("Price cannot be zero");
        }
        else if(price < 0 ){
            throw new InvalidInputException("Price cannot be negative. User Entered : " + price);
        }
        else if (price > 100000) {
            throw new InvalidInputException("Price exceeds allowed limit");
        }
    }
    public static double validatePrice(String priceStr) {
        if (priceStr == null || priceStr.trim().isEmpty()) {
            throw new InvalidInputException("Price cannot be null or empty");
        }
        try {
            double price = Double.parseDouble(priceStr.trim());
            validatePrice(price);
            return price;
        } catch (NumberFormatException e) {
            throw new InvalidInputException("Price must be a valid number. Provided: " + priceStr);
        }
    }
    public static void validateCsvRowLength(String[] row , int expectedColumns , String brand){
        if(row == null || row.length != expectedColumns){
            throw new InvalidInputException(
                    String.format("Invalid CSV format for %s. Expected %d columns , found %d",brand , expectedColumns , row == null ? 0 : row.length)
            );
        }
    }
}
