package com.liulishuo.filedownloader.services;

import android.text.TextUtils;
import com.liulishuo.filedownloader.IThreadPoolMonitor;
import com.liulishuo.filedownloader.PauseAllMarker;
import com.liulishuo.filedownloader.database.FileDownloadDatabase;
import com.liulishuo.filedownloader.download.CustomComponentHolder;
import com.liulishuo.filedownloader.download.DownloadLaunchRunnable;
import com.liulishuo.filedownloader.model.ConnectionModel;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.model.FileDownloadStatus;
import com.liulishuo.filedownloader.util.FileDownloadHelper;
import com.liulishuo.filedownloader.util.FileDownloadLog;
import com.liulishuo.filedownloader.util.FileDownloadUtils;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
class FileDownloadManager implements IThreadPoolMonitor {
    private final FileDownloadDatabase mDatabase;
    private final FileDownloadThreadPool mThreadPool;

    FileDownloadManager() {
        CustomComponentHolder impl = CustomComponentHolder.getImpl();
        this.mDatabase = impl.getDatabaseInstance();
        this.mThreadPool = new FileDownloadThreadPool(impl.getMaxNetworkThreadCount());
    }

    public void clearAllTaskData() {
        this.mDatabase.clear();
    }

    public boolean clearTaskData(int i7) {
        if (i7 == 0) {
            FileDownloadLog.w(this, "The task[%d] id is invalid, can't clear it.", Integer.valueOf(i7));
            return false;
        }
        if (isDownloading(i7)) {
            FileDownloadLog.w(this, "The task[%d] is downloading, can't clear it.", Integer.valueOf(i7));
            return false;
        }
        this.mDatabase.remove(i7);
        this.mDatabase.removeConnections(i7);
        return true;
    }

    @Override // com.liulishuo.filedownloader.IThreadPoolMonitor
    public int findRunningTaskIdBySameTempPath(String str, int i7) {
        return this.mThreadPool.findRunningTaskIdBySameTempPath(str, i7);
    }

    public long getSoFar(int i7) {
        FileDownloadModel fileDownloadModelFind = this.mDatabase.find(i7);
        if (fileDownloadModelFind == null) {
            return 0L;
        }
        int connectionCount = fileDownloadModelFind.getConnectionCount();
        if (connectionCount <= 1) {
            return fileDownloadModelFind.getSoFar();
        }
        List<ConnectionModel> listFindConnectionModel = this.mDatabase.findConnectionModel(i7);
        if (listFindConnectionModel == null || listFindConnectionModel.size() != connectionCount) {
            return 0L;
        }
        return ConnectionModel.getTotalOffset(listFindConnectionModel);
    }

    public byte getStatus(int i7) {
        FileDownloadModel fileDownloadModelFind = this.mDatabase.find(i7);
        if (fileDownloadModelFind == null) {
            return (byte) 0;
        }
        return fileDownloadModelFind.getStatus();
    }

    public long getTotal(int i7) {
        FileDownloadModel fileDownloadModelFind = this.mDatabase.find(i7);
        if (fileDownloadModelFind == null) {
            return 0L;
        }
        return fileDownloadModelFind.getTotal();
    }

    public boolean isDownloading(String str, String str2) {
        return isDownloading(FileDownloadUtils.generateId(str, str2));
    }

    public boolean isIdle() {
        return this.mThreadPool.exactSize() <= 0;
    }

