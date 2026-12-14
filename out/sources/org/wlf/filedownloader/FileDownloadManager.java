package org.wlf.filedownloader;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.wlf.filedownloader.base.Control;
import org.wlf.filedownloader.base.WLFLog;
import org.wlf.filedownloader.file_delete.DownloadDeleteManager;
import org.wlf.filedownloader.file_download.DownloadTaskManager;
import org.wlf.filedownloader.file_download.base.OnStopFileDownloadTaskListener;
import org.wlf.filedownloader.file_move.DownloadMoveManager;
import org.wlf.filedownloader.file_rename.DownloadRenameManager;
import org.wlf.filedownloader.listener.OnDeleteDownloadFileListener;
import org.wlf.filedownloader.listener.OnDeleteDownloadFilesListener;
import org.wlf.filedownloader.listener.OnDetectBigUrlFileListener;
import org.wlf.filedownloader.listener.OnDetectUrlFileListener;
import org.wlf.filedownloader.listener.OnDownloadFileChangeListener;
import org.wlf.filedownloader.listener.OnFileDownloadStatusListener;
import org.wlf.filedownloader.listener.OnMoveDownloadFileListener;
import org.wlf.filedownloader.listener.OnMoveDownloadFilesListener;
import org.wlf.filedownloader.listener.OnRenameDownloadFileListener;
import org.wlf.filedownloader.util.CollectionUtil;
import org.wlf.filedownloader.util.DownloadFileUtil;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public final class FileDownloadManager {
    private static final String TAG = "FileDownloadManager";

    @Nullable
    private static FileDownloadManager sInstance;
    private FileDownloadConfiguration mConfiguration;
    private DownloadDeleteManager mDownloadDeleteManager;
    private DownloadCacher mDownloadFileCacher;
    private DownloadMoveManager mDownloadMoveManager;
    private DownloadRenameManager mDownloadRenameManager;
    private DownloadTaskManager mDownloadTaskManager;

    @NonNull
    private Object mInitLock = new Object();

    private FileDownloadManager(@NonNull Context context) {
        this.mDownloadFileCacher = new DownloadCacher(context.getApplicationContext());
        checkAndRecoveryExceptionStatus(getDownloadFiles());
    }

    private void checkAndRecoveryExceptionStatus(@NonNull List<DownloadFileInfo> list) {
        WLFLog.i(TAG, "checkAndRecoveryExceptionStatus 异常恢复检查！");
        if (CollectionUtil.isEmpty(list)) {
            return;
        }
        for (DownloadFileInfo downloadFileInfo : list) {
            if (DownloadFileUtil.isLegal(downloadFileInfo)) {
                String url = downloadFileInfo.getUrl();
                if (!isInit() || !getDownloadTaskManager().isDownloading(url)) {
                    DownloadFileUtil.recoveryExceptionStatus(this.mDownloadFileCacher, downloadFileInfo);
                }
            }
        }
    }

    private void checkInit() {
        if (isInit()) {
            return;
        }
        throw new IllegalStateException("Please init the file-downloader by using " + FileDownloader.class.getSimpleName() + ".init(FileDownloadConfiguration) or " + FileDownloadManager.class.getSimpleName() + ".init(FileDownloadConfiguration) if the version is below 0.2.0 !");
    }

    private DownloadDeleteManager getDownloadDeleteManager() {
        checkInit();
        if (this.mDownloadDeleteManager == null) {
            this.mDownloadDeleteManager = new DownloadDeleteManager(this.mConfiguration.getFileOperationEngine(), this.mDownloadFileCacher, getDownloadTaskManager());
        }
        return this.mDownloadDeleteManager;
    }

    private DownloadMoveManager getDownloadMoveManager() {
        checkInit();
        if (this.mDownloadMoveManager == null) {
            this.mDownloadMoveManager = new DownloadMoveManager(this.mConfiguration.getFileOperationEngine(), this.mDownloadFileCacher, getDownloadTaskManager());
        }
        return this.mDownloadMoveManager;
    }

    private DownloadRenameManager getDownloadRenameManager() {
        checkInit();
        if (this.mDownloadRenameManager == null) {
            this.mDownloadRenameManager = new DownloadRenameManager(this.mConfiguration.getFileOperationEngine(), this.mDownloadFileCacher, getDownloadTaskManager());
        }
        return this.mDownloadRenameManager;
    }

    private DownloadTaskManager getDownloadTaskManager() {
        checkInit();
        if (this.mDownloadTaskManager == null) {
            this.mDownloadTaskManager = new DownloadTaskManager(this.mConfiguration, this.mDownloadFileCacher);
        }
        return this.mDownloadTaskManager;
    }

    static FileDownloadConfiguration getFileDownloadConfiguration() {
        FileDownloadManager fileDownloadManager = sInstance;
        if (fileDownloadManager == null) {
            return null;
        }
        synchronized (fileDownloadManager.mInitLock) {
            try {
                FileDownloadManager fileDownloadManager2 = sInstance;
                if (fileDownloadManager2 == null) {
                    return null;
                }
                return fileDownloadManager2.mConfiguration;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NotNull
    public static FileDownloadManager getInstance(@NonNull Context context) {
        if (sInstance == null) {
            synchronized (FileDownloadManager.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new FileDownloadManager(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sInstance;
    }

    public void createAndStart(@NonNull String str, @NonNull String str2, String str3) {
        getDownloadTaskManager().createAndStart(str, str2, str3, null);
    }

    public void delete(String str, boolean z6, OnDeleteDownloadFileListener onDeleteDownloadFileListener) {
        getDownloadDeleteManager().delete(str, z6, onDeleteDownloadFileListener);
    }

    @Deprecated
    public void detect(String str, OnDetectUrlFileListener onDetectUrlFileListener) {
        getDownloadTaskManager().detect(str, onDetectUrlFileListener, (DownloadConfiguration) null);
    }

    public String getDownloadDir() {
        checkInit();
        return this.mConfiguration.getFileDownloadDir();
    }

    @Nullable
    public DownloadFileInfo getDownloadFile(@NonNull String str) {
        return this.mDownloadFileCacher.getDownloadFile(str);
    }

    @Nullable
    public DownloadFileInfo getDownloadFileBySavePath(@NonNull String str) {
        return this.mDownloadFileCacher.getDownloadFileBySavePath(str, false);
    }

    @Nullable
    public DownloadFileInfo getDownloadFileByTempPath(@NonNull String str) {
        return this.mDownloadFileCacher.getDownloadFileBySavePath(str, true);
    }

    @Nullable
    @Deprecated
    public DownloadFileInfo getDownloadFileByUrl(@NonNull String str) {
        return this.mDownloadFileCacher.getDownloadFile(str);
    }

    @NonNull
    public List<DownloadFileInfo> getDownloadFiles() {
        return this.mDownloadFileCacher.getDownloadFiles();
    }

    public void init(FileDownloadConfiguration fileDownloadConfiguration) {
        synchronized (this.mInitLock) {
            this.mConfiguration = fileDownloadConfiguration;
        }
    }

    public boolean isInit() {
        boolean z6;
        synchronized (this.mInitLock) {
            z6 = this.mConfiguration != null;
        }
        return z6;
    }

    public void move(String str, String str2, OnMoveDownloadFileListener onMoveDownloadFileListener) {
        getDownloadMoveManager().move(str, str2, onMoveDownloadFileListener);
    }

    public void pause(String str) {
        getDownloadTaskManager().pause(str, (OnStopFileDownloadTaskListener) null);
    }

    public void pauseAll() {
        getDownloadTaskManager().pauseAll(null);
    }

    public void reStart(@NonNull String str) {
        getDownloadTaskManager().reStart(str, (DownloadConfiguration) null);
    }

    void registerDownloadFileChangeListener(OnDownloadFileChangeListener onDownloadFileChangeListener, DownloadFileChangeConfiguration downloadFileChangeConfiguration) {
        this.mDownloadFileCacher.registerDownloadFileChangeListener(onDownloadFileChangeListener, downloadFileChangeConfiguration);
    }

    public void registerDownloadStatusListener(OnFileDownloadStatusListener onFileDownloadStatusListener) {
        registerDownloadStatusListener(onFileDownloadStatusListener, null);
    }

    public void release() {
        getDownloadTaskManager().release(new DownloadTaskManager.OnReleaseListener() { // from class: org.wlf.filedownloader.FileDownloadManager.1
            @Override // org.wlf.filedownloader.file_download.DownloadTaskManager.OnReleaseListener
            public void onReleased() {
                synchronized (FileDownloadManager.this.mInitLock) {
                    try {
                        if (FileDownloadManager.this.mConfiguration != null) {
                            FileDownloadManager.this.mConfiguration.getFileDetectEngine().shutdown();
                            FileDownloadManager.this.mConfiguration.getFileDownloadEngine().shutdown();
                            FileDownloadManager.this.mConfiguration.getFileOperationEngine().shutdown();
                        }
                        FileDownloadManager.this.mDownloadFileCacher.release();
                        FileDownloadManager unused = FileDownloadManager.sInstance = null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
    }

    public void rename(String str, String str2, boolean z6, OnRenameDownloadFileListener onRenameDownloadFileListener) {
        getDownloadRenameManager().rename(str, str2, z6, onRenameDownloadFileListener);
    }

    public void start(@NonNull String str) {
        getDownloadTaskManager().start(str, (DownloadConfiguration) null);
    }

    void unregisterDownloadFileChangeListener(OnDownloadFileChangeListener onDownloadFileChangeListener) {
        this.mDownloadFileCacher.unregisterDownloadFileChangeListener(onDownloadFileChangeListener);
    }

    public void unregisterDownloadStatusListener(OnFileDownloadStatusListener onFileDownloadStatusListener) {
        getDownloadTaskManager().unregisterDownloadStatusListener(onFileDownloadStatusListener);
    }

    @Deprecated
    public void createAndStart(@NonNull String str, @NonNull String str2, String str3, OnFileDownloadStatusListener onFileDownloadStatusListener) {
        DownloadStatusConfiguration.Builder builder = new DownloadStatusConfiguration.Builder();
        builder.addListenUrl(str);
        builder.configAutoRelease(true);
        registerDownloadStatusListener(onFileDownloadStatusListener, builder.build());
        createAndStart(str, str2, str3);
    }

    public Control delete(List<String> list, boolean z6, OnDeleteDownloadFilesListener onDeleteDownloadFilesListener) {
        return getDownloadDeleteManager().delete(list, z6, onDeleteDownloadFilesListener);
    }

    public void detect(String str, OnDetectBigUrlFileListener onDetectBigUrlFileListener) {
        detect(str, onDetectBigUrlFileListener, null);
    }

    @Nullable
    @Deprecated
    public DownloadFileInfo getDownloadFileBySavePath(@NonNull String str, boolean z6) {
        return this.mDownloadFileCacher.getDownloadFileBySavePath(str, z6);
    }

    public Control move(List<String> list, String str, OnMoveDownloadFilesListener onMoveDownloadFilesListener) {
        return getDownloadMoveManager().move(list, str, onMoveDownloadFilesListener);
    }

    public void pause(String str, OnStopFileDownloadTaskListener onStopFileDownloadTaskListener) {
        getDownloadTaskManager().pause(str, onStopFileDownloadTaskListener);
    }

    @Deprecated
    public void reStart(@NonNull String str, OnFileDownloadStatusListener onFileDownloadStatusListener) {
        DownloadStatusConfiguration.Builder builder = new DownloadStatusConfiguration.Builder();
        builder.addListenUrl(str);
        builder.configAutoRelease(true);
        registerDownloadStatusListener(onFileDownloadStatusListener, builder.build());
        reStart(str);
    }

    void registerDownloadStatusListener(OnFileDownloadStatusListener onFileDownloadStatusListener, DownloadStatusConfiguration downloadStatusConfiguration) {
        getDownloadTaskManager().registerDownloadStatusListener(onFileDownloadStatusListener, downloadStatusConfiguration);
    }

    public void start(@NonNull String str, @NonNull String str2) {
        getDownloadTaskManager().start(str, str2, null);
    }

    void detect(String str, OnDetectBigUrlFileListener onDetectBigUrlFileListener, DownloadConfiguration downloadConfiguration) {
        getDownloadTaskManager().detect(str, onDetectBigUrlFileListener, downloadConfiguration);
    }

    public void pause(@NonNull List<String> list) {
        getDownloadTaskManager().pause(list, (OnStopFileDownloadTaskListener) null);
    }

    @Deprecated
    public void start(@NonNull String str, OnFileDownloadStatusListener onFileDownloadStatusListener) {
        DownloadStatusConfiguration.Builder builder = new DownloadStatusConfiguration.Builder();
        builder.addListenUrl(str);
        builder.configAutoRelease(true);
        registerDownloadStatusListener(onFileDownloadStatusListener, builder.build());
        start(str);
    }

    void createAndStart(@NonNull String str, @NonNull String str2, String str3, DownloadConfiguration downloadConfiguration) {
        getDownloadTaskManager().createAndStart(str, str2, str3, downloadConfiguration);
    }

    public void reStart(@NonNull List<String> list) {
        getDownloadTaskManager().reStart(list, (DownloadConfiguration) null);
    }

    @Deprecated
    public void reStart(@NonNull List<String> list, OnFileDownloadStatusListener onFileDownloadStatusListener) {
        DownloadStatusConfiguration.Builder builder = new DownloadStatusConfiguration.Builder();
        builder.addListenUrls(list);
        builder.configAutoRelease(true);
        registerDownloadStatusListener(onFileDownloadStatusListener, builder.build());
        reStart(list);
    }

    public void start(@NonNull List<String> list) {
        getDownloadTaskManager().start(list, (DownloadConfiguration) null);
    }

    @Deprecated
    public void start(@NonNull List<String> list, OnFileDownloadStatusListener onFileDownloadStatusListener) {
        DownloadStatusConfiguration.Builder builder = new DownloadStatusConfiguration.Builder();
        builder.addListenUrls(list);
        builder.configAutoRelease(true);
        registerDownloadStatusListener(onFileDownloadStatusListener, builder.build());
        start(list);
    }

    void reStart(@NonNull String str, DownloadConfiguration downloadConfiguration) {
        getDownloadTaskManager().reStart(str, downloadConfiguration);
    }

    void reStart(@NonNull List<String> list, DownloadConfiguration downloadConfiguration) {
        getDownloadTaskManager().reStart(list, downloadConfiguration);
    }

    void start(@NonNull String str, DownloadConfiguration downloadConfiguration) {
        getDownloadTaskManager().start(str, downloadConfiguration);
    }

    void start(@NonNull List<String> list, DownloadConfiguration downloadConfiguration) {
        getDownloadTaskManager().start(list, downloadConfiguration);
    }
}
