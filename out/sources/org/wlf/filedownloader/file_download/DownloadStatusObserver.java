package org.wlf.filedownloader.file_download;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import org.wlf.filedownloader.DownloadFileInfo;
import org.wlf.filedownloader.DownloadStatusConfiguration;
import org.wlf.filedownloader.base.WLFLog;
import org.wlf.filedownloader.listener.OnFileDownloadStatusListener;
import org.wlf.filedownloader.listener.OnRetryableFileDownloadStatusListener;
import org.wlf.filedownloader.util.CollectionUtil;
import org.wlf.filedownloader.util.DownloadFileUtil;
import org.wlf.filedownloader.util.UrlUtil;

/* JADX INFO: loaded from: classes8.dex */
class DownloadStatusObserver implements OnRetryableFileDownloadStatusListener {
    private static final String TAG = "DownloadStatusObserver";

    @NonNull
    private Collection<DownloadStatusListenerInfo> mDownloadStatusListenerInfos = Collections.synchronizedCollection(new ArrayList());

    private static class DownloadStatusListenerInfo {
        private DownloadStatusConfiguration mDownloadStatusConfiguration;
        private OnFileDownloadStatusListener mListener;

        public DownloadStatusListenerInfo(DownloadStatusConfiguration downloadStatusConfiguration, OnFileDownloadStatusListener onFileDownloadStatusListener) {
            this.mDownloadStatusConfiguration = downloadStatusConfiguration;
            this.mListener = onFileDownloadStatusListener;
        }
    }

    DownloadStatusObserver() {
    }

    private void notifyStatusCompleted(@Nullable DownloadFileInfo downloadFileInfo, OnFileDownloadStatusListener onFileDownloadStatusListener) {
        OnFileDownloadStatusListener.MainThreadHelper.onFileDownloadStatusCompleted(downloadFileInfo, onFileDownloadStatusListener);
        String url = downloadFileInfo != null ? downloadFileInfo.getUrl() : "unknown";
        WLFLog.i(TAG, "file-downloader-listener notifyStatusCompleted，url:" + url);
    }

    private void notifyStatusDownloading(@Nullable DownloadFileInfo downloadFileInfo, float f7, long j7, OnFileDownloadStatusListener onFileDownloadStatusListener) {
        OnFileDownloadStatusListener.MainThreadHelper.onFileDownloadStatusDownloading(downloadFileInfo, f7, j7, onFileDownloadStatusListener);
        String url = downloadFileInfo != null ? downloadFileInfo.getUrl() : "unknown";
        WLFLog.i(TAG, "file-downloader-listener notifyStatusDownloading, url:" + url);
    }

    private void notifyStatusFailed(String str, @Nullable DownloadFileInfo downloadFileInfo, @Nullable OnFileDownloadStatusListener.FileDownloadStatusFailReason fileDownloadStatusFailReason, OnFileDownloadStatusListener onFileDownloadStatusListener) {
        OnFileDownloadStatusListener.MainThreadHelper.onFileDownloadStatusFailed(str, downloadFileInfo, fileDownloadStatusFailReason, onFileDownloadStatusListener);
        String url = downloadFileInfo != null ? downloadFileInfo.getUrl() : "unknown";
        String message = fileDownloadStatusFailReason != null ? fileDownloadStatusFailReason.getMessage() : "unknown";
        WLFLog.i(TAG, "file-downloader-listener notifyStatusFailed, url: " + str + "，downloadFileUrl：" + url + "，reason：" + message);
    }

    private void notifyStatusPaused(@Nullable DownloadFileInfo downloadFileInfo, OnFileDownloadStatusListener onFileDownloadStatusListener) {
        OnFileDownloadStatusListener.MainThreadHelper.onFileDownloadStatusPaused(downloadFileInfo, onFileDownloadStatusListener);
        String url = downloadFileInfo != null ? downloadFileInfo.getUrl() : "unknown";
        WLFLog.i(TAG, "file-downloader-listener notifyStatusPaused, url:" + url);
    }

    private void notifyStatusPrepared(@Nullable DownloadFileInfo downloadFileInfo, OnFileDownloadStatusListener onFileDownloadStatusListener) {
        OnFileDownloadStatusListener.MainThreadHelper.onFileDownloadStatusPrepared(downloadFileInfo, onFileDownloadStatusListener);
        String url = downloadFileInfo != null ? downloadFileInfo.getUrl() : "unknown";
        WLFLog.i(TAG, "file-downloader-listener notifyStatusPrepared, url:" + url);
    }

