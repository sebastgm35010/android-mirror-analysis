package org.wlf.filedownloader;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import org.wlf.filedownloader.base.Control;
import org.wlf.filedownloader.file_download.base.OnStopFileDownloadTaskListener;
import org.wlf.filedownloader.listener.OnDeleteDownloadFileListener;
import org.wlf.filedownloader.listener.OnDeleteDownloadFilesListener;
import org.wlf.filedownloader.listener.OnDetectBigUrlFileListener;
import org.wlf.filedownloader.listener.OnDetectUrlFileListener;
import org.wlf.filedownloader.listener.OnDownloadFileChangeListener;
import org.wlf.filedownloader.listener.OnFileDownloadStatusListener;
import org.wlf.filedownloader.listener.OnMoveDownloadFileListener;
import org.wlf.filedownloader.listener.OnMoveDownloadFilesListener;
import org.wlf.filedownloader.listener.OnRenameDownloadFileListener;
import org.wlf.filedownloader.util.DownloadFileUtil;

/* JADX INFO: loaded from: classes8.dex */
public final class FileDownloader {
    public static void continueAll(boolean z6) {
        continueAll(z6, null);
    }

    public static void createAndStart(@NonNull String str, @NonNull String str2, String str3) {
        getFileDownloadManager().createAndStart(str, str2, str3);
    }

    public static void delete(String str, boolean z6, OnDeleteDownloadFileListener onDeleteDownloadFileListener) {
        getFileDownloadManager().delete(str, z6, onDeleteDownloadFileListener);
    }

    @Deprecated
    public static void detect(String str, OnDetectUrlFileListener onDetectUrlFileListener) {
        getFileDownloadManager().detect(str, onDetectUrlFileListener);
    }

    public static String getDownloadDir() {
        return getFileDownloadManager().getDownloadDir();
    }

    @Nullable
    public static DownloadFileInfo getDownloadFile(@NonNull String str) {
        return getFileDownloadManager().getDownloadFile(str);
    }

    @Nullable
    public static DownloadFileInfo getDownloadFileBySavePath(@NonNull String str) {
        return getFileDownloadManager().getDownloadFileBySavePath(str);
    }

    @Nullable
    public static DownloadFileInfo getDownloadFileByTempPath(@NonNull String str) {
        return getFileDownloadManager().getDownloadFileByTempPath(str);
    }

    public static List<DownloadFileInfo> getDownloadFiles() {
        return getFileDownloadManager().getDownloadFiles();
    }

    @Nullable
    public static FileDownloadConfiguration getFileDownloadConfiguration() {
        return FileDownloadManager.getFileDownloadConfiguration();
    }

    private static FileDownloadManager getFileDownloadManager() {
        if (FileDownloadManager.getFileDownloadConfiguration() != null) {
            return FileDownloadManager.getInstance(FileDownloadManager.getFileDownloadConfiguration().getContext());
        }
        throw new IllegalStateException("Please init the file-downloader by using " + FileDownloader.class.getSimpleName() + ".init(FileDownloadConfiguration) !");
    }

    public static void init(@Nullable FileDownloadConfiguration fileDownloadConfiguration) {
        if (fileDownloadConfiguration == null) {
            return;
        }
        FileDownloadManager.getInstance(fileDownloadConfiguration.getContext()).init(fileDownloadConfiguration);
    }

    public static boolean isInit() {
        if (FileDownloadManager.getFileDownloadConfiguration() == null) {
            return false;
        }
        return getFileDownloadManager().isInit();
    }

    public static void move(String str, String str2, OnMoveDownloadFileListener onMoveDownloadFileListener) {
        getFileDownloadManager().move(str, str2, onMoveDownloadFileListener);
    }

    public static void pause(String str) {
        getFileDownloadManager().pause(str);
    }

    public static void pauseAll() {
        getFileDownloadManager().pauseAll();
    }

    public static void reStart(@NonNull String str) {
        getFileDownloadManager().reStart(str);
    }

    public static void registerDownloadFileChangeListener(OnDownloadFileChangeListener onDownloadFileChangeListener) {
        getFileDownloadManager().registerDownloadFileChangeListener(onDownloadFileChangeListener, null);
    }

    public static void registerDownloadStatusListener(OnFileDownloadStatusListener onFileDownloadStatusListener) {
        getFileDownloadManager().registerDownloadStatusListener(onFileDownloadStatusListener);
    }

    public static void release() {
        if (FileDownloadManager.getFileDownloadConfiguration() == null || !isInit()) {
            return;
        }
        getFileDownloadManager().release();
    }

    public static void rename(String str, String str2, boolean z6, OnRenameDownloadFileListener onRenameDownloadFileListener) {
        getFileDownloadManager().rename(str, str2, z6, onRenameDownloadFileListener);
    }

    public static void start(@NonNull String str) {
        getFileDownloadManager().start(str);
    }

