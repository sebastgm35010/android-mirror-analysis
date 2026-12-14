package com.liulishuo.filedownloader.database;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.liulishuo.filedownloader.model.ConnectionModel;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.util.FileDownloadHelper;
import com.liulishuo.filedownloader.util.FileDownloadLog;
import com.liulishuo.filedownloader.util.FileDownloadProperties;
import com.liulishuo.filedownloader.util.FileDownloadUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes5.dex */
public class RemitDatabase implements FileDownloadDatabase {
    private static final int WHAT_CLEAN_LOCK = 0;
    private Handler handler;
    private volatile Thread parkThread;
    private final List<Integer> freeToDBIdList = new ArrayList();
    private AtomicInteger handlingId = new AtomicInteger();
    private final NoDatabaseImpl cachedDatabase = new NoDatabaseImpl();
    private final SqliteDatabaseImpl realDatabase = new SqliteDatabaseImpl();
    private final long minInterval = FileDownloadProperties.getImpl().downloadMinProgressTime;

    public static class Maker implements FileDownloadHelper.DatabaseCustomMaker {
        @Override // com.liulishuo.filedownloader.util.FileDownloadHelper.DatabaseCustomMaker
        public FileDownloadDatabase customMake() {
            return new RemitDatabase();
        }
    }

    public RemitDatabase() {
        HandlerThread handlerThread = new HandlerThread(FileDownloadUtils.getThreadPoolName("RemitHandoverToDB"));
        handlerThread.start();
        this.handler = new Handler(handlerThread.getLooper(), new Handler.Callback() { // from class: com.liulishuo.filedownloader.database.RemitDatabase.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                int i7 = message.what;
                if (i7 == 0) {
                    if (RemitDatabase.this.parkThread != null) {
                        LockSupport.unpark(RemitDatabase.this.parkThread);
                        RemitDatabase.this.parkThread = null;
                    }
                    return false;
                }
                try {
                    RemitDatabase.this.handlingId.set(i7);
                    RemitDatabase.this.syncCacheToDB(i7);
                    RemitDatabase.this.freeToDBIdList.add(Integer.valueOf(i7));
                    return false;
                } finally {
                    RemitDatabase.this.handlingId.set(0);
                    if (RemitDatabase.this.parkThread != null) {
                        LockSupport.unpark(RemitDatabase.this.parkThread);
                        RemitDatabase.this.parkThread = null;
                    }
                }
            }
        });
    }

    private void ensureCacheToDB(int i7) {
        this.handler.removeMessages(i7);
        if (this.handlingId.get() != i7) {
            syncCacheToDB(i7);
            return;
        }
        this.parkThread = Thread.currentThread();
        this.handler.sendEmptyMessage(0);
        LockSupport.park();
    }

    private boolean isNoNeedUpdateToRealDB(int i7) {
        return !this.freeToDBIdList.contains(Integer.valueOf(i7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void syncCacheToDB(int i7) {
        if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.d(this, "sync cache to db %d", Integer.valueOf(i7));
        }
        this.realDatabase.update(this.cachedDatabase.find(i7));
        List<ConnectionModel> listFindConnectionModel = this.cachedDatabase.findConnectionModel(i7);
        this.realDatabase.removeConnections(i7);
        Iterator<ConnectionModel> it = listFindConnectionModel.iterator();
        while (it.hasNext()) {
            this.realDatabase.insertConnectionModel(it.next());
        }
    }

    @Override // com.liulishuo.filedownloader.database.FileDownloadDatabase
    public void clear() {
        this.cachedDatabase.clear();
        this.realDatabase.clear();
    }

    @Override // com.liulishuo.filedownloader.database.FileDownloadDatabase
    public FileDownloadModel find(int i7) {
        return this.cachedDatabase.find(i7);
    }

    @Override // com.liulishuo.filedownloader.database.FileDownloadDatabase
    public List<ConnectionModel> findConnectionModel(int i7) {
        return this.cachedDatabase.findConnectionModel(i7);
    }

    @Override // com.liulishuo.filedownloader.database.FileDownloadDatabase
    public void insert(FileDownloadModel fileDownloadModel) {
        this.cachedDatabase.insert(fileDownloadModel);
        if (isNoNeedUpdateToRealDB(fileDownloadModel.getId())) {
            return;
        }
        this.realDatabase.insert(fileDownloadModel);
    }

    @Override // com.liulishuo.filedownloader.database.FileDownloadDatabase
    public void insertConnectionModel(ConnectionModel connectionModel) {
        this.cachedDatabase.insertConnectionModel(connectionModel);
        if (isNoNeedUpdateToRealDB(connectionModel.getId())) {
            return;
        }
        this.realDatabase.insertConnectionModel(connectionModel);
    }

    @Override // com.liulishuo.filedownloader.database.FileDownloadDatabase
    public FileDownloadDatabase.Maintainer maintainer() {
        SqliteDatabaseImpl sqliteDatabaseImpl = this.realDatabase;
        NoDatabaseImpl noDatabaseImpl = this.cachedDatabase;
        return sqliteDatabaseImpl.maintainer(noDatabaseImpl.downloaderModelMap, noDatabaseImpl.connectionModelListMap);
    }

    @Override // com.liulishuo.filedownloader.database.FileDownloadDatabase
    public void onTaskStart(int i7) {
        this.handler.sendEmptyMessageDelayed(i7, this.minInterval);
    }

    @Override // com.liulishuo.filedownloader.database.FileDownloadDatabase
    public boolean remove(int i7) {
        this.realDatabase.remove(i7);
        return this.cachedDatabase.remove(i7);
    }

    @Override // com.liulishuo.filedownloader.database.FileDownloadDatabase
    public void removeConnections(int i7) {
        this.cachedDatabase.removeConnections(i7);
        if (isNoNeedUpdateToRealDB(i7)) {
            return;
        }
        this.realDatabase.removeConnections(i7);
    }

    @Override // com.liulishuo.filedownloader.database.FileDownloadDatabase
    public void update(FileDownloadModel fileDownloadModel) {
        this.cachedDatabase.update(fileDownloadModel);
        if (isNoNeedUpdateToRealDB(fileDownloadModel.getId())) {
            return;
        }
        this.realDatabase.update(fileDownloadModel);
    }

    @Override // com.liulishuo.filedownloader.database.FileDownloadDatabase
    public void updateCompleted(int i7, long j7) {
        this.cachedDatabase.updateCompleted(i7, j7);
        if (isNoNeedUpdateToRealDB(i7)) {
            this.handler.removeMessages(i7);
            if (this.handlingId.get() == i7) {
                this.parkThread = Thread.currentThread();
                this.handler.sendEmptyMessage(0);
                LockSupport.park();
                this.realDatabase.updateCompleted(i7, j7);
            }
        } else {
            this.realDatabase.updateCompleted(i7, j7);
        }
        this.freeToDBIdList.remove(Integer.valueOf(i7));
    }

    @Override // com.liulishuo.filedownloader.database.FileDownloadDatabase
    public void updateConnected(int i7, long j7, String str, String str2) {
        this.cachedDatabase.updateConnected(i7, j7, str, str2);
        if (isNoNeedUpdateToRealDB(i7)) {
            return;
        }
        this.realDatabase.updateConnected(i7, j7, str, str2);
    }

    @Override // com.liulishuo.filedownloader.database.FileDownloadDatabase
    public void updateConnectionCount(int i7, int i8) {
        this.cachedDatabase.updateConnectionCount(i7, i8);
        if (isNoNeedUpdateToRealDB(i7)) {
            return;
        }
        this.realDatabase.updateConnectionCount(i7, i8);
    }

    @Override // com.liulishuo.filedownloader.database.FileDownloadDatabase
    public void updateConnectionModel(int i7, int i8, long j7) {
        this.cachedDatabase.updateConnectionModel(i7, i8, j7);
        if (isNoNeedUpdateToRealDB(i7)) {
            return;
        }
        this.realDatabase.updateConnectionModel(i7, i8, j7);
    }

    @Override // com.liulishuo.filedownloader.database.FileDownloadDatabase
    public void updateError(int i7, Throwable th, long j7) {
        this.cachedDatabase.updateError(i7, th, j7);
        if (isNoNeedUpdateToRealDB(i7)) {
            ensureCacheToDB(i7);
        }
        this.realDatabase.updateError(i7, th, j7);
        this.freeToDBIdList.remove(Integer.valueOf(i7));
    }

    @Override // com.liulishuo.filedownloader.database.FileDownloadDatabase
    public void updateOldEtagOverdue(int i7, String str, long j7, long j8, int i8) {
        this.cachedDatabase.updateOldEtagOverdue(i7, str, j7, j8, i8);
        if (isNoNeedUpdateToRealDB(i7)) {
            return;
        }
        this.realDatabase.updateOldEtagOverdue(i7, str, j7, j8, i8);
    }

    @Override // com.liulishuo.filedownloader.database.FileDownloadDatabase
    public void updatePause(int i7, long j7) {
        this.cachedDatabase.updatePause(i7, j7);
        if (isNoNeedUpdateToRealDB(i7)) {
            ensureCacheToDB(i7);
        }
        this.realDatabase.updatePause(i7, j7);
        this.freeToDBIdList.remove(Integer.valueOf(i7));
    }

    @Override // com.liulishuo.filedownloader.database.FileDownloadDatabase
    public void updatePending(int i7) {
        this.cachedDatabase.updatePending(i7);
        if (isNoNeedUpdateToRealDB(i7)) {
            return;
        }
        this.realDatabase.updatePending(i7);
    }

    @Override // com.liulishuo.filedownloader.database.FileDownloadDatabase
    public void updateProgress(int i7, long j7) {
        this.cachedDatabase.updateProgress(i7, j7);
        if (isNoNeedUpdateToRealDB(i7)) {
            return;
        }
        this.realDatabase.updateProgress(i7, j7);
    }

    @Override // com.liulishuo.filedownloader.database.FileDownloadDatabase
    public void updateRetry(int i7, Throwable th) {
        this.cachedDatabase.updateRetry(i7, th);
        if (isNoNeedUpdateToRealDB(i7)) {
            return;
        }
        this.realDatabase.updateRetry(i7, th);
    }
}