    private void notifyStatusPreparing(@Nullable DownloadFileInfo downloadFileInfo, OnFileDownloadStatusListener onFileDownloadStatusListener) {
        OnFileDownloadStatusListener.MainThreadHelper.onFileDownloadStatusPreparing(downloadFileInfo, onFileDownloadStatusListener);
        String url = downloadFileInfo != null ? downloadFileInfo.getUrl() : "unknown";
        WLFLog.i(TAG, "file-downloader-listener notifyStatusPreparing, url:" + url);
    }

    private void notifyStatusRetrying(@Nullable DownloadFileInfo downloadFileInfo, int i7, OnFileDownloadStatusListener onFileDownloadStatusListener) {
        if (onFileDownloadStatusListener instanceof OnRetryableFileDownloadStatusListener) {
            OnRetryableFileDownloadStatusListener.MainThreadHelper.onFileDownloadStatusRetrying(downloadFileInfo, i7, (OnRetryableFileDownloadStatusListener) onFileDownloadStatusListener);
            String url = downloadFileInfo != null ? downloadFileInfo.getUrl() : "unknown";
            WLFLog.i(TAG, "file-downloader-listener notifyStatusRetrying，retryTimes：" + i7 + "，url：" + url);
        }
    }

    private void notifyStatusWaiting(@Nullable DownloadFileInfo downloadFileInfo, OnFileDownloadStatusListener onFileDownloadStatusListener) {
        OnFileDownloadStatusListener.MainThreadHelper.onFileDownloadStatusWaiting(downloadFileInfo, onFileDownloadStatusListener);
        String url = downloadFileInfo != null ? downloadFileInfo.getUrl() : "unknown";
        WLFLog.i(TAG, "file-downloader-listener notifyStatusWaiting, url:" + url);
    }

    public void addOnFileDownloadStatusListener(@Nullable OnFileDownloadStatusListener onFileDownloadStatusListener, @Nullable DownloadStatusConfiguration downloadStatusConfiguration) {
        if (onFileDownloadStatusListener == null) {
            return;
        }
        for (DownloadStatusListenerInfo downloadStatusListenerInfo : this.mDownloadStatusListenerInfos) {
            if (downloadStatusListenerInfo == null || downloadStatusListenerInfo.mListener == onFileDownloadStatusListener) {
                return;
            }
        }
        this.mDownloadStatusListenerInfos.add(new DownloadStatusListenerInfo(downloadStatusConfiguration, onFileDownloadStatusListener));
        String string = (downloadStatusConfiguration == null || CollectionUtil.isEmpty(downloadStatusConfiguration.getListenUrls())) ? "all" : downloadStatusConfiguration.getListenUrls().toString();
        WLFLog.i(TAG, "file-downloader-listener add download listener succeed，listener's urls：" + string);
    }

