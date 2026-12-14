package com.liulishuo.filedownloader.download;

import android.os.Process;
import com.liulishuo.filedownloader.IThreadPoolMonitor;
import com.liulishuo.filedownloader.connection.FileDownloadConnection;
import com.liulishuo.filedownloader.database.FileDownloadDatabase;
import com.liulishuo.filedownloader.exception.FileDownloadGiveUpRetryException;
import com.liulishuo.filedownloader.exception.FileDownloadHttpException;
import com.liulishuo.filedownloader.exception.FileDownloadNetworkPolicyException;
import com.liulishuo.filedownloader.exception.FileDownloadOutOfSpaceException;
import com.liulishuo.filedownloader.exception.FileDownloadSecurityException;
import com.liulishuo.filedownloader.model.ConnectionModel;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.stream.FileDownloadOutputStream;
import com.liulishuo.filedownloader.util.FileDownloadExecutors;
import com.liulishuo.filedownloader.util.FileDownloadHelper;
import com.liulishuo.filedownloader.util.FileDownloadLog;
import com.liulishuo.filedownloader.util.FileDownloadProperties;
import com.liulishuo.filedownloader.util.FileDownloadUtils;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public class DownloadLaunchRunnable implements Runnable, ProcessCallback {
    private static final ThreadPoolExecutor DOWNLOAD_EXECUTOR = FileDownloadExecutors.newFixedThreadPool("ConnectionBlock");
    private static final int HTTP_REQUESTED_RANGE_NOT_SATISFIABLE = 416;
    private static final int TOTAL_VALUE_IN_CHUNKED_RESOURCE = -1;
    private boolean acceptPartial;
    private final AtomicBoolean alive;
    private final FileDownloadDatabase database;
    private final int defaultConnectionCount;
    private final ArrayList<DownloadRunnable> downloadRunnableList;
    private volatile boolean error;
    private volatile Exception errorException;
    private boolean isChunked;
    private final boolean isForceReDownload;
    private boolean isNeedForceDiscardRange;
    private boolean isResumeAvailableOnDB;
    private boolean isSingleConnection;
    private boolean isTriedFixRangeNotSatisfiable;
    private final boolean isWifiRequired;
    private long lastCallbackBytes;
    private long lastCallbackTimestamp;
    private long lastUpdateBytes;
    private long lastUpdateTimestamp;
    private final FileDownloadModel model;
    private volatile boolean paused;
    private String redirectedUrl;
    private DownloadRunnable singleDownloadRunnable;
    private final DownloadStatusCallback statusCallback;
    private final boolean supportSeek;
    private final IThreadPoolMonitor threadPoolMonitor;
    private final FileDownloadHeader userRequestHeader;
    int validRetryTimes;

    public static class Builder {
        private Integer callbackProgressMaxCount;
        private FileDownloadHeader header;
        private Boolean isForceReDownload;
        private Boolean isWifiRequired;
        private Integer maxRetryTimes;
        private Integer minIntervalMillis;
        private FileDownloadModel model;
        private IThreadPoolMonitor threadPoolMonitor;

        public DownloadLaunchRunnable build() {
            if (this.model == null || this.threadPoolMonitor == null || this.minIntervalMillis == null || this.callbackProgressMaxCount == null || this.isForceReDownload == null || this.isWifiRequired == null || this.maxRetryTimes == null) {
                throw new IllegalArgumentException();
            }
            return new DownloadLaunchRunnable(this.model, this.header, this.threadPoolMonitor, this.minIntervalMillis.intValue(), this.callbackProgressMaxCount.intValue(), this.isForceReDownload.booleanValue(), this.isWifiRequired.booleanValue(), this.maxRetryTimes.intValue());
        }

        public Builder setCallbackProgressMaxCount(Integer num) {
            this.callbackProgressMaxCount = num;
            return this;
        }

        public Builder setForceReDownload(Boolean bool) {
            this.isForceReDownload = bool;
            return this;
        }

        public Builder setHeader(FileDownloadHeader fileDownloadHeader) {
            this.header = fileDownloadHeader;
            return this;
        }

        public Builder setMaxRetryTimes(Integer num) {
            this.maxRetryTimes = num;
            return this;
        }

        public Builder setMinIntervalMillis(Integer num) {
            this.minIntervalMillis = num;
            return this;
        }

        public Builder setModel(FileDownloadModel fileDownloadModel) {
            this.model = fileDownloadModel;
            return this;
        }

        public Builder setThreadPoolMonitor(IThreadPoolMonitor iThreadPoolMonitor) {
            this.threadPoolMonitor = iThreadPoolMonitor;
            return this;
        }

        public Builder setWifiRequired(Boolean bool) {
            this.isWifiRequired = bool;
            return this;
        }
    }

    class DiscardSafely extends Throwable {
        DiscardSafely() {
        }
    }

    class RetryDirectly extends Throwable {
        RetryDirectly() {
        }
    }

    private int calcConnectionCount(long j7) {
        if (isMultiConnectionAvailable()) {
            return this.isResumeAvailableOnDB ? this.model.getConnectionCount() : CustomComponentHolder.getImpl().determineConnectionCount(this.model.getId(), this.model.getUrl(), this.model.getPath(), j7);
        }
        return 1;
    }

    private void checkupAfterGetFilename() throws DiscardSafely, RetryDirectly {
        int id = this.model.getId();
        if (this.model.isPathAsDirectory()) {
            String targetFilePath = this.model.getTargetFilePath();
            int iGenerateId = FileDownloadUtils.generateId(this.model.getUrl(), targetFilePath);
            if (FileDownloadHelper.inspectAndInflowDownloaded(id, targetFilePath, this.isForceReDownload, false)) {
                this.database.remove(id);
                this.database.removeConnections(id);
                throw new DiscardSafely();
            }
            FileDownloadModel fileDownloadModelFind = this.database.find(iGenerateId);
            if (fileDownloadModelFind != null) {
                if (FileDownloadHelper.inspectAndInflowDownloading(id, fileDownloadModelFind, this.threadPoolMonitor, false)) {
                    this.database.remove(id);
                    this.database.removeConnections(id);
                    throw new DiscardSafely();
                }
                List<ConnectionModel> listFindConnectionModel = this.database.findConnectionModel(iGenerateId);
                this.database.remove(iGenerateId);
                this.database.removeConnections(iGenerateId);
                FileDownloadUtils.deleteTargetFile(this.model.getTargetFilePath());
                if (FileDownloadUtils.isBreakpointAvailable(iGenerateId, fileDownloadModelFind)) {
                    this.model.setSoFar(fileDownloadModelFind.getSoFar());
                    this.model.setTotal(fileDownloadModelFind.getTotal());
                    this.model.setETag(fileDownloadModelFind.getETag());
                    this.model.setConnectionCount(fileDownloadModelFind.getConnectionCount());
                    this.database.update(this.model);
                    if (listFindConnectionModel != null) {
                        for (ConnectionModel connectionModel : listFindConnectionModel) {
                            connectionModel.setId(id);
                            this.database.insertConnectionModel(connectionModel);
                        }
                    }
                    throw new RetryDirectly();
                }
            }
            if (FileDownloadHelper.inspectAndInflowConflictPath(id, this.model.getSoFar(), this.model.getTempFilePath(), targetFilePath, this.threadPoolMonitor)) {
                this.database.remove(id);
                this.database.removeConnections(id);
                throw new DiscardSafely();
            }
        }
    }

    private void checkupBeforeConnect() throws FileDownloadGiveUpRetryException {
        if (this.isWifiRequired && !FileDownloadUtils.checkPermission("android.permission.ACCESS_NETWORK_STATE")) {
            throw new FileDownloadGiveUpRetryException(FileDownloadUtils.formatString("Task[%d] can't start the download runnable, because this task require wifi, but user application nor current process has %s, so we can't check whether the network type connection.", Integer.valueOf(this.model.getId()), "android.permission.ACCESS_NETWORK_STATE"));
        }
        if (this.isWifiRequired && FileDownloadUtils.isNetworkNotOnWifiType()) {
            throw new FileDownloadNetworkPolicyException();
        }
    }

    static DownloadLaunchRunnable createForTest(DownloadStatusCallback downloadStatusCallback, FileDownloadModel fileDownloadModel, FileDownloadHeader fileDownloadHeader, IThreadPoolMonitor iThreadPoolMonitor, int i7, int i8, boolean z6, boolean z7, int i9) {
        return new DownloadLaunchRunnable(downloadStatusCallback, fileDownloadModel, fileDownloadHeader, iThreadPoolMonitor, i7, i8, z6, z7, i9);
    }

    private int determineConnectionCount() {
        return 5;
    }

    private void fetchWithMultipleConnection(List<ConnectionModel> list, long j7) throws InterruptedException {
        int id = this.model.getId();
        String eTag = this.model.getETag();
        String url = this.redirectedUrl;
        if (url == null) {
            url = this.model.getUrl();
        }
        String tempFilePath = this.model.getTempFilePath();
        if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.d(this, "fetch data with multiple connection(count: [%d]) for task[%d] totalLength[%d]", Integer.valueOf(list.size()), Integer.valueOf(id), Long.valueOf(j7));
        }
        boolean z6 = this.isResumeAvailableOnDB;
        long currentOffset = 0;
        for (ConnectionModel connectionModel : list) {
            long currentOffset2 = connectionModel.getEndOffset() == -1 ? j7 - connectionModel.getCurrentOffset() : (connectionModel.getEndOffset() - connectionModel.getCurrentOffset()) + 1;
            currentOffset += connectionModel.getCurrentOffset() - connectionModel.getStartOffset();
            if (currentOffset2 != 0) {
                DownloadRunnable downloadRunnableBuild = new DownloadRunnable.Builder().setId(id).setConnectionIndex(Integer.valueOf(connectionModel.getIndex())).setCallback(this).setUrl(url).setEtag(z6 ? eTag : null).setHeader(this.userRequestHeader).setWifiRequired(this.isWifiRequired).setConnectionModel(ConnectionProfile.ConnectionProfileBuild.buildConnectionProfile(connectionModel.getStartOffset(), connectionModel.getCurrentOffset(), connectionModel.getEndOffset(), currentOffset2)).setPath(tempFilePath).build();
                if (FileDownloadLog.NEED_LOG) {
                    FileDownloadLog.d(this, "enable multiple connection: %s", connectionModel);
                }
                if (downloadRunnableBuild == null) {
                    throw new IllegalArgumentException("the download runnable must not be null!");
                }
                this.downloadRunnableList.add(downloadRunnableBuild);
            } else if (FileDownloadLog.NEED_LOG) {
                FileDownloadLog.d(this, "pass connection[%d-%d], because it has been completed", Integer.valueOf(connectionModel.getId()), Integer.valueOf(connectionModel.getIndex()));
            }
        }
        if (currentOffset != this.model.getSoFar()) {
            FileDownloadLog.w(this, "correct the sofar[%d] from connection table[%d]", Long.valueOf(this.model.getSoFar()), Long.valueOf(currentOffset));
            this.model.setSoFar(currentOffset);
        }
        ArrayList arrayList = new ArrayList(this.downloadRunnableList.size());
        for (DownloadRunnable downloadRunnable : this.downloadRunnableList) {
            if (this.paused) {
                downloadRunnable.pause();
            } else {
                arrayList.add(Executors.callable(downloadRunnable));
            }
        }
        if (this.paused) {
            this.model.setStatus((byte) -2);
            return;
        }
        List<Future> listInvokeAll = DOWNLOAD_EXECUTOR.invokeAll(arrayList);
        if (FileDownloadLog.NEED_LOG) {
            for (Future future : listInvokeAll) {
                FileDownloadLog.d(this, "finish sub-task for [%d] %B %B", Integer.valueOf(id), Boolean.valueOf(future.isDone()), Boolean.valueOf(future.isCancelled()));
            }
        }
    }

    private void handlePreAllocate(long j7, String str) throws IllegalAccessException, IOException {
        FileDownloadOutputStream fileDownloadOutputStreamCreateOutputStream = null;
        if (j7 != -1) {
            try {
                fileDownloadOutputStreamCreateOutputStream = FileDownloadUtils.createOutputStream(this.model.getTempFilePath());
                long length = new File(str).length();
                long j8 = j7 - length;
                long freeSpaceBytes = FileDownloadUtils.getFreeSpaceBytes(str);
                if (freeSpaceBytes < j8) {
                    throw new FileDownloadOutOfSpaceException(freeSpaceBytes, j8, length);
                }
                if (!FileDownloadProperties.getImpl().fileNonPreAllocation) {
                    fileDownloadOutputStreamCreateOutputStream.setLength(j7);
                }
            } catch (Throwable th) {
                if (0 != 0) {
                    fileDownloadOutputStreamCreateOutputStream.close();
                }
                throw th;
            }
        }
        if (fileDownloadOutputStreamCreateOutputStream != null) {
            fileDownloadOutputStreamCreateOutputStream.close();
        }
    }

    private void handleTrialConnectResult(Map<String, List<String>> map, ConnectTask connectTask, FileDownloadConnection fileDownloadConnection) throws FileDownloadSecurityException, IOException, IllegalArgumentException, RetryDirectly {
        int id = this.model.getId();
        int responseCode = fileDownloadConnection.getResponseCode();
        this.acceptPartial = FileDownloadUtils.isAcceptRange(responseCode, fileDownloadConnection);
        boolean z6 = responseCode == 200 || responseCode == 201 || responseCode == 0;
        long jFindInstanceLengthForTrial = FileDownloadUtils.findInstanceLengthForTrial(fileDownloadConnection);
        String eTag = this.model.getETag();
        String strFindEtag = FileDownloadUtils.findEtag(id, fileDownloadConnection);
        if (responseCode != 412 && ((eTag == null || eTag.equals(strFindEtag) || (!z6 && !this.acceptPartial)) && (responseCode != 201 || !connectTask.isRangeNotFromBeginning()))) {
            if (responseCode == 416) {
                if (this.acceptPartial && jFindInstanceLengthForTrial >= 0) {
                    FileDownloadLog.w(this, "get 416 but the Content-Range is returned, no need to retry", new Object[0]);
                } else if (this.model.getSoFar() > 0) {
                    FileDownloadLog.w(this, "get 416, precondition failed and just retry", new Object[0]);
                } else if (!this.isNeedForceDiscardRange) {
                    this.isNeedForceDiscardRange = true;
                    FileDownloadLog.w(this, "get 416, precondition failed and need to retry with discarding range", new Object[0]);
                }
            }
            this.redirectedUrl = connectTask.getFinalRedirectedUrl();
            if (!this.acceptPartial && !z6) {
                throw new FileDownloadHttpException(responseCode, map, fileDownloadConnection.getResponseHeaderFields());
            }
            String strFindFilename = this.model.isPathAsDirectory() ? FileDownloadUtils.findFilename(fileDownloadConnection, this.model.getUrl()) : null;
            this.isChunked = jFindInstanceLengthForTrial == -1;
            this.statusCallback.onConnected(this.isResumeAvailableOnDB && this.acceptPartial, jFindInstanceLengthForTrial, strFindEtag, strFindFilename);
            return;
        }
        if (this.isResumeAvailableOnDB) {
            FileDownloadLog.w(this, "there is precondition failed on this request[%d] with old etag[%s]、new etag[%s]、response code is %d", Integer.valueOf(id), eTag, strFindEtag, Integer.valueOf(responseCode));
        }
        this.database.removeConnections(this.model.getId());
        FileDownloadUtils.deleteTaskFiles(this.model.getTargetFilePath(), this.model.getTempFilePath());
        this.isResumeAvailableOnDB = false;
        if (eTag != null && eTag.equals(strFindEtag)) {
            FileDownloadLog.w(this, "the old etag[%s] is the same to the new etag[%s], but the response status code is %d not Partial(206), so wo have to start this task from very beginning for task[%d]!", eTag, strFindEtag, Integer.valueOf(responseCode), Integer.valueOf(id));
            strFindEtag = null;
        }
        this.model.setSoFar(0L);
        this.model.setTotal(0L);
        this.model.setETag(strFindEtag);
        this.model.resetConnectionCount();
        this.database.updateOldEtagOverdue(id, this.model.getETag(), this.model.getSoFar(), this.model.getTotal(), this.model.getConnectionCount());
        throw new RetryDirectly();
    }

    private boolean isMultiConnectionAvailable() {
        return (!this.isResumeAvailableOnDB || this.model.getConnectionCount() > 1) && this.acceptPartial && this.supportSeek && !this.isChunked;
    }

    private void realDownloadWithMultiConnectionFromBeginning(long j7, int i7) throws InterruptedException {
        long j8 = j7 / ((long) i7);
        int id = this.model.getId();
        ArrayList arrayList = new ArrayList();
        long j9 = 0;
        int i8 = 0;
        while (i8 < i7) {
            long j10 = i8 == i7 + (-1) ? -1L : (j9 + j8) - 1;
            ConnectionModel connectionModel = new ConnectionModel();
            connectionModel.setId(id);
            connectionModel.setIndex(i8);
            connectionModel.setStartOffset(j9);
            connectionModel.setCurrentOffset(j9);
            connectionModel.setEndOffset(j10);
            arrayList.add(connectionModel);
            this.database.insertConnectionModel(connectionModel);
            j9 += j8;
            i8++;
        }
        this.model.setConnectionCount(i7);
        this.database.updateConnectionCount(id, i7);
        fetchWithMultipleConnection(arrayList, j7);
    }

    private void realDownloadWithMultiConnectionFromResume(int i7, List<ConnectionModel> list) throws InterruptedException {
        if (i7 <= 1 || list.size() != i7) {
            throw new IllegalArgumentException();
        }
        fetchWithMultipleConnection(list, this.model.getTotal());
    }

    private void realDownloadWithSingleConnection(long j7) throws IllegalAccessException, IOException {
        ConnectionProfile connectionProfileBuildToEndConnectionProfile;
        if (this.acceptPartial) {
            connectionProfileBuildToEndConnectionProfile = ConnectionProfile.ConnectionProfileBuild.buildToEndConnectionProfile(this.model.getSoFar(), this.model.getSoFar(), j7 - this.model.getSoFar());
        } else {
            this.model.setSoFar(0L);
            connectionProfileBuildToEndConnectionProfile = ConnectionProfile.ConnectionProfileBuild.buildBeginToEndConnectionProfile(j7);
        }
        this.singleDownloadRunnable = new DownloadRunnable.Builder().setId(this.model.getId()).setConnectionIndex(-1).setCallback(this).setUrl(this.model.getUrl()).setEtag(this.model.getETag()).setHeader(this.userRequestHeader).setWifiRequired(this.isWifiRequired).setConnectionModel(connectionProfileBuildToEndConnectionProfile).setPath(this.model.getTempFilePath()).build();
        this.model.setConnectionCount(1);
        this.database.updateConnectionCount(this.model.getId(), 1);
        if (!this.paused) {
            this.singleDownloadRunnable.run();
        } else {
            this.model.setStatus((byte) -2);
            this.singleDownloadRunnable.pause();
        }
    }

    private void trialConnect() throws IllegalAccessException, FileDownloadSecurityException, IOException, RetryDirectly {
        FileDownloadConnection fileDownloadConnectionConnect = null;
        try {
            ConnectTask connectTaskBuild = new ConnectTask.Builder().setDownloadId(this.model.getId()).setUrl(this.model.getUrl()).setEtag(this.model.getETag()).setHeader(this.userRequestHeader).setConnectionProfile(this.isNeedForceDiscardRange ? ConnectionProfile.ConnectionProfileBuild.buildTrialConnectionProfileNoRange() : ConnectionProfile.ConnectionProfileBuild.buildTrialConnectionProfile()).build();
            fileDownloadConnectionConnect = connectTaskBuild.connect();
            handleTrialConnectResult(connectTaskBuild.getRequestHeader(), connectTaskBuild, fileDownloadConnectionConnect);
        } finally {
            if (fileDownloadConnectionConnect != null) {
                fileDownloadConnectionConnect.ending();
            }
        }
    }

    public int getId() {
        return this.model.getId();
    }

    public String getTempFilePath() {
        return this.model.getTempFilePath();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    void inspectTaskModelResumeAvailableOnDB(List<ConnectionModel> list) {
        long soFar;
        int connectionCount = this.model.getConnectionCount();
        String tempFilePath = this.model.getTempFilePath();
        String targetFilePath = this.model.getTargetFilePath();
        boolean z6 = connectionCount > 1;
        if (this.isNeedForceDiscardRange || ((z6 && !this.supportSeek) || !FileDownloadUtils.isBreakpointAvailable(this.model.getId(), this.model))) {
            soFar = 0;
        } else if (!this.supportSeek) {
            soFar = new File(tempFilePath).length();
        } else if (!z6) {
            soFar = this.model.getSoFar();
        } else if (connectionCount != list.size()) {
            soFar = 0;
        } else {
            soFar = ConnectionModel.getTotalOffset(list);
        }
        this.model.setSoFar(soFar);
        boolean z7 = soFar > 0;
        this.isResumeAvailableOnDB = z7;
        if (z7) {
            return;
        }
        this.database.removeConnections(this.model.getId());
        FileDownloadUtils.deleteTaskFiles(targetFilePath, tempFilePath);
    }

    public boolean isAlive() {
        return this.alive.get() || this.statusCallback.isAlive();
    }

    @Override // com.liulishuo.filedownloader.download.ProcessCallback
    public boolean isRetry(Exception exc) {
        if (exc instanceof FileDownloadHttpException) {
            int code = ((FileDownloadHttpException) exc).getCode();
            if (this.isSingleConnection && code == 416 && !this.isTriedFixRangeNotSatisfiable) {
                FileDownloadUtils.deleteTaskFiles(this.model.getTargetFilePath(), this.model.getTempFilePath());
                this.isTriedFixRangeNotSatisfiable = true;
                return true;
            }
        }
        return this.validRetryTimes > 0 && !(exc instanceof FileDownloadGiveUpRetryException);
    }

    @Override // com.liulishuo.filedownloader.download.ProcessCallback
    public void onCompleted(DownloadRunnable downloadRunnable, long j7, long j8) {
        if (this.paused) {
            if (FileDownloadLog.NEED_LOG) {
                FileDownloadLog.d(this, "the task[%d] has already been paused, so pass the completed callback", Integer.valueOf(this.model.getId()));
                return;
            }
            return;
        }
        int i7 = downloadRunnable.connectionIndex;
        if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.d(this, "the connection has been completed(%d): [%d, %d)  %d", Integer.valueOf(i7), Long.valueOf(j7), Long.valueOf(j8), Long.valueOf(this.model.getTotal()));
        }
        if (!this.isSingleConnection) {
            synchronized (this.downloadRunnableList) {
                this.downloadRunnableList.remove(downloadRunnable);
            }
        } else {
            if (j7 == 0 || j8 == this.model.getTotal()) {
                return;
            }
            FileDownloadLog.e(this, "the single task not completed corrected(%d, %d != %d) for task(%d)", Long.valueOf(j7), Long.valueOf(j8), Long.valueOf(this.model.getTotal()), Integer.valueOf(this.model.getId()));
        }
    }

    @Override // com.liulishuo.filedownloader.download.ProcessCallback
    public void onError(Exception exc) {
        this.error = true;
        this.errorException = exc;
        if (this.paused) {
            if (FileDownloadLog.NEED_LOG) {
                FileDownloadLog.d(this, "the task[%d] has already been paused, so pass the error callback", Integer.valueOf(this.model.getId()));
            }
        } else {
            for (DownloadRunnable downloadRunnable : (ArrayList) this.downloadRunnableList.clone()) {
                if (downloadRunnable != null) {
                    downloadRunnable.discard();
                }
            }
        }
    }

    @Override // com.liulishuo.filedownloader.download.ProcessCallback
    public void onProgress(long j7) {
        if (this.paused) {
            return;
        }
        this.statusCallback.onProgress(j7);
    }

    @Override // com.liulishuo.filedownloader.download.ProcessCallback
    public void onRetry(Exception exc) {
        if (this.paused) {
            if (FileDownloadLog.NEED_LOG) {
                FileDownloadLog.d(this, "the task[%d] has already been paused, so pass the retry callback", Integer.valueOf(this.model.getId()));
            }
        } else {
            int i7 = this.validRetryTimes;
            int i8 = i7 - 1;
            this.validRetryTimes = i8;
            if (i7 < 0) {
                FileDownloadLog.e(this, "valid retry times is less than 0(%d) for download task(%d)", Integer.valueOf(i8), Integer.valueOf(this.model.getId()));
            }
            this.statusCallback.onRetry(exc, this.validRetryTimes);
        }
    }

    public void pause() {
        this.paused = true;
        DownloadRunnable downloadRunnable = this.singleDownloadRunnable;
        if (downloadRunnable != null) {
            downloadRunnable.pause();
        }
        for (DownloadRunnable downloadRunnable2 : (ArrayList) this.downloadRunnableList.clone()) {
            if (downloadRunnable2 != null) {
                downloadRunnable2.pause();
            }
        }
    }

    public void pending() {
        inspectTaskModelResumeAvailableOnDB(this.database.findConnectionModel(this.model.getId()));
        this.statusCallback.onPending();
    }

    /* JADX WARN: Code duplicated, block: B:122:0x01ca A[Catch: all -> 0x0030, TryCatch #6 {all -> 0x0030, blocks: (B:3:0x0003, B:6:0x0012, B:8:0x001a, B:10:0x001e, B:13:0x0033, B:26:0x0090, B:28:0x0094, B:29:0x0099, B:31:0x009d, B:33:0x00a1, B:44:0x00c9, B:46:0x00e5, B:69:0x0115, B:83:0x014b, B:85:0x014f, B:99:0x0174, B:101:0x0178, B:102:0x017c, B:104:0x0185, B:105:0x0189, B:106:0x018d, B:107:0x01a0, B:120:0x01c4, B:122:0x01ca, B:123:0x01cf, B:108:0x01a1), top: B:154:0x0003, inners: #15, #14, #11 }] */
    /* JADX WARN: Code duplicated, block: B:167:0x01cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x006c  */
    /* JADX WARN: Code duplicated, block: B:19:0x0076  */
    @Override // java.lang.Runnable
    public void run() {
        try {
            Process.setThreadPriority(10);
            if (this.model.getStatus() != 1) {
                if (this.model.getStatus() != -2) {
                    onError(new RuntimeException(FileDownloadUtils.formatString("Task[%d] can't start the download runnable, because its status is %d not %d", Integer.valueOf(this.model.getId()), Byte.valueOf(this.model.getStatus()), (byte) 1)));
                } else if (FileDownloadLog.NEED_LOG) {
                    FileDownloadLog.d(this, "High concurrent cause, start runnable but already paused %d", Integer.valueOf(this.model.getId()));
                }
                this.statusCallback.discardAllMessage();
                if (this.paused) {
                    this.statusCallback.onPausedDirectly();
                } else if (this.error) {
                    this.statusCallback.onErrorDirectly(this.errorException);
                } else {
                    try {
                        this.statusCallback.onCompletedDirectly();
                    } catch (IOException e7) {
                        e = e7;
                        this.statusCallback.onErrorDirectly(e);
                    }
                }
            } else {
                if (!this.paused) {
                    this.statusCallback.onStartThread();
                }
                while (true) {
                    if (this.paused) {
                        if (FileDownloadLog.NEED_LOG) {
                            FileDownloadLog.d(this, "High concurrent cause, start runnable but already paused %d", Integer.valueOf(this.model.getId()));
                        }
                        this.statusCallback.discardAllMessage();
                        if (this.paused) {
                            this.statusCallback.onPausedDirectly();
                        } else if (this.error) {
                            this.statusCallback.onErrorDirectly(this.errorException);
                        } else {
                            try {
                                this.statusCallback.onCompletedDirectly();
                            } catch (IOException e8) {
                                e = e8;
                                this.statusCallback.onErrorDirectly(e);
                            }
                        }
                    } else {
                        try {
                            checkupBeforeConnect();
                            trialConnect();
                            checkupAfterGetFilename();
                            List<ConnectionModel> listFindConnectionModel = this.database.findConnectionModel(this.model.getId());
                            inspectTaskModelResumeAvailableOnDB(listFindConnectionModel);
                            if (this.paused) {
                                this.model.setStatus((byte) -2);
                                this.statusCallback.discardAllMessage();
                                if (this.paused) {
                                    this.statusCallback.onPausedDirectly();
                                } else if (this.error) {
                                    this.statusCallback.onErrorDirectly(this.errorException);
                                } else {
                                    try {
                                        this.statusCallback.onCompletedDirectly();
                                    } catch (IOException e9) {
                                        e = e9;
                                        this.statusCallback.onErrorDirectly(e);
                                    }
                                }
                            } else {
                                long total = this.model.getTotal();
                                handlePreAllocate(total, this.model.getTempFilePath());
                                int iCalcConnectionCount = calcConnectionCount(total);
                                if (iCalcConnectionCount <= 0) {
                                    throw new IllegalAccessException(FileDownloadUtils.formatString("invalid connection count %d, the connection count must be larger than 0", Integer.valueOf(iCalcConnectionCount)));
                                }
                                if (total == 0) {
                                    this.statusCallback.discardAllMessage();
                                    if (this.paused) {
                                        this.statusCallback.onPausedDirectly();
                                    } else if (this.error) {
                                        this.statusCallback.onErrorDirectly(this.errorException);
                                    } else {
                                        try {
                                            this.statusCallback.onCompletedDirectly();
                                        } catch (IOException e10) {
                                            e = e10;
                                            this.statusCallback.onErrorDirectly(e);
                                        }
                                    }
                                } else {
                                    if (!this.paused) {
                                        boolean z6 = iCalcConnectionCount == 1;
                                        this.isSingleConnection = z6;
                                        if (z6) {
                                            realDownloadWithSingleConnection(total);
                                        } else {
                                            this.statusCallback.onMultiConnection();
                                            if (this.isResumeAvailableOnDB) {
                                                realDownloadWithMultiConnectionFromResume(iCalcConnectionCount, listFindConnectionModel);
                                            } else {
                                                realDownloadWithMultiConnectionFromBeginning(total, iCalcConnectionCount);
                                            }
                                        }
                                        this.statusCallback.discardAllMessage();
                                        if (this.paused) {
                                            this.statusCallback.onPausedDirectly();
                                        } else if (this.error) {
                                            this.statusCallback.onErrorDirectly(this.errorException);
                                        } else {
                                            try {
                                                this.statusCallback.onCompletedDirectly();
                                            } catch (IOException e11) {
                                                this.statusCallback.onErrorDirectly(e11);
                                            }
                                        }
                                        this.alive.set(false);
                                        return;
                                    }
                                    this.model.setStatus((byte) -2);
                                    this.statusCallback.discardAllMessage();
                                    if (this.paused) {
                                        this.statusCallback.onPausedDirectly();
                                    } else if (this.error) {
                                        this.statusCallback.onErrorDirectly(this.errorException);
                                    } else {
                                        try {
                                            this.statusCallback.onCompletedDirectly();
                                        } catch (IOException e12) {
                                            e = e12;
                                            this.statusCallback.onErrorDirectly(e);
                                        }
                                    }
                                }
                            }
                        } catch (DiscardSafely unused) {
                            this.statusCallback.discardAllMessage();
                            if (!this.paused) {
                                if (this.error) {
                                    this.statusCallback.onErrorDirectly(this.errorException);
                                } else {
                                    try {
                                        this.statusCallback.onCompletedDirectly();
                                    } catch (IOException e13) {
                                        e = e13;
                                        this.statusCallback.onErrorDirectly(e);
                                    }
                                }
                            }
                        } catch (RetryDirectly unused2) {
                            this.model.setStatus((byte) 5);
                        } catch (FileDownloadGiveUpRetryException e14) {
                            e = e14;
                            if (isRetry(e)) {
                                onRetry(e);
                            } else {
                                onError(e);
                            }
                        } catch (FileDownloadSecurityException e15) {
                            e = e15;
                            if (isRetry(e)) {
                                onRetry(e);
                            } else {
                                onError(e);
                            }
                        } catch (IOException e16) {
                            e = e16;
                            if (isRetry(e)) {
                                onRetry(e);
                            } else {
                                onError(e);
                            }
                        } catch (IllegalAccessException e17) {
                            e = e17;
                            if (isRetry(e)) {
                                onRetry(e);
                            } else {
                                onError(e);
                            }
                        } catch (IllegalArgumentException e18) {
                            e = e18;
                            if (isRetry(e)) {
                                onRetry(e);
                            } else {
                                onError(e);
                            }
                        } catch (InterruptedException e19) {
                            e = e19;
                            if (isRetry(e)) {
                                onRetry(e);
                            } else {
                                onError(e);
                            }
                        }
                    }
                }
            }
            this.alive.set(false);
        } catch (Throwable th) {
            this.statusCallback.discardAllMessage();
            if (this.paused) {
                this.statusCallback.onPausedDirectly();
            } else if (this.error) {
                this.statusCallback.onErrorDirectly(this.errorException);
            } else {
                try {
                    this.statusCallback.onCompletedDirectly();
                } catch (IOException e20) {
                    this.statusCallback.onErrorDirectly(e20);
                }
            }
            this.alive.set(false);
            throw th;
        }
    }

    @Override // com.liulishuo.filedownloader.download.ProcessCallback
    public void syncProgressFromCache() {
        this.database.updateProgress(this.model.getId(), this.model.getSoFar());
    }

    private DownloadLaunchRunnable(FileDownloadModel fileDownloadModel, FileDownloadHeader fileDownloadHeader, IThreadPoolMonitor iThreadPoolMonitor, int i7, int i8, boolean z6, boolean z7, int i9) {
        this.defaultConnectionCount = 5;
        this.isNeedForceDiscardRange = false;
        this.downloadRunnableList = new ArrayList<>(5);
        this.lastCallbackBytes = 0L;
        this.lastCallbackTimestamp = 0L;
        this.lastUpdateBytes = 0L;
        this.lastUpdateTimestamp = 0L;
        this.alive = new AtomicBoolean(true);
        this.paused = false;
        this.isTriedFixRangeNotSatisfiable = false;
        this.model = fileDownloadModel;
        this.userRequestHeader = fileDownloadHeader;
        this.isForceReDownload = z6;
        this.isWifiRequired = z7;
        this.database = CustomComponentHolder.getImpl().getDatabaseInstance();
        this.supportSeek = CustomComponentHolder.getImpl().isSupportSeek();
        this.threadPoolMonitor = iThreadPoolMonitor;
        this.validRetryTimes = i9;
        this.statusCallback = new DownloadStatusCallback(fileDownloadModel, i9, i7, i8);
    }

    private DownloadLaunchRunnable(DownloadStatusCallback downloadStatusCallback, FileDownloadModel fileDownloadModel, FileDownloadHeader fileDownloadHeader, IThreadPoolMonitor iThreadPoolMonitor, int i7, int i8, boolean z6, boolean z7, int i9) {
        this.defaultConnectionCount = 5;
        this.isNeedForceDiscardRange = false;
        this.downloadRunnableList = new ArrayList<>(5);
        this.lastCallbackBytes = 0L;
        this.lastCallbackTimestamp = 0L;
        this.lastUpdateBytes = 0L;
        this.lastUpdateTimestamp = 0L;
        this.alive = new AtomicBoolean(true);
        this.paused = false;
        this.isTriedFixRangeNotSatisfiable = false;
        this.model = fileDownloadModel;
        this.userRequestHeader = fileDownloadHeader;
        this.isForceReDownload = z6;
        this.isWifiRequired = z7;
        this.database = CustomComponentHolder.getImpl().getDatabaseInstance();
        this.supportSeek = CustomComponentHolder.getImpl().isSupportSeek();
        this.threadPoolMonitor = iThreadPoolMonitor;
        this.validRetryTimes = i9;
        this.statusCallback = downloadStatusCallback;
    }
}
