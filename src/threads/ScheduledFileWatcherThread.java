package threads;

import enums.Brand;
import utils.ConstantsUtil;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class ScheduledFileWatcherThread {
    private final ScheduledExecutorService scheduler;
    private final Set<String> processedFiles;
    private final String dataDirectory;

    private static final int SCAN_INTERVAL_SECONDS = ConstantsUtil.FILE_SCAN_INTERVAL_SECONDS;
    private static final int THREAD_POOL_SIZE = ConstantsUtil.THREAD_POOL_SIZE;

    public ScheduledFileWatcherThread(String dataDirectory) {
        this.dataDirectory = dataDirectory;
        this.scheduler = Executors.newScheduledThreadPool(THREAD_POOL_SIZE);
        // Use ConcurrentHashMap.newKeySet() for thread-safe set
        this.processedFiles = ConcurrentHashMap.newKeySet();
    }
    public void startWatching(){
        System.out.println("========================================");
        System.out.println("Starting File Watcher Threads");
        System.out.println("========================================");
        System.out.println("Monitoring directory: " + dataDirectory);
        System.out.println("Scan interval: " + SCAN_INTERVAL_SECONDS + " seconds");
        System.out.println();

        //Puma File Watcher Thread creation and instantiation
        FileWatcherThread pumaWatcher = new FileWatcherThread(Brand.PUMA, dataDirectory, processedFiles);
        scheduler.scheduleAtFixedRate(
                pumaWatcher,
                0,
                SCAN_INTERVAL_SECONDS,
                TimeUnit.SECONDS
        );
        System.out.println("PUMA watcher thread started");

        //Nike File Watcher Thread creation and instantiation
        FileWatcherThread nikeWatcher = new FileWatcherThread(Brand.NIKE, dataDirectory, processedFiles);
        scheduler.scheduleAtFixedRate(
                nikeWatcher,
                0,
                SCAN_INTERVAL_SECONDS,
                TimeUnit.SECONDS
        );
        System.out.println("NIKE watcher thread started");
    }
    public void stopWatching(){
        System.out.println("\n========================================");
        System.out.println("Stopping File Watcher Threads");
        System.out.println("========================================");

        scheduler.shutdown();
        try{
            if(!scheduler.awaitTermination(5,TimeUnit.SECONDS)){
                System.out.println("Force stopping threads...");
                scheduler.shutdownNow();
            }
            System.out.println("✓ All watcher threads stopped");
        }catch(InterruptedException e){
            scheduler.shutdownNow();
            Thread.currentThread().interrupt();
            System.err.println("Thread shutdown interrupted");
        }
    }
    /**
     * Get count of processed files
     */
    public int getProcessedFileCount() {
        return processedFiles.size();
    }

    /**
     * Get set of processed files
     */
    public Set<String> getProcessedFiles() {
        return new HashSet<>(processedFiles);
    }
}
