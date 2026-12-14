package org.wlf.filedownloader;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.wlf.filedownloader.base.WLFLog;
import org.wlf.filedownloader.db.ContentDbDao;
import org.wlf.filedownloader.file_delete.DownloadFileDeleter;
import org.wlf.filedownloader.file_download.DetectUrlFileInfo;
import org.wlf.filedownloader.file_download.base.DownloadRecorder;
import org.wlf.filedownloader.file_download.db_recorder.DownloadFileDbHelper;
import org.wlf.filedownloader.file_move.DownloadFileMover;
import org.wlf.filedownloader.file_rename.DownloadFileRenamer;
import org.wlf.filedownloader.listener.OnDownloadFileChangeListener;
import org.wlf.filedownloader.util.CollectionUtil;
import org.wlf.filedownloader.util.ContentValuesUtil;
import org.wlf.filedownloader.util.DownloadFileUtil;
import org.wlf.filedownloader.util.MapUtil;
import org.wlf.filedownloader.util.UrlUtil;
import org.wlf.filedownloader.util.WLF_FileUtil;

/* JADX INFO: loaded from: classes8.dex */
public class DownloadCacher implements DownloadRecorder, DownloadFileMover, DownloadFileDeleter, DownloadFileRenamer {
    private static final String TAG = "DownloadCacher";
    private DownloadFileDbHelper mDownloadFileDbHelper;

    @NonNull
    private Map<String, DownloadFileInfo> mDownloadFileInfoMap = new ConcurrentHashMap();

    @NonNull
    private Object mModifyLock = new Object();
    private DownloadFileChangeObserver mDownloadFileChangeObserver = new DownloadFileChangeObserver();

    DownloadCacher(Context context) {
        this.mDownloadFileDbHelper = new DownloadFileDbHelper(context);
        initDownloadFileInfoMapFromDb();
    }