    public boolean pause(int i7) {
        if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.d(this, "request pause the task %d", Integer.valueOf(i7));
        }
        FileDownloadModel fileDownloadModelFind = this.mDatabase.find(i7);
        if (fileDownloadModelFind == null) {
            return false;
        }
        fileDownloadModelFind.setStatus((byte) -2);
        this.mThreadPool.cancel(i7);
        return true;
    }

    public void pauseAll() {
        List<Integer> allExactRunningDownloadIds = this.mThreadPool.getAllExactRunningDownloadIds();
        if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.d(this, "pause all tasks %d", Integer.valueOf(allExactRunningDownloadIds.size()));
        }
        Iterator<Integer> it = allExactRunningDownloadIds.iterator();
        while (it.hasNext()) {
            pause(it.next().intValue());
        }
    }

    public synchronized boolean setMaxNetworkThreadCount(int i7) {
        return this.mThreadPool.setMaxNetworkThreadCount(i7);
    }

    /* JADX WARN: Code duplicated, block: B:85:0x018b A[Catch: all -> 0x0023, TryCatch #0 {all -> 0x0023, blocks: (B:4:0x0009, B:6:0x0010, B:9:0x0026, B:12:0x0038, B:14:0x0048, B:16:0x0052, B:18:0x0056, B:19:0x0069, B:23:0x0076, B:25:0x007c, B:27:0x0080, B:31:0x0091, B:34:0x009e, B:36:0x00a4, B:38:0x00a8, B:43:0x00bb, B:46:0x00c4, B:49:0x00cf, B:51:0x00dd, B:53:0x00e1, B:55:0x00f2, B:59:0x0100, B:61:0x0107, B:63:0x010e, B:65:0x0114, B:67:0x011b, B:69:0x0121, B:71:0x0127, B:73:0x0141, B:74:0x0145, B:76:0x014b, B:85:0x018b, B:86:0x0190, B:78:0x015c, B:80:0x0166, B:82:0x016c, B:83:0x0171, B:48:0x00ca, B:33:0x0099), top: B:91:0x0009 }] */
    public synchronized void start(String str, String str2, boolean z6, int i7, int i8, int i9, boolean z7, FileDownloadHeader fileDownloadHeader, boolean z8) {
        FileDownloadModel fileDownloadModel;
        List<ConnectionModel> listFindConnectionModel;
        try {
            boolean z9 = false;
            if (FileDownloadLog.NEED_LOG) {
                FileDownloadLog.d(this, "request start the task with url(%s) path(%s) isDirectory(%B)", str, str2, Boolean.valueOf(z6));
            }
            PauseAllMarker.clearMarker();
            int iGenerateId = FileDownloadUtils.generateId(str, str2, z6);
            FileDownloadModel fileDownloadModelFind = this.mDatabase.find(iGenerateId);
            if (z6 || fileDownloadModelFind != null) {
                fileDownloadModel = fileDownloadModelFind;
                listFindConnectionModel = null;
            } else {
                int iGenerateId2 = FileDownloadUtils.generateId(str, FileDownloadUtils.getParent(str2), true);
                FileDownloadModel fileDownloadModelFind2 = this.mDatabase.find(iGenerateId2);
                if (fileDownloadModelFind2 == null || !str2.equals(fileDownloadModelFind2.getTargetFilePath())) {
                    listFindConnectionModel = null;
                } else {
                    if (FileDownloadLog.NEED_LOG) {
                        FileDownloadLog.d(this, "task[%d] find model by dirCaseId[%d]", Integer.valueOf(iGenerateId), Integer.valueOf(iGenerateId2));
                    }
                    listFindConnectionModel = this.mDatabase.findConnectionModel(iGenerateId2);
                }
                fileDownloadModel = fileDownloadModelFind2;
            }
            if (FileDownloadHelper.inspectAndInflowDownloading(iGenerateId, fileDownloadModel, this, true)) {
                if (FileDownloadLog.NEED_LOG) {
                    FileDownloadLog.d(this, "has already started download %d", Integer.valueOf(iGenerateId));
                }
                return;
            }
            String targetFilePath = fileDownloadModel != null ? fileDownloadModel.getTargetFilePath() : FileDownloadUtils.getTargetFilePath(str2, z6, null);
            if (FileDownloadHelper.inspectAndInflowDownloaded(iGenerateId, targetFilePath, z7, true)) {
                if (FileDownloadLog.NEED_LOG) {
                    FileDownloadLog.d(this, "has already completed downloading %d", Integer.valueOf(iGenerateId));
                }
                return;
            }
            if (FileDownloadHelper.inspectAndInflowConflictPath(iGenerateId, fileDownloadModel != null ? fileDownloadModel.getSoFar() : 0L, fileDownloadModel != null ? fileDownloadModel.getTempFilePath() : FileDownloadUtils.getTempPath(targetFilePath), targetFilePath, this)) {
                if (FileDownloadLog.NEED_LOG) {
                    FileDownloadLog.d(this, "there is an another task with the same target-file-path %d %s", Integer.valueOf(iGenerateId), targetFilePath);
                }
                if (fileDownloadModel != null) {
                    this.mDatabase.remove(iGenerateId);
                    this.mDatabase.removeConnections(iGenerateId);
                }
                return;
            }
            if (fileDownloadModel == null || !(fileDownloadModel.getStatus() == -2 || fileDownloadModel.getStatus() == -1 || fileDownloadModel.getStatus() == 1 || fileDownloadModel.getStatus() == 6 || fileDownloadModel.getStatus() == 2)) {
                if (fileDownloadModel == null) {
                    fileDownloadModel = new FileDownloadModel();
                }
                fileDownloadModel.setUrl(str);
                fileDownloadModel.setPath(str2, z6);
                fileDownloadModel.setId(iGenerateId);
                fileDownloadModel.setSoFar(0L);
                fileDownloadModel.setTotal(0L);
                fileDownloadModel.setStatus((byte) 1);
                fileDownloadModel.setConnectionCount(1);
            } else {
                if (fileDownloadModel.getId() == iGenerateId) {
                    if (!TextUtils.equals(str, fileDownloadModel.getUrl())) {
                        fileDownloadModel.setUrl(str);
                    }
                    if (z9) {
                        this.mDatabase.update(fileDownloadModel);
                    }
                    this.mThreadPool.execute(new DownloadLaunchRunnable.Builder().setModel(fileDownloadModel).setHeader(fileDownloadHeader).setThreadPoolMonitor(this).setMinIntervalMillis(Integer.valueOf(i8)).setCallbackProgressMaxCount(Integer.valueOf(i7)).setForceReDownload(Boolean.valueOf(z7)).setWifiRequired(Boolean.valueOf(z8)).setMaxRetryTimes(Integer.valueOf(i9)).build());
                }
                this.mDatabase.remove(fileDownloadModel.getId());
                this.mDatabase.removeConnections(fileDownloadModel.getId());
                fileDownloadModel.setId(iGenerateId);
                fileDownloadModel.setPath(str2, z6);
                if (listFindConnectionModel != null) {
                    for (ConnectionModel connectionModel : listFindConnectionModel) {
                        connectionModel.setId(iGenerateId);
                        this.mDatabase.insertConnectionModel(connectionModel);
                    }
                }
            }
            z9 = true;
            if (z9) {
                this.mDatabase.update(fileDownloadModel);
            }
            this.mThreadPool.execute(new DownloadLaunchRunnable.Builder().setModel(fileDownloadModel).setHeader(fileDownloadHeader).setThreadPoolMonitor(this).setMinIntervalMillis(Integer.valueOf(i8)).setCallbackProgressMaxCount(Integer.valueOf(i7)).setForceReDownload(Boolean.valueOf(z7)).setWifiRequired(Boolean.valueOf(z8)).setMaxRetryTimes(Integer.valueOf(i9)).build());
        } catch (Throwable th) {
            throw th;
        }
    }

    public boolean isDownloading(int i7) {
        return isDownloading(this.mDatabase.find(i7));
    }

    @Override // com.liulishuo.filedownloader.IThreadPoolMonitor
    public boolean isDownloading(FileDownloadModel fileDownloadModel) {
        if (fileDownloadModel == null) {
            return false;
        }
        boolean zIsInThreadPool = this.mThreadPool.isInThreadPool(fileDownloadModel.getId());
        if (FileDownloadStatus.isOver(fileDownloadModel.getStatus())) {
            if (!zIsInThreadPool) {
                return false;
            }
        } else if (!zIsInThreadPool) {
            FileDownloadLog.e(this, "%d status is[%s](not finish) & but not in the pool", Integer.valueOf(fileDownloadModel.getId()), Byte.valueOf(fileDownloadModel.getStatus()));
            return false;
        }
        return true;
    }
}
