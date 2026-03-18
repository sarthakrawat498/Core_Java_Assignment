package services;

import threads.FileWatcherThread;
import threads.ScheduledFileWatcherThread;

public class FileWatcherService {
    private static ScheduledFileWatcherThread scheduledWatcher;
    public FileWatcherService(String dataDirectory){
        this.scheduledWatcher = new ScheduledFileWatcherThread(dataDirectory);
    }
    public void startWatching(){
        scheduledWatcher.startWatching();
    }
    public void stopWatching(){
        scheduledWatcher.stopWatching();
    }
    public int getProcessedFileCount(){
        return scheduledWatcher.getProcessedFileCount();
    }
}
