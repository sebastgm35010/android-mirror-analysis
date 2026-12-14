package com.liulishuo.filedownloader.download;

import android.os.Process;
import com.liulishuo.filedownloader.connection.FileDownloadConnection;
import com.liulishuo.filedownloader.database.FileDownloadDatabase;
import com.liulishuo.filedownloader.exception.FileDownloadGiveUpRetryException;
import com.liulishuo.filedownloader.model.ConnectionModel;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.util.FileDownloadLog;
import com.liulishuo.filedownloader.util.FileDownloadUtils;
import java.io.IOException;
import java.net.SocketException;

/* JADX INFO: loaded from: classes5.dex */
public class DownloadRunnable implements Runnable {
    private final ProcessCallback callback;
    private final ConnectTask connectTask;
    final int connectionIndex;
    private final int downloadId;
    private FetchDataTask fetchDataTask;
    private final boolean isWifiRequired;
    private final String path;
    private volatile boolean paused;

    public static class Builder {
        private ProcessCallback callback;
        private final ConnectTask.Builder connectTaskBuilder = new ConnectTask.Builder();
        private Integer connectionIndex;
        private Boolean isWifiRequired;
        private String path;

        public DownloadRunnable build() {
            if (this.callback == null || this.path == null || this.isWifiRequired == null || this.connectionIndex == null) {
                throw new IllegalArgumentException(FileDownloadUtils.formatString("%s %s %B", this.callback, this.path, this.isWifiRequired));
            }
            ConnectTask connectTaskBuild = this.connectTaskBuilder.build();
            return new DownloadRunnable(connectTaskBuild.downloadId, this.connectionIndex.intValue(), connectTaskBuild, this.callback, this.isWifiRequired.booleanValue(), this.path);
        }

        DownloadRunnable buildForTest(ConnectTask connectTask) {
            return new DownloadRunnable(connectTask.downloadId, 0, connectTask, this.callback, false, "");
        }

        public Builder setCallback(ProcessCallback processCallback) {
            this.callback = processCallback;
            return this;
        }

        public Builder setConnectionIndex(Integer num) {
            this.connectionIndex = num;
            return this;
        }

        public Builder setConnectionModel(ConnectionProfile connectionProfile) {
            this.connectTaskBuilder.setConnectionProfile(connectionProfile);
            return this;
        }

        public Builder setEtag(String str) {
            this.connectTaskBuilder.setEtag(str);
            return this;
        }

        public Builder setHeader(FileDownloadHeader fileDownloadHeader) {
            this.connectTaskBuilder.setHeader(fileDownloadHeader);
            return this;
        }

        public Builder setId(int i7) {
            this.connectTaskBuilder.setDownloadId(i7);
            return this;
        }

        public Builder setPath(String str) {
            this.path = str;
            return this;
        }

        public Builder setUrl(String str) {
            this.connectTaskBuilder.setUrl(str);
            return this;
        }

        public Builder setWifiRequired(boolean z6) {
            this.isWifiRequired = Boolean.valueOf(z6);
            return this;
        }
    }

    private long getDownloadedOffset() {
        FileDownloadDatabase databaseInstance = CustomComponentHolder.getImpl().getDatabaseInstance();
        if (this.connectionIndex < 0) {
            FileDownloadModel fileDownloadModelFind = databaseInstance.find(this.downloadId);
            if (fileDownloadModelFind != null) {
                return fileDownloadModelFind.getSoFar();
            }
            return 0L;
        }
        for (ConnectionModel connectionModel : databaseInstance.findConnectionModel(this.downloadId)) {
            if (connectionModel.getIndex() == this.connectionIndex) {
                return connectionModel.getCurrentOffset();
            }
        }
        return 0L;
    }

    public void discard() {
        pause();
    }