    private boolean addDownloadFile(@NonNull DownloadFileInfo downloadFileInfo) {
        ContentDbDao contentDbDao;
        OnDownloadFileChangeListener.Type type;
        int i7;
        if (!DownloadFileUtil.isLegal(downloadFileInfo) || (contentDbDao = this.mDownloadFileDbHelper.getContentDbDao(DownloadFileInfo.Table.TABLE_NAME_OF_DOWNLOAD_FILE)) == null) {
            return false;
        }
        ContentValues contentValues = downloadFileInfo.getContentValues();
        if (ContentValuesUtil.isEmpty(contentValues)) {
            return false;
        }
        String url = downloadFileInfo.getUrl();
        DownloadFileInfo downloadFile = getDownloadFile(url);
        if (downloadFile == null) {
            downloadFile = getDownloadFileBySavePath(downloadFileInfo.getFileDir() + File.separator + downloadFileInfo.getFileName(), false);
        }
        if (!DownloadFileUtil.isLegal(downloadFile) || downloadFile == downloadFileInfo) {
            synchronized (this.mModifyLock) {
                try {
                    long jInsert = contentDbDao.insert(contentValues);
                    if (jInsert == -1) {
                        return false;
                    }
                    downloadFileInfo.setId(new Integer((int) jInsert));
                    this.mDownloadFileInfoMap.put(url, downloadFileInfo);
                    notifyDownloadFileCreated(downloadFileInfo);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        OnDownloadFileChangeListener.Type type2 = OnDownloadFileChangeListener.Type.OTHER;
        if (downloadFile.getStatus() != downloadFileInfo.getStatus()) {
            type = OnDownloadFileChangeListener.Type.DOWNLOAD_STATUS;
            i7 = 1;
        } else {
            type = type2;
            i7 = 0;
        }
        if (downloadFile.getDownloadedSizeLong() != downloadFileInfo.getDownloadedSizeLong()) {
            i7++;
            type = OnDownloadFileChangeListener.Type.DOWNLOADED_SIZE;
        }
        if (downloadFile.getFileDir() != null && !downloadFile.getFileDir().equals(downloadFileInfo.getFileDir())) {
            i7++;
            type = OnDownloadFileChangeListener.Type.SAVE_DIR;
        }
        if (downloadFile.getFileName() != null && !downloadFile.getFileName().equals(downloadFileInfo.getFileName())) {
            i7++;
            type = OnDownloadFileChangeListener.Type.SAVE_FILE_NAME;
        }
        if (i7 <= 1) {
            type2 = type;
        }
        synchronized (this.mModifyLock) {
            downloadFile.update(downloadFileInfo);
            updateDownloadFileInternal(downloadFile, false, type2);
        }
        return true;
    }

    private void checkDownloadFileStatus(@NonNull DownloadFileInfo downloadFileInfo) {
        try {
            if (DownloadFileUtil.isLegal(downloadFileInfo) && downloadFileInfo.getDownloadedSizeLong() > 0) {
                String filePath = downloadFileInfo.getFilePath();
                String tempFilePath = downloadFileInfo.getTempFilePath();
                File file = WLF_FileUtil.isFilePath(filePath) ? new File(filePath) : null;
                File file2 = WLF_FileUtil.isFilePath(tempFilePath) ? new File(tempFilePath) : null;
                if (downloadFileInfo.getStatus() == 8) {
                    if (file != null && file.length() == downloadFileInfo.getDownloadedSizeLong() && downloadFileInfo.getDownloadedSizeLong() == downloadFileInfo.getFileSizeLong()) {
                        WLFLog.d(TAG, "checkDownloadFileStatus，文件已下载完，但当前状态为文件不存在，需要更改状态为已下载完成，url:" + downloadFileInfo.getUrl());
                        if (updateDownloadFileWithStatus(downloadFileInfo, 5)) {
                            return;
                        }
                    }
                    if ((file2 == null || !file2.exists() || file2.length() <= 0) && (file == null || !file.exists() || file.length() <= 0)) {
                        return;
                    }
                    WLFLog.d(TAG, "checkDownloadFileStatus，文件未下载完/下载文件出现问题，但当前状态为文件不存在，需要更改状态为下载出错，url:" + downloadFileInfo.getUrl());
                    updateDownloadFileWithStatus(downloadFileInfo, 7);
                    return;
                }
                if (DownloadFileUtil.isCompleted(downloadFileInfo)) {
                    if (file == null || file.exists()) {
                        return;
                    }
                    if (file2 != null && file2.exists() && file2.length() == downloadFileInfo.getDownloadedSizeLong() && downloadFileInfo.getDownloadedSizeLong() == downloadFileInfo.getFileSizeLong()) {
                        return;
                    }
                    WLFLog.d(TAG, "checkDownloadFileStatus，文件下载完成，但是文件不存在了，需要更改状态为文件不存在，url:" + downloadFileInfo.getUrl());
                } else {
                    if (file2 != null && file2.exists() && file2.length() > 0) {
                        return;
                    }
                    WLFLog.d(TAG, "checkDownloadFileStatus，文件没有下载完成，但是文件不存在了，需要更改状态为文件不存在，url:" + downloadFileInfo.getUrl());
                }
                updateDownloadFileWithStatus(downloadFileInfo, 8);
            }
        } catch (Exception e7) {
            WLFLog.e(TAG, e7);
        }
    }

    private boolean deleteDownloadFile(@NonNull DownloadFileInfo downloadFileInfo) {
        ContentDbDao contentDbDao;
        WLFLog.logStack(TAG, "======deleteDownloadFile=======");
        if (!DownloadFileUtil.isLegal(downloadFileInfo) || (contentDbDao = this.mDownloadFileDbHelper.getContentDbDao(DownloadFileInfo.Table.TABLE_NAME_OF_DOWNLOAD_FILE)) == null) {
            return false;
        }
        String url = downloadFileInfo.getUrl();
        synchronized (this.mModifyLock) {
            try {
                if (contentDbDao.delete("_id= ?", new String[]{downloadFileInfo.getId() + ""}) == 1) {
                    this.mDownloadFileInfoMap.remove(url);
                    notifyDownloadFileDeleted(downloadFileInfo);
                    return true;
                }
                if (contentDbDao.delete("url= ?", new String[]{url + ""}) != 1) {
                    return false;
                }
                this.mDownloadFileInfoMap.remove(url);
                notifyDownloadFileDeleted(downloadFileInfo);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private DownloadFileInfo getDownloadFileInternal(String str) {
        DownloadFileInfo downloadFileInfo;
        if (this.mDownloadFileInfoMap.get(str) != null) {
            downloadFileInfo = this.mDownloadFileInfoMap.get(str);
        } else {
            ContentDbDao contentDbDao = this.mDownloadFileDbHelper.getContentDbDao(DownloadFileInfo.Table.TABLE_NAME_OF_DOWNLOAD_FILE);
            if (contentDbDao == null) {
                return null;
            }
            Cursor cursorQuery = contentDbDao.query(null, "url= ?", new String[]{str}, null);
            DownloadFileInfo downloadFileInfo2 = (cursorQuery == null || !cursorQuery.moveToFirst()) ? null : new DownloadFileInfo(cursorQuery);
            if (cursorQuery != null && !cursorQuery.isClosed()) {
                cursorQuery.close();
            }
            if (downloadFileInfo2 == null) {
                return null;
            }
            String url = downloadFileInfo2.getUrl();
            if (UrlUtil.isUrl(url)) {
                synchronized (this.mModifyLock) {
                    this.mDownloadFileInfoMap.put(url, downloadFileInfo2);
                    downloadFileInfo = this.mDownloadFileInfoMap.get(str);
                }
            } else {
                downloadFileInfo = downloadFileInfo2;
            }
        }
        checkDownloadFileStatus(downloadFileInfo);
        return downloadFileInfo;
    }

    @NonNull
    private List<DownloadFileInfo> getDownloadFilesFromCursor(@Nullable Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor != null && cursor.moveToNext()) {
            arrayList.add(new DownloadFileInfo(cursor));
        }
        return arrayList;
    }

    private void initDownloadFileInfoMapFromDb() {
        ContentDbDao contentDbDao = this.mDownloadFileDbHelper.getContentDbDao(DownloadFileInfo.Table.TABLE_NAME_OF_DOWNLOAD_FILE);
        if (contentDbDao == null) {
            return;
        }
        Cursor cursorQuery = contentDbDao.query(null, null, null, null);
        List<DownloadFileInfo> downloadFilesFromCursor = getDownloadFilesFromCursor(cursorQuery);
        if (cursorQuery != null && !cursorQuery.isClosed()) {
            cursorQuery.close();
        }
        if (CollectionUtil.isEmpty(downloadFilesFromCursor)) {
            return;
        }
        for (DownloadFileInfo downloadFileInfo : downloadFilesFromCursor) {
            if (DownloadFileUtil.isLegal(downloadFileInfo)) {
                synchronized (this.mModifyLock) {
                    this.mDownloadFileInfoMap.put(downloadFileInfo.getUrl(), downloadFileInfo);
                }
            }
        }
    }

    private void notifyDownloadFileCreated(@NonNull DownloadFileInfo downloadFileInfo) {
        DownloadFileChangeObserver downloadFileChangeObserver = this.mDownloadFileChangeObserver;
        if (downloadFileChangeObserver != null) {
            downloadFileChangeObserver.onDownloadFileCreated(downloadFileInfo);
        }
    }

    private void notifyDownloadFileDeleted(@NonNull DownloadFileInfo downloadFileInfo) {
        DownloadFileChangeObserver downloadFileChangeObserver = this.mDownloadFileChangeObserver;
        if (downloadFileChangeObserver != null) {
            downloadFileChangeObserver.onDownloadFileDeleted(downloadFileInfo);
        }
    }

    private void notifyDownloadFileUpdated(@NonNull DownloadFileInfo downloadFileInfo, OnDownloadFileChangeListener.Type type) {
        DownloadFileChangeObserver downloadFileChangeObserver = this.mDownloadFileChangeObserver;
        if (downloadFileChangeObserver != null) {
            downloadFileChangeObserver.onDownloadFileUpdated(downloadFileInfo, type);
        }
    }

    private boolean updateDownloadFileInternal(@NonNull DownloadFileInfo downloadFileInfo, boolean z6, OnDownloadFileChangeListener.Type type) {
        ContentDbDao contentDbDao;
        if (!DownloadFileUtil.isLegal(downloadFileInfo) || (contentDbDao = this.mDownloadFileDbHelper.getContentDbDao(DownloadFileInfo.Table.TABLE_NAME_OF_DOWNLOAD_FILE)) == null) {
            return false;
        }
        ContentValues contentValues = downloadFileInfo.getContentValues();
        if (ContentValuesUtil.isEmpty(contentValues)) {
            return false;
        }
        String url = downloadFileInfo.getUrl();
        if (z6) {
            synchronized (this.mModifyLock) {
                try {
                    if (contentDbDao.update(contentValues, "_id= ?", new String[]{downloadFileInfo.getId() + ""}) == 1) {
                        if (this.mDownloadFileInfoMap.containsKey(url)) {
                            this.mDownloadFileInfoMap.get(url).update(downloadFileInfo);
                        } else {
                            this.mDownloadFileInfoMap.put(url, downloadFileInfo);
                        }
                        notifyDownloadFileUpdated(downloadFileInfo, type);
                        return true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else {
            if (contentDbDao.update(contentValues, "_id= ?", new String[]{downloadFileInfo.getId() + ""}) == 1) {
                if (this.mDownloadFileInfoMap.containsKey(url)) {
                    this.mDownloadFileInfoMap.get(url).update(downloadFileInfo);
                } else {
                    this.mDownloadFileInfoMap.put(url, downloadFileInfo);
                }
                notifyDownloadFileUpdated(downloadFileInfo, type);
                return true;
            }
        }
        return false;
    }

    private boolean updateDownloadFileWithStatus(@NonNull DownloadFileInfo downloadFileInfo, int i7) {
        synchronized (this.mModifyLock) {
            try {
                int status = downloadFileInfo.getStatus();
                downloadFileInfo.setStatus(i7);
                if (updateDownloadFileInternal(downloadFileInfo, false, OnDownloadFileChangeListener.Type.DOWNLOAD_STATUS)) {
                    return true;
                }
                downloadFileInfo.setStatus(status);
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // org.wlf.filedownloader.file_download.base.DownloadRecorder
    @Nullable
    public DownloadFileInfo createDownloadFileInfo(@NonNull DetectUrlFileInfo detectUrlFileInfo) {
        if (!DownloadFileUtil.isLegal(detectUrlFileInfo)) {
            return null;
        }
        DownloadFileInfo downloadFileInfo = new DownloadFileInfo(detectUrlFileInfo);
        if (addDownloadFile(downloadFileInfo)) {
            return downloadFileInfo;
        }
        return null;
    }

    @Override // org.wlf.filedownloader.file_download.db_recorder.DownloadFileDbRecorder
    @Nullable
    public DownloadFileInfo getDownloadFile(@NonNull String str) {
        DownloadFileInfo downloadFileInternal = getDownloadFileInternal(str);
        return (downloadFileInternal == null && UrlUtil.isUrl(str)) ? getDownloadFileInternal(str.trim()) : downloadFileInternal;
    }

    @Nullable
    public DownloadFileInfo getDownloadFileBySavePath(@NonNull String str, boolean z6) {
        DownloadFileInfo downloadFileInfo;
        int iLastIndexOf;
        if (!WLF_FileUtil.isFilePath(str)) {
            return null;
        }
        Iterator<Map.Entry<String, DownloadFileInfo>> it = this.mDownloadFileInfoMap.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                downloadFileInfo = null;
                break;
            }
            Map.Entry<String, DownloadFileInfo> next = it.next();
            if (next != null && (downloadFileInfo = next.getValue()) != null) {
                String filePath = downloadFileInfo.getFilePath();
                if (!TextUtils.isEmpty(filePath) && filePath.equals(str)) {
                    break;
                }
            }
        }
        if (downloadFileInfo == null) {
            ContentDbDao contentDbDao = this.mDownloadFileDbHelper.getContentDbDao(DownloadFileInfo.Table.TABLE_NAME_OF_DOWNLOAD_FILE);
            if (contentDbDao == null || (iLastIndexOf = str.lastIndexOf(File.separator)) == -1) {
                return null;
            }
            String strSubstring = str.substring(0, iLastIndexOf);
            String strSubstring2 = str.substring(iLastIndexOf + 1, str.length());
            Cursor cursorQuery = contentDbDao.query(null, "file_dir= ? AND file_name= ?", new String[]{strSubstring, strSubstring2}, null);
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                downloadFileInfo = new DownloadFileInfo(cursorQuery);
            }
            if (cursorQuery != null && !cursorQuery.isClosed()) {
                cursorQuery.close();
            }
            if (downloadFileInfo == null && z6) {
                Cursor cursorQuery2 = contentDbDao.query(null, "file_dir= ? AND temp_file_name= ?", new String[]{strSubstring, strSubstring2}, null);
                if (cursorQuery2 != null && cursorQuery2.moveToFirst()) {
                    downloadFileInfo = new DownloadFileInfo(cursorQuery2);
                }
                if (cursorQuery2 != null && !cursorQuery2.isClosed()) {
                    cursorQuery2.close();
                }
            }
            if (downloadFileInfo == null) {
                return null;
            }
            String url = downloadFileInfo.getUrl();
            if (UrlUtil.isUrl(url)) {
                synchronized (this.mModifyLock) {
                    this.mDownloadFileInfoMap.put(url, downloadFileInfo);
                    downloadFileInfo = this.mDownloadFileInfoMap.get(url);
                }
            }
        }
        checkDownloadFileStatus(downloadFileInfo);
        return downloadFileInfo;
    }

    @Override // org.wlf.filedownloader.file_download.db_recorder.DownloadFileDbRecorder
    @NonNull
    public List<DownloadFileInfo> getDownloadFiles() {
        if (MapUtil.isEmpty(this.mDownloadFileInfoMap)) {
            initDownloadFileInfoMapFromDb();
        }
        if (MapUtil.isEmpty(this.mDownloadFileInfoMap)) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList(this.mDownloadFileInfoMap.values());
        if (!CollectionUtil.isEmpty(arrayList)) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                checkDownloadFileStatus((DownloadFileInfo) it.next());
            }
        }
        return arrayList;
    }

    @Override // org.wlf.filedownloader.file_move.DownloadFileMover
    public void moveDownloadFile(@NonNull String str, String str2) throws Exception {
        DownloadFileInfo downloadFile = getDownloadFile(str);
        if (!DownloadFileUtil.isLegal(downloadFile)) {
            throw new Exception("download file doest not exist or illegal !");
        }
        synchronized (this.mModifyLock) {
            try {
                String fileDir = downloadFile.getFileDir();
                downloadFile.setFileDir(str2);
                if (!updateDownloadFileInternal(downloadFile, false, OnDownloadFileChangeListener.Type.SAVE_DIR)) {
                    downloadFile.setFileDir(fileDir);
                    throw new Exception("move failed !");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // org.wlf.filedownloader.file_download.db_recorder.Record
    public void recordStatus(@NonNull String str, int i7, int i8) throws Exception {
        int i9;
        OnDownloadFileChangeListener.Type type;
        String str2 = TAG;
        WLFLog.i(str2, str2 + ".recordStatus 记录状态：status：" + i7 + "，increaseSize：" + i8 + "，url：" + str);
        DownloadFileInfo downloadFile = getDownloadFile(str);
        if (DownloadFileUtil.isLegal(downloadFile)) {
            synchronized (this.mModifyLock) {
                try {
                    int status = downloadFile.getStatus();
                    long downloadedSizeLong = downloadFile.getDownloadedSizeLong();
                    boolean z6 = i7 != downloadFile.getStatus();
                    if (z6 || i8 > 0) {
                        OnDownloadFileChangeListener.Type type2 = OnDownloadFileChangeListener.Type.OTHER;
                        if (z6) {
                            downloadFile.setStatus(i7);
                            type = OnDownloadFileChangeListener.Type.DOWNLOAD_STATUS;
                            i9 = 1;
                        } else {
                            i9 = 0;
                            type = type2;
                        }
                        if (i8 > 0) {
                            downloadFile.setDownloadedSize(downloadFile.getDownloadedSizeLong() + ((long) i8));
                            i9++;
                            type = OnDownloadFileChangeListener.Type.DOWNLOADED_SIZE;
                        }
                        if (i9 <= 1) {
                            type2 = type;
                        }
                        if (updateDownloadFileInternal(downloadFile, false, type2)) {
                            return;
                        }
                        downloadFile.setStatus(status);
                        downloadFile.setDownloadedSize(downloadedSizeLong);
                        throw new Exception("record failed !");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void registerDownloadFileChangeListener(OnDownloadFileChangeListener onDownloadFileChangeListener, DownloadFileChangeConfiguration downloadFileChangeConfiguration) {
        this.mDownloadFileChangeObserver.addOnDownloadFileChangeListener(onDownloadFileChangeListener, downloadFileChangeConfiguration);
    }

    public void release() {
        synchronized (this.mModifyLock) {
            try {
                this.mDownloadFileInfoMap.clear();
                this.mDownloadFileChangeObserver.release();
                DownloadFileDbHelper downloadFileDbHelper = this.mDownloadFileDbHelper;
                if (downloadFileDbHelper != null) {
                    downloadFileDbHelper.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // org.wlf.filedownloader.file_rename.DownloadFileRenamer
    public void renameDownloadFile(@NonNull String str, String str2) throws Exception {
        DownloadFileInfo downloadFile = getDownloadFile(str);
        if (downloadFile == null) {
            throw new Exception("download file doest not exist or illegal !");
        }
        synchronized (this.mModifyLock) {
            try {
                String fileName = downloadFile.getFileName();
                downloadFile.setFileName(str2);
                if (!updateDownloadFileInternal(downloadFile, false, OnDownloadFileChangeListener.Type.SAVE_FILE_NAME)) {
                    downloadFile.setFileName(fileName);
                    throw new Exception("rename failed !");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // org.wlf.filedownloader.file_download.base.DownloadRecorder
    public void resetDownloadFile(@NonNull String str, boolean z6) throws Exception {
        DownloadFileInfo downloadFile = getDownloadFile(str);
        if (DownloadFileUtil.isLegal(downloadFile)) {
            if (z6) {
                deleteDownloadFile(str);
                return;
            }
            synchronized (this.mModifyLock) {
                try {
                    long downloadedSizeLong = downloadFile.getDownloadedSizeLong();
                    downloadFile.setDownloadedSize(0L);
                    if (!updateDownloadFileInternal(downloadFile, false, OnDownloadFileChangeListener.Type.DOWNLOADED_SIZE)) {
                        downloadFile.setDownloadedSize(downloadedSizeLong);
                        throw new Exception("reset failed !");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // org.wlf.filedownloader.file_download.base.DownloadRecorder
    public void resetDownloadSize(@NonNull String str, long j7) throws Exception {
        DownloadFileInfo downloadFile = getDownloadFile(str);
        if (DownloadFileUtil.isLegal(downloadFile)) {
            if (j7 < 0 || j7 > downloadFile.getFileSizeLong()) {
                throw new Exception("the download size nee to set is illegal !");
            }
            synchronized (this.mModifyLock) {
                try {
                    long downloadedSizeLong = downloadFile.getDownloadedSizeLong();
                    downloadFile.setDownloadedSize(j7);
                    if (!updateDownloadFileInternal(downloadFile, false, OnDownloadFileChangeListener.Type.DOWNLOADED_SIZE)) {
                        downloadFile.setDownloadedSize(downloadedSizeLong);
                        throw new Exception("reset downloadSize failed !");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void unregisterDownloadFileChangeListener(OnDownloadFileChangeListener onDownloadFileChangeListener) {
        this.mDownloadFileChangeObserver.removeOnDownloadFileChangeListener(onDownloadFileChangeListener);
    }

    @Override // org.wlf.filedownloader.file_download.base.DownloadRecorder
    public void updateDownloadFileInfo(String str, DownloadFileInfo downloadFileInfo) {
        Map<String, DownloadFileInfo> map;
        if (!TextUtils.isEmpty(str) && (map = this.mDownloadFileInfoMap) != null && map.containsKey(str)) {
            this.mDownloadFileInfoMap.remove(str);
        }
        if (downloadFileInfo != null) {
            updateDownloadFileInternal(downloadFileInfo, false, OnDownloadFileChangeListener.Type.OTHER);
        }
    }

    @Override // org.wlf.filedownloader.file_delete.DownloadFileDeleter
    public void deleteDownloadFile(@NonNull String str) throws Exception {
        DownloadFileInfo downloadFile = getDownloadFile(str);
        if (DownloadFileUtil.isLegal(downloadFile)) {
            if (!deleteDownloadFile(downloadFile) && getDownloadFileInternal(downloadFile.getUrl()) != null) {
                throw new Exception("delete failed !");
            }
            return;
        }
        throw new Exception("download file doest not exist or illegal !");
    }

    @Override // org.wlf.filedownloader.file_download.db_recorder.DownloadFileDbRecorder
    @Nullable
    public DownloadFileInfo getDownloadFileBySavePath(String str) {
        return getDownloadFileBySavePath(str, false);
    }
}
