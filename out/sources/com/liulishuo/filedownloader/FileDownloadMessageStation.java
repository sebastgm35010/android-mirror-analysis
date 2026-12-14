package com.liulishuo.filedownloader;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.liulishuo.filedownloader.util.FileDownloadExecutors;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes5.dex */
public class FileDownloadMessageStation {
    public static final int DEFAULT_INTERVAL = 10;
    public static final int DEFAULT_SUB_PACKAGE_SIZE = 5;
    static final int DISPOSE_MESSENGER_LIST = 2;
    static final int HANDOVER_A_MESSENGER = 1;
    private final ArrayList<IFileDownloadMessenger> disposingList;
    private final Handler handler;
    private final Object queueLock;
    private final LinkedBlockingQueue<IFileDownloadMessenger> waitingQueue;
    private static final Executor BLOCK_COMPLETED_POOL = FileDownloadExecutors.newDefaultThreadPool(5, "BlockCompleted");
    static int INTERVAL = 10;
    static int SUB_PACKAGE_SIZE = 5;

    private static final class HolderClass {
        private static final FileDownloadMessageStation INSTANCE = new FileDownloadMessageStation();

        private HolderClass() {
        }
    }

    private static class UIHandlerCallback implements Handler.Callback {
        private UIHandlerCallback() {
        }

        private void dispose(ArrayList<IFileDownloadMessenger> arrayList) {
            for (IFileDownloadMessenger iFileDownloadMessenger : arrayList) {
                if (!FileDownloadMessageStation.interceptBlockCompleteMessage(iFileDownloadMessenger)) {
                    iFileDownloadMessenger.handoverMessage();
                }
            }
            arrayList.clear();
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i7 = message.what;
            if (i7 == 1) {
                ((IFileDownloadMessenger) message.obj).handoverMessage();
            } else if (i7 == 2) {
                dispose((ArrayList) message.obj);
                FileDownloadMessageStation.getImpl().push();
            }
            return true;
        }
    }

    private void enqueue(IFileDownloadMessenger iFileDownloadMessenger) {
        synchronized (this.queueLock) {
            this.waitingQueue.offer(iFileDownloadMessenger);
        }
        push();
    }

    public static FileDownloadMessageStation getImpl() {
        return HolderClass.INSTANCE;
    }

    private void handoverInUIThread(IFileDownloadMessenger iFileDownloadMessenger) {
        Handler handler = this.handler;
        handler.sendMessage(handler.obtainMessage(1, iFileDownloadMessenger));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean interceptBlockCompleteMessage(final IFileDownloadMessenger iFileDownloadMessenger) {
        if (!iFileDownloadMessenger.isBlockingCompleted()) {
            return false;
        }
        BLOCK_COMPLETED_POOL.execute(new Runnable() { // from class: com.liulishuo.filedownloader.FileDownloadMessageStation.1
            @Override // java.lang.Runnable
            public void run() {
                iFileDownloadMessenger.handoverMessage();
            }
        });
        return true;
    }

    public static boolean isIntervalValid() {
        return INTERVAL > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void push() {
        synchronized (this.queueLock) {
            try {
                if (this.disposingList.isEmpty()) {
                    if (this.waitingQueue.isEmpty()) {
                        return;
                    }
                    int i7 = 0;
                    if (isIntervalValid()) {
                        int i8 = INTERVAL;
                        int iMin = Math.min(this.waitingQueue.size(), SUB_PACKAGE_SIZE);
                        while (i7 < iMin) {
                            this.disposingList.add(this.waitingQueue.remove());
                            i7++;
                        }
                        i7 = i8;
                    } else {
                        this.waitingQueue.drainTo(this.disposingList);
                    }
                    Handler handler = this.handler;
                    handler.sendMessageDelayed(handler.obtainMessage(2, this.disposingList), i7);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void requestEnqueue(IFileDownloadMessenger iFileDownloadMessenger) {
        requestEnqueue(iFileDownloadMessenger, false);
    }

    private FileDownloadMessageStation() {
        this.queueLock = new Object();
        this.disposingList = new ArrayList<>();
        this.handler = new Handler(Looper.getMainLooper(), new UIHandlerCallback());
        this.waitingQueue = new LinkedBlockingQueue<>();
    }

    void requestEnqueue(IFileDownloadMessenger iFileDownloadMessenger, boolean z6) {
        if (iFileDownloadMessenger.handoverDirectly()) {
            iFileDownloadMessenger.handoverMessage();
            return;
        }
        if (interceptBlockCompleteMessage(iFileDownloadMessenger)) {
            return;
        }
        if (!isIntervalValid() && !this.waitingQueue.isEmpty()) {
            synchronized (this.queueLock) {
                try {
                    if (!this.waitingQueue.isEmpty()) {
                        Iterator<IFileDownloadMessenger> it = this.waitingQueue.iterator();
                        while (it.hasNext()) {
                            handoverInUIThread(it.next());
                        }
                    }
                    this.waitingQueue.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (!isIntervalValid() || z6) {
            handoverInUIThread(iFileDownloadMessenger);
        } else {
            enqueue(iFileDownloadMessenger);
        }
    }
}
