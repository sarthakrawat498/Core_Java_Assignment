# Core Java Assignment - Product Management System

A comprehensive Java application for managing Nike and Puma products with CSV file processing and real-time file watching.

## 🎯 Features

- **Product Management**: Nike (with price) and Puma products
- **Factory Pattern**: Automatic product creation based on brand
- **In-Memory Store**: Thread-safe singleton storage with duplicate detection
- **CSV Processing**: Read and validate product data from CSV files
- **File Watching**: Real-time monitoring for new CSV files (every 30 seconds)
- **Comprehensive Validation**: ID, brand, color, size, type, and price validation

## 📁 Project Structure

```
Core_Java_Assignment/
├── src/                      # Source code
│   ├── Main.java            # Application entry point
│   ├── product/             # Product models (Nike, Puma)
│   ├── factory/             # Product factory
│   ├── store/               # In-memory storage
│   ├── enums/               # Brand and Type enums
│   ├── utils/               # Validation, CSV reading, constants
│   ├── services/            # File processing and watching services
│   └── threads/             # File watcher threads
├── test/                    # JUnit 5 test suite (134 tests)
├── CSV_files/               # CSV data files
│   ├── nike-1.csv          # Nike products (id,brand,color,size,type,price)
│   └── puma-1.csv          # Puma products (id,brand,color,size,type)
└── lib/                     # JUnit 5 libraries
```

## 🚀 Running the Application

### Run Main Application
```bash
# In IntelliJ IDEA: Right-click Main.java → Run
# Or from command line:
cd src
javac -d ../out Main.java
cd ..
java -cp out Main
```

### Run Tests
```bash
# All 134 tests (100% pass rate)
java -jar lib/junit-platform-console-standalone-1.8.1.jar --class-path out --scan-class-path
```

## 📊 Test Results

✅ **134 tests - ALL PASSED (100% success rate)**

- Validation Tests: 35
- Store Tests: 12
- Product Tests: 12
- CSV Processing: 10
- File Watching: 10
- Enums: 18
- Factory: 6
- Others: 31

**Execution Time:** 520ms

## 🔧 IntelliJ IDEA Setup

1. **Mark test folder**: Right-click `test` → Mark Directory as → Test Sources Root
2. **Add JUnit**: File → Project Structure → Modules → Dependencies → Add JARs from `lib/`
3. **Run tests**: Right-click `test` folder → Run 'All Tests'

## 📝 CSV File Format

**Nike (6 columns):**
```csv
id,brand,color,size,type,price
1,NIKE,red,10,SHOE,1000.50
```

**Puma (5 columns):**
```csv
id,brand,color,size,type
1,PUMA,blue,8,SHIRT
```

## ✅ Validation Rules

- **ID**: Positive integer
- **Brand**: NIKE or PUMA (case-insensitive)
- **Color**: Alphabetic characters only
- **Size**: Range 3-15
- **Type**: SHOE or SHIRT
- **Price**: Positive, ≤ 100,000 (Nike only)

## 🧵 File Watching

The application monitors `CSV_files/` directory every 30 seconds:
- Nike thread processes `nike-*.csv` files
- Puma thread processes `puma-*.csv` files
- Prevents duplicate file processing
- Thread-safe concurrent operations

## 📄 License

Educational project for Core Java Assignment.

