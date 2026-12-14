package com.liulishuo.filedownloader;

import android.app.Notification;
import android.os.Looper;
import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
public class FileDownloadLine {

    static class ConnectListener implements Runnable {
        private boolean mIsFinished = false;
        private final ConnectSubscriber mSubscriber;

        ConnectListener(ConnectSubscriber connectSubscriber) {
            this.mSubscriber = connectSubscriber;
        }

        public boolean isFinished() {
            return this.mIsFinished;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this) {
                this.mSubscriber.connected();
                this.mIsFinished = true;
                notifyAll();
            }
        }
    }

    interface ConnectSubscriber {
        void connected();

        Object getValue();
    }

    private void wait(ConnectSubscriber connectSubscriber) {
        ConnectListener connectListener = new ConnectListener(connectSubscriber);
        synchronized (connectListener) {
            FileDownloader.getImpl().bindService(connectListener);
            if (!connectListener.isFinished()) {
                if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                    throw new IllegalThreadStateException("Sorry, FileDownloader can not block the main thread, because the system is also  callbacks ServiceConnection#onServiceConnected method in the main thread.");
                }
                try {
                    connectListener.wait(200000L);
                } catch (InterruptedException e7) {
                    e7.printStackTrace();
                }
            }
        }
    }

    public long getSoFar(final int i7) {
        if (FileDownloader.getImpl().isServiceConnected()) {
            return FileDownloader.getImpl().getSoFar(i7);
        }
        ConnectSubscriber connectSubscriber = new ConnectSubscriber() { // from class: com.liulishuo.filedownloader.FileDownloadLine.2
            private long mValue;

            @Override // com.liulishuo.filedownloader.FileDownloadLine.ConnectSubscriber
            public void connected() {
                this.mValue = FileDownloader.getImpl().getSoFar(i7);
            }

            @Override // com.liulishuo.filedownloader.FileDownloadLine.ConnectSubscriber
            public Object getValue() {
                return Long.valueOf(this.mValue);
            }
        };
        wait(connectSubscriber);
        return ((Long) connectSubscriber.getValue()).longValue();
    }

    public byte getStatus(final int i7, final String str) {
        if (FileDownloader.getImpl().isServiceConnected()) {
            return FileDownloader.getImpl().getStatus(i7, str);
        }
        if (str != null && new File(str).exists()) {
            return (byte) -3;
        }
        ConnectSubscriber connectSubscriber = new ConnectSubscriber() { // from class: com.liulishuo.filedownloader.FileDownloadLine.4
            private byte mValue;

            @Override // com.liulishuo.filedownloader.FileDownloadLine.ConnectSubscriber
            public void connected() {
                this.mValue = FileDownloader.getImpl().getStatus(i7, str);
            }

            @Override // com.liulishuo.filedownloader.FileDownloadLine.ConnectSubscriber
            public Object getValue() {
                return Byte.valueOf(this.mValue);
            }
        };
        wait(connectSubscriber);
        return ((Byte) connectSubscriber.getValue()).byteValue();
    }

    public long getTotal(final int i7) {
        if (FileDownloader.getImpl().isServiceConnected()) {
            return FileDownloader.getImpl().getTotal(i7);
        }
        ConnectSubscriber connectSubscriber = new ConnectSubscriber() { // from class: com.liulishuo.filedownloader.FileDownloadLine.3
            private long mValue;

            @Override // com.liulishuo.filedownloader.FileDownloadLine.ConnectSubscriber
            public void connected() {
                this.mValue = FileDownloader.getImpl().getTotal(i7);
            }

            @Override // com.liulishuo.filedownloader.FileDownloadLine.ConnectSubscriber
            public Object getValue() {
                return Long.valueOf(this.mValue);
            }
        };
        wait(connectSubscriber);
        return ((Long) connectSubscriber.getValue()).longValue();
    }

    public void startForeground(final int i7, final Notification notification) {
        if (FileDownloader.getImpl().isServiceConnected()) {
            FileDownloader.getImpl().startForeground(i7, notification);
        } else {
            wait(new ConnectSubscriber() { // from class: com.liulishuo.filedownloader.FileDownloadLine.1
                @Override // com.liulishuo.filedownloader.FileDownloadLine.ConnectSubscriber
                public void connected() {
                    FileDownloader.getImpl().startForeground(i7, notification);
                }

                @Override // com.liulishuo.filedownloader.FileDownloadLine.ConnectSubscriber
                public Object getValue() {
                    return null;
                }
            });
        }
    }
}
