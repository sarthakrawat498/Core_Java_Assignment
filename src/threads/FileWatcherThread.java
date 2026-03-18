package threads;

import enums.Brand;
import services.FileProcessorService;
import utils.ConstantsUtil;

import java.io.File;
import java.util.Set;

public class FileWatcherThread implements Runnable {
    private final Brand brand;
    private final String dataDirectory;
    private final Set<String> processedFiles;
    private final FileProcessorService fileProcessorService;

    public FileWatcherThread(Brand brand, String dataDirectory, Set<String> processedFiles) {
        this.brand = brand;
        this.dataDirectory = dataDirectory;
        this.processedFiles = processedFiles;
        this.fileProcessorService = new FileProcessorService();
    }

    @Override
    public void run() {
        try{
            scanForNewFiles();
        }catch(Exception e){
            System.err.println("Error in : " + brand + " file watcher thread: " + e.getMessage());
            e.printStackTrace();
        }
    }
    public Brand getBrand(){
        return brand;
    }
    private void scanForNewFiles(){
        File directory = new File(dataDirectory);
        if( !directory.exists() || !directory.isDirectory() ){
            System.err.println(brand + " watcher : Data Directory does not exist: " + dataDirectory);
            return;
        }
        String brandPrefix = brand.name().toLowerCase();
        File[] files = directory.listFiles((dir,name)->
                name.toLowerCase().startsWith(brandPrefix) && name.toLowerCase().endsWith(ConstantsUtil.CSV_EXTENSION)
        );

        if(files == null || files.length == 0)return;

        for(File file : files){
            String fileName = file.getName();
            synchronized (processedFiles){
                if(processedFiles.contains(fileName))continue;
                //process new files
                System.out.println("\n[" + brand + " Thread] New file detected: " + fileName);
                int addedCount = fileProcessorService.processFile(file,brand);
                System.out.println("[" + brand + " Thread] Processing complete. Added " + addedCount + " items.");
                //add to set
                processedFiles.add(fileName);
            }


        }

    }
}
