package com.liulishuo.filedownloader.download;

import android.os.SystemClock;
import com.liulishuo.filedownloader.connection.FileDownloadConnection;
import com.liulishuo.filedownloader.database.FileDownloadDatabase;
import com.liulishuo.filedownloader.exception.FileDownloadGiveUpRetryException;
import com.liulishuo.filedownloader.exception.FileDownloadNetworkPolicyException;
import com.liulishuo.filedownloader.stream.FileDownloadOutputStream;
import com.liulishuo.filedownloader.util.FileDownloadLog;
import com.liulishuo.filedownloader.util.FileDownloadUtils;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public class FetchDataTask {
    static final int BUFFER_SIZE = 4096;
    private final ProcessCallback callback;
    private final FileDownloadConnection connection;
    private final int connectionIndex;
    private final long contentLength;
    long currentOffset;
    private final FileDownloadDatabase database;
    private final int downloadId;
    private final long endOffset;
    private final DownloadRunnable hostRunnable;
    private final boolean isWifiRequired;
    private volatile long lastSyncBytes;
    private volatile long lastSyncTimestamp;
    private FileDownloadOutputStream outputStream;
    private final String path;
    private volatile boolean paused;
    private final long startOffset;

    public static class Builder {
        ProcessCallback callback;
        FileDownloadConnection connection;
        Integer connectionIndex;
        ConnectionProfile connectionProfile;
        Integer downloadId;
        DownloadRunnable downloadRunnable;
        Boolean isWifiRequired;
        String path;

        public FetchDataTask build() throws IllegalArgumentException {
            FileDownloadConnection fileDownloadConnection;
            ConnectionProfile connectionProfile;
            Integer num;
            if (this.isWifiRequired == null || (fileDownloadConnection = this.connection) == null || (connectionProfile = this.connectionProfile) == null || this.callback == null || this.path == null || (num = this.downloadId) == null || this.connectionIndex == null) {
                throw new IllegalArgumentException();
            }
            return new FetchDataTask(fileDownloadConnection, connectionProfile, this.downloadRunnable, num.intValue(), this.connectionIndex.intValue(), this.isWifiRequired.booleanValue(), this.callback, this.path);
        }

        public Builder setCallback(ProcessCallback processCallback) {
            this.callback = processCallback;
            return this;
        }

        public Builder setConnection(FileDownloadConnection fileDownloadConnection) {
            this.connection = fileDownloadConnection;
            return this;
        }

        public Builder setConnectionIndex(int i7) {
            this.connectionIndex = Integer.valueOf(i7);
            return this;
        }

        public Builder setConnectionProfile(ConnectionProfile connectionProfile) {
            this.connectionProfile = connectionProfile;
            return this;
        }

        public Builder setDownloadId(int i7) {
            this.downloadId = Integer.valueOf(i7);
            return this;
        }

        public Builder setHost(DownloadRunnable downloadRunnable) {
            this.downloadRunnable = downloadRunnable;
            return this;
        }

        public Builder setPath(String str) {
            this.path = str;
            return this;
        }

        public Builder setWifiRequired(boolean z6) {
            this.isWifiRequired = Boolean.valueOf(z6);
            return this;
        }
    }

    private void checkAndSync() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (FileDownloadUtils.isNeedSync(this.currentOffset - this.lastSyncBytes, jElapsedRealtime - this.lastSyncTimestamp)) {
            sync();
            this.lastSyncBytes = this.currentOffset;
            this.lastSyncTimestamp = jElapsedRealtime;
        }
    }

    private void sync() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        try {
            this.outputStream.flushAndSync();
            int i7 = this.connectionIndex;
            if (i7 >= 0) {
                this.database.updateConnectionModel(this.downloadId, i7, this.currentOffset);
            } else {
                this.callback.syncProgressFromCache();
            }
            if (FileDownloadLog.NEED_LOG) {
                FileDownloadLog.d(this, "require flushAndSync id[%d] index[%d] offset[%d], consume[%d]", Integer.valueOf(this.downloadId), Integer.valueOf(this.connectionIndex), Long.valueOf(this.currentOffset), Long.valueOf(SystemClock.uptimeMillis() - jUptimeMillis));
            }
        } catch (IOException e7) {
            if (FileDownloadLog.NEED_LOG) {
                FileDownloadLog.d(this, "Because of the system cannot guarantee that all the buffers have been synchronized with physical media, or write to filefailed, we just not flushAndSync process to database too %s", e7);
            }
        }
    }

    public void pause() {
        this.paused = true;
    }

    public void run() throws Throwable {
        FileDownloadOutputStream fileDownloadOutputStreamCreateOutputStream;
        if (this.paused) {
            return;
        }
        long jFindContentLength = FileDownloadUtils.findContentLength(this.connectionIndex, this.connection);
        if (jFindContentLength == -1) {
            jFindContentLength = FileDownloadUtils.findContentLengthFromContentRange(this.connection);
        }
        if (jFindContentLength == 0) {
            throw new FileDownloadGiveUpRetryException(FileDownloadUtils.formatString("there isn't any content need to download on %d-%d with the content-length is 0", Integer.valueOf(this.downloadId), Integer.valueOf(this.connectionIndex)));
        }
        long j7 = this.contentLength;
        if (j7 > 0 && jFindContentLength != j7) {
            throw new FileDownloadGiveUpRetryException(FileDownloadUtils.formatString("require %s with contentLength(%d), but the backend response contentLength is %d on downloadId[%d]-connectionIndex[%d], please ask your backend dev to fix such problem.", this.endOffset == -1 ? FileDownloadUtils.formatString("range[%d-)", Long.valueOf(this.currentOffset)) : FileDownloadUtils.formatString("range[%d-%d)", Long.valueOf(this.currentOffset), Long.valueOf(this.endOffset)), Long.valueOf(this.contentLength), Long.valueOf(jFindContentLength), Integer.valueOf(this.downloadId), Integer.valueOf(this.connectionIndex)));
        }
        long j8 = this.currentOffset;
        InputStream inputStream = null;
        try {
            boolean zIsSupportSeek = CustomComponentHolder.getImpl().isSupportSeek();
            if (this.hostRunnable != null && !zIsSupportSeek) {
                throw new IllegalAccessException("can't using multi-download when the output stream can't support seek");
            }
            fileDownloadOutputStreamCreateOutputStream = FileDownloadUtils.createOutputStream(this.path);
            try {
                this.outputStream = fileDownloadOutputStreamCreateOutputStream;
                if (zIsSupportSeek) {
                    fileDownloadOutputStreamCreateOutputStream.seek(this.currentOffset);
                }
                if (FileDownloadLog.NEED_LOG) {
                    FileDownloadLog.d(this, "start fetch(%d): range [%d, %d), seek to[%d]", Integer.valueOf(this.connectionIndex), Long.valueOf(this.startOffset), Long.valueOf(this.endOffset), Long.valueOf(this.currentOffset));
                }
                inputStream = this.connection.getInputStream();
                byte[] bArr = new byte[4096];
                if (this.paused) {
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e7) {
                            e7.printStackTrace();
                        }
                    }
                    if (fileDownloadOutputStreamCreateOutputStream != null) {
                        try {
                            sync();
                        } catch (Throwable th) {
                            try {
                                fileDownloadOutputStreamCreateOutputStream.close();
                            } catch (IOException e8) {
                                e8.printStackTrace();
                            }
                            throw th;
                        }
                    }
                    if (fileDownloadOutputStreamCreateOutputStream != null) {
                        try {
                            fileDownloadOutputStreamCreateOutputStream.close();
                            return;
                        } catch (IOException e9) {
                            e9.printStackTrace();
                            return;
                        }
                    }
                    return;
                }
                while (true) {
                    int i7 = inputStream.read(bArr);
                    if (i7 == -1) {
                        try {
                            inputStream.close();
                        } catch (IOException e10) {
                            e10.printStackTrace();
                        }
                        if (fileDownloadOutputStreamCreateOutputStream != null) {
                            try {
                                sync();
                            } catch (Throwable th2) {
                                try {
                                    fileDownloadOutputStreamCreateOutputStream.close();
                                } catch (IOException e11) {
                                    e11.printStackTrace();
                                }
                                throw th2;
                            }
                        }
                        if (fileDownloadOutputStreamCreateOutputStream != null) {
                            try {
                                fileDownloadOutputStreamCreateOutputStream.close();
                            } catch (IOException e12) {
                                e12.printStackTrace();
                            }
                        }
                        long j9 = this.currentOffset - j8;
                        if (jFindContentLength != -1 && jFindContentLength != j9) {
                            throw new FileDownloadGiveUpRetryException(FileDownloadUtils.formatString("fetched length[%d] != content length[%d], range[%d, %d) offset[%d] fetch begin offset[%d]", Long.valueOf(j9), Long.valueOf(jFindContentLength), Long.valueOf(this.startOffset), Long.valueOf(this.endOffset), Long.valueOf(this.currentOffset), Long.valueOf(j8)));
                        }
                        this.callback.onCompleted(this.hostRunnable, this.startOffset, this.endOffset);
                        return;
                    }
                    fileDownloadOutputStreamCreateOutputStream.write(bArr, 0, i7);
                    long j10 = i7;
                    this.currentOffset += j10;
                    this.callback.onProgress(j10);
                    checkAndSync();
                    if (this.paused) {
                        try {
                            inputStream.close();
                        } catch (IOException e13) {
                            e13.printStackTrace();
                        }
                        try {
                            sync();
                            try {
                                return;
                            } catch (IOException e14) {
                                return;
                            }
                        } finally {
                            try {
                                fileDownloadOutputStreamCreateOutputStream.close();
                            } catch (IOException e15) {
                                e15.printStackTrace();
                            }
                        }
                    }
                    if (this.isWifiRequired && FileDownloadUtils.isNetworkNotOnWifiType()) {
                        throw new FileDownloadNetworkPolicyException();
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e16) {
                        e16.printStackTrace();
                    }
                }
                if (fileDownloadOutputStreamCreateOutputStream != null) {
                    try {
                        sync();
                    } catch (Throwable th4) {
                        try {
                            fileDownloadOutputStreamCreateOutputStream.close();
                        } catch (IOException e17) {
                            e17.printStackTrace();
                        }
                        throw th4;
                    }
                }
                if (fileDownloadOutputStreamCreateOutputStream == null) {
                    throw th;
                }
                try {
                    fileDownloadOutputStreamCreateOutputStream.close();
                    throw th;
                } catch (IOException e18) {
                    e18.printStackTrace();
                    throw th;
                }
            }
        } catch (Throwable th5) {
            th = th5;
            fileDownloadOutputStreamCreateOutputStream = null;
        }
    }

    private FetchDataTask(FileDownloadConnection fileDownloadConnection, ConnectionProfile connectionProfile, DownloadRunnable downloadRunnable, int i7, int i8, boolean z6, ProcessCallback processCallback, String str) {
        this.lastSyncBytes = 0L;
        this.lastSyncTimestamp = 0L;
        this.callback = processCallback;
        this.path = str;
        this.connection = fileDownloadConnection;
        this.isWifiRequired = z6;
        this.hostRunnable = downloadRunnable;
        this.connectionIndex = i8;
        this.downloadId = i7;
        this.database = CustomComponentHolder.getImpl().getDatabaseInstance();
        this.startOffset = connectionProfile.startOffset;
        this.endOffset = connectionProfile.endOffset;
        this.currentOffset = connectionProfile.currentOffset;
        this.contentLength = connectionProfile.contentLength;
    }
}
