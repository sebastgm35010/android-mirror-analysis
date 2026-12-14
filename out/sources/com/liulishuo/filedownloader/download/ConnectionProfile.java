package com.liulishuo.filedownloader.download;

import com.google.api.client.http.HttpMethods;
import com.google.common.net.HttpHeaders;
import com.liulishuo.filedownloader.connection.FileDownloadConnection;
import com.liulishuo.filedownloader.util.FileDownloadProperties;
import com.liulishuo.filedownloader.util.FileDownloadUtils;
import java.net.ProtocolException;

/* JADX INFO: loaded from: classes5.dex */
public class ConnectionProfile {
    static final int RANGE_INFINITE = -1;
    final long contentLength;
    final long currentOffset;
    final long endOffset;
    private final boolean isForceNoRange;
    private final boolean isTrialConnect;
    final long startOffset;

    public static class ConnectionProfileBuild {
        public static ConnectionProfile buildBeginToEndConnectionProfile(long j7) {
            return new ConnectionProfile(0L, 0L, -1L, j7);
        }

        public static ConnectionProfile buildConnectionProfile(long j7, long j8, long j9, long j10) {
            return new ConnectionProfile(j7, j8, j9, j10);
        }

        public static ConnectionProfile buildToEndConnectionProfile(long j7, long j8, long j9) {
            return new ConnectionProfile(j7, j8, -1L, j9);
        }

        public static ConnectionProfile buildTrialConnectionProfile() {
            return new ConnectionProfile();
        }

        public static ConnectionProfile buildTrialConnectionProfileNoRange() {
            return new ConnectionProfile(0L, 0L, 0L, 0L, true);
        }
    }

    public void processProfile(FileDownloadConnection fileDownloadConnection) throws ProtocolException {
        if (this.isForceNoRange) {
            return;
        }
        if (this.isTrialConnect && FileDownloadProperties.getImpl().trialConnectionHeadMethod) {
            fileDownloadConnection.setRequestMethod(HttpMethods.HEAD);
        }
        fileDownloadConnection.addHeader(HttpHeaders.RANGE, this.endOffset == -1 ? FileDownloadUtils.formatString("bytes=%d-", Long.valueOf(this.currentOffset)) : FileDownloadUtils.formatString("bytes=%d-%d", Long.valueOf(this.currentOffset), Long.valueOf(this.endOffset)));
    }

    public String toString() {
        return FileDownloadUtils.formatString("range[%d, %d) current offset[%d]", Long.valueOf(this.startOffset), Long.valueOf(this.endOffset), Long.valueOf(this.currentOffset));
    }

    private ConnectionProfile() {
        this.startOffset = 0L;
        this.currentOffset = 0L;
        this.endOffset = 0L;
        this.contentLength = 0L;
        this.isForceNoRange = false;
        this.isTrialConnect = true;
    }

    private ConnectionProfile(long j7, long j8, long j9, long j10) {
        this(j7, j8, j9, j10, false);
    }

    private ConnectionProfile(long j7, long j8, long j9, long j10, boolean z6) {
        if ((j7 == 0 && j9 == 0) || !z6) {
            this.startOffset = j7;
            this.currentOffset = j8;
            this.endOffset = j9;
            this.contentLength = j10;
            this.isForceNoRange = z6;
            this.isTrialConnect = false;
            return;
        }
        throw new IllegalArgumentException();
    }
}