    public static void unregisterDownloadFileChangeListener(OnDownloadFileChangeListener onDownloadFileChangeListener) {
        getFileDownloadManager().unregisterDownloadFileChangeListener(onDownloadFileChangeListener);
    }

    public static void unregisterDownloadStatusListener(OnFileDownloadStatusListener onFileDownloadStatusListener) {
        getFileDownloadManager().unregisterDownloadStatusListener(onFileDownloadStatusListener);
    }

    public static void continueAll(boolean z6, DownloadConfiguration downloadConfiguration) {
        ArrayList arrayList = new ArrayList();
        List<DownloadFileInfo> downloadFiles = getDownloadFiles();
        if (downloadFiles != null) {
            for (DownloadFileInfo downloadFileInfo : downloadFiles) {
                if (DownloadFileUtil.isLegal(downloadFileInfo) && !downloadFileInfo.getFilePath().contains("ota") && downloadFileInfo.getStatus() != 5) {
                    if (z6) {
                        arrayList.add(downloadFileInfo.getUrl());
                    } else if (downloadFileInfo.getStatus() != 7) {
                        arrayList.add(downloadFileInfo.getUrl());
                    }
                }
            }
        }
        start(arrayList, downloadConfiguration);
    }

    public static void createAndStart(@NonNull String str, @NonNull String str2, String str3, @Nullable DownloadConfiguration downloadConfiguration) {
        if (downloadConfiguration != null) {
            downloadConfiguration.initNullKeyForUrl(str);
        }
        getFileDownloadManager().createAndStart(str, str2, str3, downloadConfiguration);
    }

    public static Control delete(List<String> list, boolean z6, OnDeleteDownloadFilesListener onDeleteDownloadFilesListener) {
        return getFileDownloadManager().delete(list, z6, onDeleteDownloadFilesListener);
    }

    public static void detect(String str, OnDetectBigUrlFileListener onDetectBigUrlFileListener) {
        getFileDownloadManager().detect(str, onDetectBigUrlFileListener);
    }

    public static Control move(List<String> list, String str, OnMoveDownloadFilesListener onMoveDownloadFilesListener) {
        return getFileDownloadManager().move(list, str, onMoveDownloadFilesListener);
    }

    public static void pause(String str, OnStopFileDownloadTaskListener onStopFileDownloadTaskListener) {
        getFileDownloadManager().pause(str, onStopFileDownloadTaskListener);
    }

    public static void reStart(@NonNull String str, @Nullable DownloadConfiguration downloadConfiguration) {
        if (downloadConfiguration != null) {
            downloadConfiguration.initNullKeyForUrl(str);
        }
        getFileDownloadManager().reStart(str, downloadConfiguration);
    }

    public static void registerDownloadFileChangeListener(OnDownloadFileChangeListener onDownloadFileChangeListener, DownloadFileChangeConfiguration downloadFileChangeConfiguration) {
        getFileDownloadManager().registerDownloadFileChangeListener(onDownloadFileChangeListener, downloadFileChangeConfiguration);
    }

    public static void registerDownloadStatusListener(OnFileDownloadStatusListener onFileDownloadStatusListener, DownloadStatusConfiguration downloadStatusConfiguration) {
        getFileDownloadManager().registerDownloadStatusListener(onFileDownloadStatusListener, downloadStatusConfiguration);
    }

    public static void start(@NonNull String str, @NonNull String str2) {
        getFileDownloadManager().start(str, str2);
    }

    public static void detect(String str, OnDetectBigUrlFileListener onDetectBigUrlFileListener, @Nullable DownloadConfiguration downloadConfiguration) {
        if (downloadConfiguration != null) {
            downloadConfiguration.initNullKeyForUrl(str);
        }
        getFileDownloadManager().detect(str, onDetectBigUrlFileListener, downloadConfiguration);
    }

    public static void pause(@NonNull List<String> list) {
        getFileDownloadManager().pause(list);
    }

    public static void start(@NonNull String str, @Nullable DownloadConfiguration downloadConfiguration) {
        if (downloadConfiguration != null) {
            downloadConfiguration.initNullKeyForUrl(str);
        }
        getFileDownloadManager().start(str, downloadConfiguration);
    }

    public static void reStart(@NonNull List<String> list) {
        getFileDownloadManager().reStart(list);
    }

    public static void start(@NonNull List<String> list) {
        getFileDownloadManager().start(list);
    }

    public void reStart(@NonNull List<String> list, @Nullable DownloadConfiguration downloadConfiguration) {
        if (downloadConfiguration != null) {
            downloadConfiguration.initNullKeyForUrls(list);
        }
        getFileDownloadManager().reStart(list, downloadConfiguration);
    }

    public static void start(@NonNull List<String> list, @Nullable DownloadConfiguration downloadConfiguration) {
        if (downloadConfiguration != null) {
            downloadConfiguration.initNullKeyForUrls(list);
        }
        getFileDownloadManager().start(list, downloadConfiguration);
    }
}
