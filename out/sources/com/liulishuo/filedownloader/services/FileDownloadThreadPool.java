package com.liulishuo.filedownloader.services;

import android.util.SparseArray;
import com.liulishuo.filedownloader.download.DownloadLaunchRunnable;
import com.liulishuo.filedownloader.util.FileDownloadExecutors;
import com.liulishuo.filedownloader.util.FileDownloadLog;
import com.liulishuo.filedownloader.util.FileDownloadProperties;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes5.dex */
class FileDownloadThreadPool {
    private int mMaxThreadCount;
    private ThreadPoolExecutor mThreadPool;
    private SparseArray<DownloadLaunchRunnable> runnablePool = new SparseArray<>();
    private final String threadPrefix = "Network";
    private int mIgnoreCheckTimes = 0;

    FileDownloadThreadPool(int i7) {
        this.mThreadPool = FileDownloadExecutors.newDefaultThreadPool(i7, "Network");
        this.mMaxThreadCount = i7;
    }

    private synchronized void filterOutNoExist() {
        try {
            SparseArray<DownloadLaunchRunnable> sparseArray = new SparseArray<>();
            int size = this.runnablePool.size();
            for (int i7 = 0; i7 < size; i7++) {
                int iKeyAt = this.runnablePool.keyAt(i7);
                DownloadLaunchRunnable downloadLaunchRunnable = this.runnablePool.get(iKeyAt);
                if (downloadLaunchRunnable != null && downloadLaunchRunnable.isAlive()) {
                    sparseArray.put(iKeyAt, downloadLaunchRunnable);
                }
            }
            this.runnablePool = sparseArray;
        } catch (Throwable th) {
            throw th;
        }
    }

    public void cancel(int i7) {
        filterOutNoExist();
        synchronized (this) {
            try {
                DownloadLaunchRunnable downloadLaunchRunnable = this.runnablePool.get(i7);
                if (downloadLaunchRunnable != null) {
                    downloadLaunchRunnable.pause();
                    boolean zRemove = this.mThreadPool.remove(downloadLaunchRunnable);
                    if (FileDownloadLog.NEED_LOG) {
                        FileDownloadLog.d(this, "successful cancel %d %B", Integer.valueOf(i7), Boolean.valueOf(zRemove));
                    }
                }
                this.runnablePool.remove(i7);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized int exactSize() {
        filterOutNoExist();
        return this.runnablePool.size();
    }

    public void execute(DownloadLaunchRunnable downloadLaunchRunnable) {
        downloadLaunchRunnable.pending();
        synchronized (this) {
            this.runnablePool.put(downloadLaunchRunnable.getId(), downloadLaunchRunnable);
        }
        this.mThreadPool.execute(downloadLaunchRunnable);
        int i7 = this.mIgnoreCheckTimes;
        if (i7 < 600) {
            this.mIgnoreCheckTimes = i7 + 1;
        } else {
            filterOutNoExist();
            this.mIgnoreCheckTimes = 0;
        }
    }

    public synchronized int findRunningTaskIdBySameTempPath(String str, int i7) {
        if (str == null) {
            return 0;
        }
        int size = this.runnablePool.size();
        for (int i8 = 0; i8 < size; i8++) {
            DownloadLaunchRunnable downloadLaunchRunnableValueAt = this.runnablePool.valueAt(i8);
            if (downloadLaunchRunnableValueAt != null && downloadLaunchRunnableValueAt.isAlive() && downloadLaunchRunnableValueAt.getId() != i7 && str.equals(downloadLaunchRunnableValueAt.getTempFilePath())) {
                return downloadLaunchRunnableValueAt.getId();
            }
        }
        return 0;
    }

    public synchronized List<Integer> getAllExactRunningDownloadIds() {
        ArrayList arrayList;
        filterOutNoExist();
        arrayList = new ArrayList();
        for (int i7 = 0; i7 < this.runnablePool.size(); i7++) {
            SparseArray<DownloadLaunchRunnable> sparseArray = this.runnablePool;
            arrayList.add(Integer.valueOf(sparseArray.get(sparseArray.keyAt(i7)).getId()));
        }
        return arrayList;
    }

    public synchronized boolean isInThreadPool(int i7) {
        DownloadLaunchRunnable downloadLaunchRunnable;
        downloadLaunchRunnable = this.runnablePool.get(i7);
        return downloadLaunchRunnable != null && downloadLaunchRunnable.isAlive();
    }

    public synchronized boolean setMaxNetworkThreadCount(int i7) {
        if (exactSize() > 0) {
            FileDownloadLog.w(this, "Can't change the max network thread count, because the  network thread pool isn't in IDLE, please try again after all running tasks are completed or invoking FileDownloader#pauseAll directly.", new Object[0]);
            return false;
        }
        int validNetworkThreadCount = FileDownloadProperties.getValidNetworkThreadCount(i7);
        if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.d(this, "change the max network thread count, from %d to %d", Integer.valueOf(this.mMaxThreadCount), Integer.valueOf(validNetworkThreadCount));
        }
        List<Runnable> listShutdownNow = this.mThreadPool.shutdownNow();
        this.mThreadPool = FileDownloadExecutors.newDefaultThreadPool(validNetworkThreadCount, "Network");
        if (listShutdownNow.size() > 0) {
            FileDownloadLog.w(this, "recreate the network thread pool and discard %d tasks", Integer.valueOf(listShutdownNow.size()));
        }
        this.mMaxThreadCount = validNetworkThreadCount;
        return true;
    }
}
