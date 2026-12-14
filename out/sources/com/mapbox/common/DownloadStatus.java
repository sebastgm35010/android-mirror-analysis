package com.mapbox.common;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.RecordUtils;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class DownloadStatus implements Serializable {
    private long downloadId;

    @NonNull
    private DownloadOptions downloadOptions;

    @Nullable
    private DownloadError error;

    @Nullable
    private Expected<HttpRequestError, HttpResponseData> httpResult;
    private long receivedBytes;

    @NonNull
    private DownloadState state;

    @Nullable
    private Long totalBytes;
    private long transferredBytes;

    static {
        BaseMapboxInitializer.init(MapboxSDKCommonInitializerImpl.class);
    }

    public DownloadStatus(long j7, @NonNull DownloadState downloadState, @Nullable DownloadError downloadError, @Nullable Long l6, long j8, long j9, @NonNull DownloadOptions downloadOptions, @Nullable Expected<HttpRequestError, HttpResponseData> expected) {
        this.downloadId = j7;
        this.state = downloadState;
        this.error = downloadError;
        this.totalBytes = l6;
        this.receivedBytes = j8;
        this.transferredBytes = j9;
        this.downloadOptions = downloadOptions;
        this.httpResult = expected;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        DownloadStatus downloadStatus = (DownloadStatus) obj;
        return this.downloadId == downloadStatus.downloadId && Objects.equals(this.state, downloadStatus.state) && Objects.equals(this.error, downloadStatus.error) && Objects.equals(this.totalBytes, downloadStatus.totalBytes) && this.receivedBytes == downloadStatus.receivedBytes && this.transferredBytes == downloadStatus.transferredBytes && Objects.equals(this.downloadOptions, downloadStatus.downloadOptions) && Objects.equals(this.httpResult, downloadStatus.httpResult);
    }

    public long getDownloadId() {
        return this.downloadId;
    }

    @NonNull
    public DownloadOptions getDownloadOptions() {
        return this.downloadOptions;
    }

    @Nullable
    public DownloadError getError() {
        return this.error;
    }

    @Nullable
    public Expected<HttpRequestError, HttpResponseData> getHttpResult() {
        return this.httpResult;
    }

    public long getReceivedBytes() {
        return this.receivedBytes;
    }

    @NonNull
    public DownloadState getState() {
        return this.state;
    }

    @Nullable
    public Long getTotalBytes() {
        return this.totalBytes;
    }

    public long getTransferredBytes() {
        return this.transferredBytes;
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.downloadId), this.state, this.error, this.totalBytes, Long.valueOf(this.receivedBytes), Long.valueOf(this.transferredBytes), this.downloadOptions, this.httpResult);
    }

    public void setDownloadId(long j7) {
        this.downloadId = j7;
    }

    public void setDownloadOptions(@NonNull DownloadOptions downloadOptions) {
        this.downloadOptions = downloadOptions;
    }

    public void setError(@Nullable DownloadError downloadError) {
        this.error = downloadError;
    }

    public void setHttpResult(@Nullable Expected<HttpRequestError, HttpResponseData> expected) {
        this.httpResult = expected;
    }

    public void setReceivedBytes(long j7) {
        this.receivedBytes = j7;
    }

    public void setState(@NonNull DownloadState downloadState) {
        this.state = downloadState;
    }

    public void setTotalBytes(@Nullable Long l6) {
        this.totalBytes = l6;
    }

    public void setTransferredBytes(long j7) {
        this.transferredBytes = j7;
    }

    public String toString() {
        return "[downloadId: " + RecordUtils.fieldToString(Long.valueOf(this.downloadId)) + ", state: " + RecordUtils.fieldToString(this.state) + ", error: " + RecordUtils.fieldToString(this.error) + ", totalBytes: " + RecordUtils.fieldToString(this.totalBytes) + ", receivedBytes: " + RecordUtils.fieldToString(Long.valueOf(this.receivedBytes)) + ", transferredBytes: " + RecordUtils.fieldToString(Long.valueOf(this.transferredBytes)) + ", downloadOptions: " + RecordUtils.fieldToString(this.downloadOptions) + ", httpResult: " + RecordUtils.fieldToString(this.httpResult) + "]";
    }

    public DownloadStatus(@Nullable DownloadError downloadError, @Nullable Long l6, @NonNull DownloadOptions downloadOptions, @Nullable Expected<HttpRequestError, HttpResponseData> expected) {
        this.error = downloadError;
        this.totalBytes = l6;
        this.downloadOptions = downloadOptions;
        this.httpResult = expected;
        this.downloadId = 0L;
        this.state = DownloadState.PENDING;
        this.receivedBytes = 0L;
        this.transferredBytes = 0L;
    }
}