    @Override // org.wlf.filedownloader.listener.OnFileDownloadStatusListener
    public void onFileDownloadStatusCompleted(@NonNull DownloadFileInfo downloadFileInfo) {
        if (DownloadFileUtil.isLegal(downloadFileInfo)) {
            String url = downloadFileInfo.getUrl();
            for (DownloadStatusListenerInfo downloadStatusListenerInfo : this.mDownloadStatusListenerInfos) {
                if (downloadStatusListenerInfo != null && downloadStatusListenerInfo.mListener != null && downloadStatusListenerInfo.mListener != this) {
                    if (downloadStatusListenerInfo.mDownloadStatusConfiguration == null || CollectionUtil.isEmpty(downloadStatusListenerInfo.mDownloadStatusConfiguration.getListenUrls())) {
                        notifyStatusCompleted(downloadFileInfo, downloadStatusListenerInfo.mListener);
                    } else {
                        for (String str : downloadStatusListenerInfo.mDownloadStatusConfiguration.getListenUrls()) {
                            if (UrlUtil.isUrl(str) && (url.equals(str) || url.trim().equals(str.trim()))) {
                                notifyStatusCompleted(downloadFileInfo, downloadStatusListenerInfo.mListener);
                                if (downloadStatusListenerInfo.mDownloadStatusConfiguration.isAutoRelease()) {
                                    this.mDownloadStatusListenerInfos.remove(downloadStatusListenerInfo);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // org.wlf.filedownloader.listener.OnFileDownloadStatusListener
    public void onFileDownloadStatusDownloading(@NonNull DownloadFileInfo downloadFileInfo, float f7, long j7) {
        if (DownloadFileUtil.isLegal(downloadFileInfo)) {
            String url = downloadFileInfo.getUrl();
            for (DownloadStatusListenerInfo downloadStatusListenerInfo : this.mDownloadStatusListenerInfos) {
                if (downloadStatusListenerInfo != null && downloadStatusListenerInfo.mListener != null && downloadStatusListenerInfo.mListener != this) {
                    if (downloadStatusListenerInfo.mDownloadStatusConfiguration == null || CollectionUtil.isEmpty(downloadStatusListenerInfo.mDownloadStatusConfiguration.getListenUrls())) {
                        notifyStatusDownloading(downloadFileInfo, f7, j7, downloadStatusListenerInfo.mListener);
                    } else {
                        for (String str : downloadStatusListenerInfo.mDownloadStatusConfiguration.getListenUrls()) {
                            if (UrlUtil.isUrl(str) && (url.equals(str) || url.trim().equals(str.trim()))) {
                                notifyStatusDownloading(downloadFileInfo, f7, j7, downloadStatusListenerInfo.mListener);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // org.wlf.filedownloader.listener.OnFileDownloadStatusListener
    public void onFileDownloadStatusFailed(@NonNull String str, DownloadFileInfo downloadFileInfo, OnFileDownloadStatusListener.FileDownloadStatusFailReason fileDownloadStatusFailReason) {
        if (UrlUtil.isUrl(str)) {
            for (DownloadStatusListenerInfo downloadStatusListenerInfo : this.mDownloadStatusListenerInfos) {
                if (downloadStatusListenerInfo != null && downloadStatusListenerInfo.mListener != null && downloadStatusListenerInfo.mListener != this) {
                    if (downloadStatusListenerInfo.mDownloadStatusConfiguration == null || CollectionUtil.isEmpty(downloadStatusListenerInfo.mDownloadStatusConfiguration.getListenUrls())) {
                        notifyStatusFailed(str, downloadFileInfo, fileDownloadStatusFailReason, downloadStatusListenerInfo.mListener);
                    } else {
                        for (String str2 : downloadStatusListenerInfo.mDownloadStatusConfiguration.getListenUrls()) {
                            if (UrlUtil.isUrl(str2) && (str.equals(str2) || str.trim().equals(str2.trim()))) {
                                notifyStatusFailed(str, downloadFileInfo, fileDownloadStatusFailReason, downloadStatusListenerInfo.mListener);
                                if (downloadStatusListenerInfo.mDownloadStatusConfiguration.isAutoRelease()) {
                                    this.mDownloadStatusListenerInfos.remove(downloadStatusListenerInfo);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // org.wlf.filedownloader.listener.OnFileDownloadStatusListener
    public void onFileDownloadStatusPaused(@NonNull DownloadFileInfo downloadFileInfo) {
        if (DownloadFileUtil.isLegal(downloadFileInfo)) {
            String url = downloadFileInfo.getUrl();
            for (DownloadStatusListenerInfo downloadStatusListenerInfo : this.mDownloadStatusListenerInfos) {
                if (downloadStatusListenerInfo != null && downloadStatusListenerInfo.mListener != null && downloadStatusListenerInfo.mListener != this) {
                    if (downloadStatusListenerInfo.mDownloadStatusConfiguration == null || CollectionUtil.isEmpty(downloadStatusListenerInfo.mDownloadStatusConfiguration.getListenUrls())) {
                        notifyStatusPaused(downloadFileInfo, downloadStatusListenerInfo.mListener);
                    } else {
                        for (String str : downloadStatusListenerInfo.mDownloadStatusConfiguration.getListenUrls()) {
                            if (UrlUtil.isUrl(str) && (url.equals(str) || url.trim().equals(str.trim()))) {
                                notifyStatusPaused(downloadFileInfo, downloadStatusListenerInfo.mListener);
                                if (downloadStatusListenerInfo.mDownloadStatusConfiguration.isAutoRelease()) {
                                    this.mDownloadStatusListenerInfos.remove(downloadStatusListenerInfo);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // org.wlf.filedownloader.listener.OnFileDownloadStatusListener
    public void onFileDownloadStatusPrepared(@NonNull DownloadFileInfo downloadFileInfo) {
        if (DownloadFileUtil.isLegal(downloadFileInfo)) {
            String url = downloadFileInfo.getUrl();
            for (DownloadStatusListenerInfo downloadStatusListenerInfo : this.mDownloadStatusListenerInfos) {
                if (downloadStatusListenerInfo != null && downloadStatusListenerInfo.mListener != null && downloadStatusListenerInfo.mListener != this) {
                    if (downloadStatusListenerInfo.mDownloadStatusConfiguration == null || CollectionUtil.isEmpty(downloadStatusListenerInfo.mDownloadStatusConfiguration.getListenUrls())) {
                        notifyStatusPrepared(downloadFileInfo, downloadStatusListenerInfo.mListener);
                    } else {
                        for (String str : downloadStatusListenerInfo.mDownloadStatusConfiguration.getListenUrls()) {
                            if (UrlUtil.isUrl(str) && (url.equals(str) || url.trim().equals(str.trim()))) {
                                notifyStatusPrepared(downloadFileInfo, downloadStatusListenerInfo.mListener);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // org.wlf.filedownloader.listener.OnFileDownloadStatusListener
    public void onFileDownloadStatusPreparing(@NonNull DownloadFileInfo downloadFileInfo) {
        if (DownloadFileUtil.isLegal(downloadFileInfo)) {
            String url = downloadFileInfo.getUrl();
            for (DownloadStatusListenerInfo downloadStatusListenerInfo : this.mDownloadStatusListenerInfos) {
                if (downloadStatusListenerInfo != null && downloadStatusListenerInfo.mListener != null && downloadStatusListenerInfo.mListener != this) {
                    if (downloadStatusListenerInfo.mDownloadStatusConfiguration == null || CollectionUtil.isEmpty(downloadStatusListenerInfo.mDownloadStatusConfiguration.getListenUrls())) {
                        notifyStatusPreparing(downloadFileInfo, downloadStatusListenerInfo.mListener);
                    } else {
                        for (String str : downloadStatusListenerInfo.mDownloadStatusConfiguration.getListenUrls()) {
                            if (UrlUtil.isUrl(str) && (url.equals(str) || url.trim().equals(str.trim()))) {
                                notifyStatusPreparing(downloadFileInfo, downloadStatusListenerInfo.mListener);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // org.wlf.filedownloader.listener.OnRetryableFileDownloadStatusListener
    public void onFileDownloadStatusRetrying(@NonNull DownloadFileInfo downloadFileInfo, int i7) {
        if (DownloadFileUtil.isLegal(downloadFileInfo)) {
            String url = downloadFileInfo.getUrl();
            for (DownloadStatusListenerInfo downloadStatusListenerInfo : this.mDownloadStatusListenerInfos) {
                if (downloadStatusListenerInfo != null && downloadStatusListenerInfo.mListener != null && downloadStatusListenerInfo.mListener != this && (downloadStatusListenerInfo.mListener instanceof OnRetryableFileDownloadStatusListener)) {
                    if (downloadStatusListenerInfo.mDownloadStatusConfiguration == null || CollectionUtil.isEmpty(downloadStatusListenerInfo.mDownloadStatusConfiguration.getListenUrls())) {
                        notifyStatusRetrying(downloadFileInfo, i7, downloadStatusListenerInfo.mListener);
                    } else {
                        for (String str : downloadStatusListenerInfo.mDownloadStatusConfiguration.getListenUrls()) {
                            if (UrlUtil.isUrl(str) && (url.equals(str) || url.trim().equals(str.trim()))) {
                                notifyStatusRetrying(downloadFileInfo, i7, downloadStatusListenerInfo.mListener);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // org.wlf.filedownloader.listener.OnFileDownloadStatusListener
    public void onFileDownloadStatusWaiting(@NonNull DownloadFileInfo downloadFileInfo) {
        if (DownloadFileUtil.isLegal(downloadFileInfo)) {
            String url = downloadFileInfo.getUrl();
            for (DownloadStatusListenerInfo downloadStatusListenerInfo : this.mDownloadStatusListenerInfos) {
                if (downloadStatusListenerInfo != null && downloadStatusListenerInfo.mListener != null && downloadStatusListenerInfo.mListener != this) {
                    if (downloadStatusListenerInfo.mDownloadStatusConfiguration == null || CollectionUtil.isEmpty(downloadStatusListenerInfo.mDownloadStatusConfiguration.getListenUrls())) {
                        notifyStatusWaiting(downloadFileInfo, downloadStatusListenerInfo.mListener);
                    } else {
                        for (String str : downloadStatusListenerInfo.mDownloadStatusConfiguration.getListenUrls()) {
                            if (UrlUtil.isUrl(str) && (url.equals(str) || url.trim().equals(str.trim()))) {
                                notifyStatusWaiting(downloadFileInfo, downloadStatusListenerInfo.mListener);
                            }
                        }
                    }
                }
            }
        }
    }

    public void release() {
        this.mDownloadStatusListenerInfos.clear();
    }

    public void removeOnFileDownloadStatusListener(@Nullable OnFileDownloadStatusListener onFileDownloadStatusListener) {
        DownloadStatusListenerInfo next;
        if (onFileDownloadStatusListener == null) {
            return;
        }
        Iterator<DownloadStatusListenerInfo> it = this.mDownloadStatusListenerInfos.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (next != null && next.mListener == onFileDownloadStatusListener) {
                break;
            }
        }
        if (next != null) {
            this.mDownloadStatusListenerInfos.remove(next);
            String string = (next.mDownloadStatusConfiguration == null || CollectionUtil.isEmpty(next.mDownloadStatusConfiguration.getListenUrls())) ? "all" : next.mDownloadStatusConfiguration.getListenUrls().toString();
            WLFLog.i(TAG, "file-downloader-listener remove download listener succeed, listener urls:" + string);
        }
    }
}
