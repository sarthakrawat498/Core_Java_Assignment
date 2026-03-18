import product.Product;
import runner.ConsoleUI;
import services.FileWatcherService;
import utils.CSVReaderUtil;
import utils.ConstantsUtil;

import java.io.File;
import java.util.ArrayList;
import java.io.IOException;
import java.util.List;

public class Main {
    private static final String DATA_DIRECTORY = ConstantsUtil.DATA_DIRECTORY;
    public static void main(String[] args){
        System.out.println("========================================");
        System.out.println("Core Java Assignment Application");
        System.out.println("========================================\n");

        FileWatcherService fileWatcher = new FileWatcherService(DATA_DIRECTORY);
        fileWatcher.startWatching();

        System.out.println("Loading initial data...");
        try{
            Thread.sleep(3000);
        }catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }

        System.out.println("Initial data loaded. Total files processed: "
                + fileWatcher.getProcessedFileCount());

        ConsoleUI consoleUI = new ConsoleUI();
        consoleUI.start();

        consoleUI.close();
        fileWatcher.stopWatching();

        System.out.println("\n========================================");
        System.out.println("Application terminated successfully");
        System.out.println("========================================");

    }
}