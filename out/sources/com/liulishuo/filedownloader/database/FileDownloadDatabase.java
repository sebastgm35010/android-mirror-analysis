package com.liulishuo.filedownloader.database;

import com.liulishuo.filedownloader.model.ConnectionModel;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface FileDownloadDatabase {

    public interface Maintainer extends Iterable<FileDownloadModel> {
        void changeFileDownloadModelId(int i7, FileDownloadModel fileDownloadModel);

        void onFinishMaintain();

        void onRefreshedValidData(FileDownloadModel fileDownloadModel);

        void onRemovedInvalidData(FileDownloadModel fileDownloadModel);
    }

    void clear();

    FileDownloadModel find(int i7);

    List<ConnectionModel> findConnectionModel(int i7);

    void insert(FileDownloadModel fileDownloadModel);

    void insertConnectionModel(ConnectionModel connectionModel);

    Maintainer maintainer();

    void onTaskStart(int i7);

    boolean remove(int i7);

    void removeConnections(int i7);

    void update(FileDownloadModel fileDownloadModel);

    void updateCompleted(int i7, long j7);

    void updateConnected(int i7, long j7, String str, String str2);

    void updateConnectionCount(int i7, int i8);

    void updateConnectionModel(int i7, int i8, long j7);

    void updateError(int i7, Throwable th, long j7);

    void updateOldEtagOverdue(int i7, String str, long j7, long j8, int i8);

    void updatePause(int i7, long j7);

    void updatePending(int i7);

    void updateProgress(int i7, long j7);

    void updateRetry(int i7, Throwable th);
}
