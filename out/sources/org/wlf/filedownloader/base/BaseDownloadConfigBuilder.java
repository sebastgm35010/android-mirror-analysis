package org.wlf.filedownloader.base;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes8.dex */
public class BaseDownloadConfigBuilder {
    public static final int DEFAULT_CONNECT_TIMEOUT = 15000;
    public static final int DEFAULT_RETRY_DOWNLOAD_TIMES = 0;
    public static final int MAX_CONNECT_TIMEOUT = 120000;
    public static final int MAX_RETRY_DOWNLOAD_TIMES = 10;
    public static final int MIN_CONNECT_TIMEOUT = 5000;
    protected int mRetryDownloadTimes = 0;
    protected int mConnectTimeout = 15000;

    @NonNull
    public BaseDownloadConfigBuilder configConnectTimeout(int i7) {
        if (i7 >= 5000 && i7 <= 120000) {
            this.mConnectTimeout = i7;
        } else if (i7 > 120000) {
            this.mConnectTimeout = MAX_CONNECT_TIMEOUT;
        } else if (i7 < 5000) {
            this.mConnectTimeout = 5000;
        } else {
            WLFLog.i(getClass().getSimpleName(), "configConnectTimeout 配置连接超时时间失败，connectTimeout：" + i7);
        }
        return this;
    }

    @NonNull
    public BaseDownloadConfigBuilder configRetryDownloadTimes(int i7) {
        if (i7 >= 0 && i7 <= 10) {
            this.mRetryDownloadTimes = i7;
        } else if (i7 > 10) {
            this.mRetryDownloadTimes = 10;
        } else if (i7 < 0) {
            this.mRetryDownloadTimes = 0;
        } else {
            WLFLog.i(getClass().getSimpleName(), "configRetryDownloadTimes 配置下载失败重试次数失败，retryDownloadTimes：" + i7);
        }
        return this;
    }
}