    public void pause() {
        this.paused = true;
        FetchDataTask fetchDataTask = this.fetchDataTask;
        if (fetchDataTask != null) {
            fetchDataTask.pause();
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0109  */
    /* JADX WARN: Code duplicated, block: B:56:0x010b A[Catch: all -> 0x0052, TryCatch #7 {all -> 0x0052, blocks: (B:3:0x0010, B:8:0x001a, B:10:0x002c, B:26:0x0068, B:27:0x009a, B:28:0x009b, B:32:0x00a8, B:34:0x00e5, B:53:0x0101, B:56:0x010b, B:58:0x010f, B:61:0x0120, B:63:0x0124, B:65:0x012e, B:66:0x0133, B:70:0x0140), top: B:77:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0124 A[Catch: all -> 0x0052, TryCatch #7 {all -> 0x0052, blocks: (B:3:0x0010, B:8:0x001a, B:10:0x002c, B:26:0x0068, B:27:0x009a, B:28:0x009b, B:32:0x00a8, B:34:0x00e5, B:53:0x0101, B:56:0x010b, B:58:0x010f, B:61:0x0120, B:63:0x0124, B:65:0x012e, B:66:0x0133, B:70:0x0140), top: B:77:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x012e A[Catch: all -> 0x0052, TryCatch #7 {all -> 0x0052, blocks: (B:3:0x0010, B:8:0x001a, B:10:0x002c, B:26:0x0068, B:27:0x009a, B:28:0x009b, B:32:0x00a8, B:34:0x00e5, B:53:0x0101, B:56:0x010b, B:58:0x010f, B:61:0x0120, B:63:0x0124, B:65:0x012e, B:66:0x0133, B:70:0x0140), top: B:77:0x0010 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x013a  */
    /* JADX WARN: Code duplicated, block: B:88:0x0140 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x013d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    public void run() {
        boolean z6;
        Exception e7;
        long downloadedOffset;
        Process.setThreadPriority(10);
        long j7 = this.connectTask.getProfile().currentOffset;
        FileDownloadConnection fileDownloadConnectionConnect = null;
        boolean z7 = false;
        while (!this.paused) {
            try {
                try {
                    try {
                        fileDownloadConnectionConnect = this.connectTask.connect();
                        int responseCode = fileDownloadConnectionConnect.getResponseCode();
                        z6 = true;
                        if (FileDownloadLog.NEED_LOG) {
                            FileDownloadLog.d(this, "the connection[%d] for %d, is connected %s with code[%d]", Integer.valueOf(this.connectionIndex), Integer.valueOf(this.downloadId), this.connectTask.getProfile(), Integer.valueOf(responseCode));
                        }
                        if (responseCode != 206 && responseCode != 200) {
                            throw new SocketException(FileDownloadUtils.formatString("Connection failed with request[%s] response[%s] http-state[%d] on task[%d-%d], which is changed after verify connection, so please try again.", this.connectTask.getRequestHeader(), fileDownloadConnectionConnect.getResponseHeaderFields(), Integer.valueOf(responseCode), Integer.valueOf(this.downloadId), Integer.valueOf(this.connectionIndex)));
                        }
                        try {
                            FetchDataTask.Builder builder = new FetchDataTask.Builder();
                            if (this.paused) {
                                fileDownloadConnectionConnect.ending();
                                return;
                            }
                            FetchDataTask fetchDataTaskBuild = builder.setDownloadId(this.downloadId).setConnectionIndex(this.connectionIndex).setCallback(this.callback).setHost(this).setWifiRequired(this.isWifiRequired).setConnection(fileDownloadConnectionConnect).setConnectionProfile(this.connectTask.getProfile()).setPath(this.path).build();
                            this.fetchDataTask = fetchDataTaskBuild;
                            fetchDataTaskBuild.run();
                            if (this.paused) {
                                this.fetchDataTask.pause();
                            }
                        } catch (FileDownloadGiveUpRetryException e8) {
                            e7 = e8;
                            if (!this.callback.isRetry(e7)) {
                                if (z6) {
                                }
                                if (this.fetchDataTask != null) {
                                    downloadedOffset = getDownloadedOffset();
                                    if (downloadedOffset > 0) {
                                        this.connectTask.updateConnectionProfile(downloadedOffset);
                                    }
                                }
                                this.callback.onRetry(e7);
                                if (fileDownloadConnectionConnect != null) {
                                    fileDownloadConnectionConnect.ending();
                                }
                                z7 = z6;
                            } else {
                                this.callback.onError(e7);
                                if (fileDownloadConnectionConnect == null) {
                                    return;
                                }
                            }
                        } catch (IOException e9) {
                            e7 = e9;
                            if (!this.callback.isRetry(e7)) {
                                if (z6) {
                                }
                                if (this.fetchDataTask != null) {
                                    downloadedOffset = getDownloadedOffset();
                                    if (downloadedOffset > 0) {
                                        this.connectTask.updateConnectionProfile(downloadedOffset);
                                    }
                                }
                                this.callback.onRetry(e7);
                                if (fileDownloadConnectionConnect != null) {
                                    fileDownloadConnectionConnect.ending();
                                }
                                z7 = z6;
                            } else {
                                this.callback.onError(e7);
                                if (fileDownloadConnectionConnect == null) {
                                    return;
                                }
                            }
                        } catch (IllegalAccessException e10) {
                            e7 = e10;
                            if (!this.callback.isRetry(e7)) {
                                if (z6) {
                                }
                                if (this.fetchDataTask != null) {
                                    downloadedOffset = getDownloadedOffset();
                                    if (downloadedOffset > 0) {
                                        this.connectTask.updateConnectionProfile(downloadedOffset);
                                    }
                                }
                                this.callback.onRetry(e7);
                                if (fileDownloadConnectionConnect != null) {
                                    fileDownloadConnectionConnect.ending();
                                }
                                z7 = z6;
                            } else {
                                this.callback.onError(e7);
                                if (fileDownloadConnectionConnect == null) {
                                    return;
                                }
                            }
                        } catch (IllegalArgumentException e11) {
                            e7 = e11;
                            if (!this.callback.isRetry(e7)) {
                                if (z6) {
                                }
                                if (this.fetchDataTask != null) {
                                    downloadedOffset = getDownloadedOffset();
                                    if (downloadedOffset > 0) {
                                        this.connectTask.updateConnectionProfile(downloadedOffset);
                                    }
                                }
                                this.callback.onRetry(e7);
                                if (fileDownloadConnectionConnect != null) {
                                    fileDownloadConnectionConnect.ending();
                                }
                                z7 = z6;
                            } else {
                                this.callback.onError(e7);
                                if (fileDownloadConnectionConnect == null) {
                                    return;
                                }
                            }
                        }
                    } catch (FileDownloadGiveUpRetryException e12) {
                        e7 = e12;
                        z6 = false;
                        if (!this.callback.isRetry(e7)) {
                            this.callback.onError(e7);
                            if (fileDownloadConnectionConnect == null) {
                                return;
                            }
                        } else if (z6 || this.fetchDataTask != null) {
                            if (this.fetchDataTask != null) {
                                downloadedOffset = getDownloadedOffset();
                                if (downloadedOffset > 0) {
                                    this.connectTask.updateConnectionProfile(downloadedOffset);
                                }
                            }
                            this.callback.onRetry(e7);
                            if (fileDownloadConnectionConnect != null) {
                                fileDownloadConnectionConnect.ending();
                            }
                            z7 = z6;
                        } else {
                            FileDownloadLog.w(this, "it is valid to retry and connection is valid but create fetch-data-task failed, so give up directly with %s", e7);
                            this.callback.onError(e7);
                            if (fileDownloadConnectionConnect == null) {
                                return;
                            }
                        }
                        fileDownloadConnectionConnect.ending();
                        return;
                    } catch (IOException e13) {
                        e7 = e13;
                        z6 = false;
                        if (!this.callback.isRetry(e7)) {
                            if (z6) {
                            }
                            if (this.fetchDataTask != null) {
                                downloadedOffset = getDownloadedOffset();
                                if (downloadedOffset > 0) {
                                    this.connectTask.updateConnectionProfile(downloadedOffset);
                                }
                            }
                            this.callback.onRetry(e7);
                            if (fileDownloadConnectionConnect != null) {
                                fileDownloadConnectionConnect.ending();
                            }
                            z7 = z6;
                        } else {
                            this.callback.onError(e7);
                            if (fileDownloadConnectionConnect == null) {
                                return;
                            }
                        }
                        fileDownloadConnectionConnect.ending();
                        return;
                    } catch (IllegalAccessException e14) {
                        e7 = e14;
                        z6 = false;
                        if (!this.callback.isRetry(e7)) {
                            if (z6) {
                            }
                            if (this.fetchDataTask != null) {
                                downloadedOffset = getDownloadedOffset();
                                if (downloadedOffset > 0) {
                                    this.connectTask.updateConnectionProfile(downloadedOffset);
                                }
                            }
                            this.callback.onRetry(e7);
                            if (fileDownloadConnectionConnect != null) {
                                fileDownloadConnectionConnect.ending();
                            }
                            z7 = z6;
                        } else {
                            this.callback.onError(e7);
                            if (fileDownloadConnectionConnect == null) {
                                return;
                            }
                        }
                        fileDownloadConnectionConnect.ending();
                        return;
                    } catch (IllegalArgumentException e15) {
                        e7 = e15;
                        z6 = false;
                        if (!this.callback.isRetry(e7)) {
                            if (z6) {
                            }
                            if (this.fetchDataTask != null) {
                                downloadedOffset = getDownloadedOffset();
                                if (downloadedOffset > 0) {
                                    this.connectTask.updateConnectionProfile(downloadedOffset);
                                }
                            }
                            this.callback.onRetry(e7);
                            if (fileDownloadConnectionConnect != null) {
                                fileDownloadConnectionConnect.ending();
                            }
                            z7 = z6;
                        } else {
                            this.callback.onError(e7);
                            if (fileDownloadConnectionConnect == null) {
                                return;
                            }
                        }
                        fileDownloadConnectionConnect.ending();
                        return;
                    }
                } catch (Throwable th) {
                    if (fileDownloadConnectionConnect != null) {
                        fileDownloadConnectionConnect.ending();
                    }
                    throw th;
                }
            } catch (FileDownloadGiveUpRetryException | IOException | IllegalAccessException | IllegalArgumentException e16) {
                z6 = z7;
                e7 = e16;
            }
            fileDownloadConnectionConnect.ending();
            return;
        }
        if (fileDownloadConnectionConnect != null) {
            fileDownloadConnectionConnect.ending();
        }
    }

    private DownloadRunnable(int i7, int i8, ConnectTask connectTask, ProcessCallback processCallback, boolean z6, String str) {
        this.downloadId = i7;
        this.connectionIndex = i8;
        this.paused = false;
        this.callback = processCallback;
        this.path = str;
        this.connectTask = connectTask;
        this.isWifiRequired = z6;
    }
}
