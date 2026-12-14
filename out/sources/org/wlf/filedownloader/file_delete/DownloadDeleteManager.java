package org.wlf.filedownloader.file_delete;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;
import java.util.concurrent.ExecutorService;
import org.wlf.filedownloader.DownloadFileInfo;
import org.wlf.filedownloader.base.Control;
import org.wlf.filedownloader.base.WLFLog;
import org.wlf.filedownloader.file_download.base.OnStopFileDownloadTaskListener;
import org.wlf.filedownloader.file_download.base.Pauseable;
import org.wlf.filedownloader.listener.OnDeleteDownloadFileListener;
import org.wlf.filedownloader.listener.OnDeleteDownloadFilesListener;

/* JADX INFO: loaded from: classes8.dex */
public class DownloadDeleteManager {
    private static final String TAG = "DownloadDeleteManager";
    private DeleteControl mDeleteControl;
    private DownloadFileDeleter mDownloadFileDeleter;
    private Pauseable mDownloadTaskPauseable;
    private ExecutorService mTaskEngine;

    private class DeleteControl implements Control {
        private DeleteDownloadFilesTask mDeleteDownloadFilesTask;

        @Override // org.wlf.filedownloader.base.Control
        public boolean isStopped() {
            DeleteDownloadFilesTask deleteDownloadFilesTask = this.mDeleteDownloadFilesTask;
            if (deleteDownloadFilesTask == null) {
                return true;
            }
            return deleteDownloadFilesTask.isStopped();
        }

        @Override // org.wlf.filedownloader.base.Control
        public void stop() {
            DeleteDownloadFilesTask deleteDownloadFilesTask = this.mDeleteDownloadFilesTask;
            if (deleteDownloadFilesTask != null) {
                deleteDownloadFilesTask.stop();
            }
        }

        private DeleteControl(DeleteDownloadFilesTask deleteDownloadFilesTask) {
            this.mDeleteDownloadFilesTask = deleteDownloadFilesTask;
        }
    }

    public DownloadDeleteManager(ExecutorService executorService, DownloadFileDeleter downloadFileDeleter, Pauseable pauseable) {
        this.mTaskEngine = executorService;
        this.mDownloadFileDeleter = downloadFileDeleter;
        this.mDownloadTaskPauseable = pauseable;
    }

    private void addAndRunTask(@NonNull Runnable runnable) {
        this.mTaskEngine.execute(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public DownloadFileInfo getDownloadFile(String str) {
        return this.mDownloadFileDeleter.getDownloadFile(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyDeleteDownloadFileFailed(DownloadFileInfo downloadFileInfo, OnDeleteDownloadFileListener.DeleteDownloadFileFailReason deleteDownloadFileFailReason, OnDeleteDownloadFileListener onDeleteDownloadFileListener) {
        OnDeleteDownloadFileListener.MainThreadHelper.onDeleteDownloadFileFailed(downloadFileInfo, deleteDownloadFileFailReason, onDeleteDownloadFileListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void singleDeleteInternal(String str, boolean z6, OnDeleteDownloadFileListener onDeleteDownloadFileListener) {
        DeleteDownloadFileTask deleteDownloadFileTask = new DeleteDownloadFileTask(str, z6, this.mDownloadFileDeleter);
        deleteDownloadFileTask.setOnDeleteDownloadFileListener(onDeleteDownloadFileListener);
        addAndRunTask(deleteDownloadFileTask);
    }

    public void delete(final String str, final boolean z6, final OnDeleteDownloadFileListener onDeleteDownloadFileListener) {
        if (this.mDownloadTaskPauseable.isDownloading(str)) {
            String str2 = TAG;
            WLFLog.d(str2, str2 + ".delete 需要先暂停下载任务后删除,url:" + str);
            this.mDownloadTaskPauseable.pause(str, new OnStopFileDownloadTaskListener() { // from class: org.wlf.filedownloader.file_delete.DownloadDeleteManager.1
                @Override // org.wlf.filedownloader.file_download.base.OnStopFileDownloadTaskListener
                public void onStopFileDownloadTaskFailed(String str3, @Nullable OnStopFileDownloadTaskListener.StopDownloadFileTaskFailReason stopDownloadFileTaskFailReason) {
                    if (stopDownloadFileTaskFailReason != null && OnStopFileDownloadTaskListener.StopDownloadFileTaskFailReason.TYPE_TASK_HAS_BEEN_STOPPED.equals(stopDownloadFileTaskFailReason.getType())) {
                        DownloadDeleteManager.this.singleDeleteInternal(str, z6, onDeleteDownloadFileListener);
                        return;
                    }
                    WLFLog.d(DownloadDeleteManager.TAG, DownloadDeleteManager.TAG + ".delete 暂停下载任务失败，无法删除，url:" + str);
                    DownloadDeleteManager downloadDeleteManager = DownloadDeleteManager.this;
                    downloadDeleteManager.notifyDeleteDownloadFileFailed(downloadDeleteManager.getDownloadFile(str), new OnDeleteDownloadFileListener.OnDeleteDownloadFileFailReason(str, stopDownloadFileTaskFailReason), onDeleteDownloadFileListener);
                }

                @Override // org.wlf.filedownloader.file_download.base.OnStopFileDownloadTaskListener
                public void onStopFileDownloadTaskSucceed(String str3) {
                    WLFLog.d(DownloadDeleteManager.TAG, DownloadDeleteManager.TAG + ".delete 暂停下载任务成功，开始删除，url:" + str);
                    DownloadDeleteManager.this.singleDeleteInternal(str, z6, onDeleteDownloadFileListener);
                }
            });
            return;
        }
        String str3 = TAG;
        WLFLog.d(str3, str3 + ".delete 下载任务已经暂停，可以直接删除，url:" + str);
        singleDeleteInternal(str, z6, onDeleteDownloadFileListener);
    }

    public Control delete(List<String> list, boolean z6, OnDeleteDownloadFilesListener onDeleteDownloadFilesListener) {
        DeleteControl deleteControl = this.mDeleteControl;
        if (deleteControl != null && !deleteControl.isStopped()) {
            return this.mDeleteControl;
        }
        DeleteDownloadFilesTask deleteDownloadFilesTask = new DeleteDownloadFilesTask(list, z6, this.mTaskEngine, this.mDownloadFileDeleter, this.mDownloadTaskPauseable);
        deleteDownloadFilesTask.setOnDeleteDownloadFilesListener(onDeleteDownloadFilesListener);
        addAndRunTask(deleteDownloadFilesTask);
        DeleteControl deleteControl2 = new DeleteControl(deleteDownloadFilesTask);
        this.mDeleteControl = deleteControl2;
        return deleteControl2;
    }
}
