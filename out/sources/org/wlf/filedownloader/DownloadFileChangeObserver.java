package org.wlf.filedownloader;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import org.wlf.filedownloader.base.WLFLog;
import org.wlf.filedownloader.listener.OnDownloadFileChangeListener;
import org.wlf.filedownloader.util.CollectionUtil;
import org.wlf.filedownloader.util.DownloadFileUtil;
import org.wlf.filedownloader.util.UrlUtil;

/* JADX INFO: loaded from: classes8.dex */
class DownloadFileChangeObserver implements OnDownloadFileChangeListener {
    private static final String TAG = "DownloadFileChangeObserver";

    @NonNull
    private Set<DownloadFileChangeListenerInfo> mOnDownloadFileChangeListeners = new CopyOnWriteArraySet();

    private class DownloadFileChangeListenerInfo {
        private DownloadFileChangeConfiguration mDownloadFileChangeConfiguration;
        private OnDownloadFileChangeListener mListener;

        public DownloadFileChangeListenerInfo(DownloadFileChangeConfiguration downloadFileChangeConfiguration, OnDownloadFileChangeListener onDownloadFileChangeListener) {
            this.mDownloadFileChangeConfiguration = downloadFileChangeConfiguration;
            this.mListener = onDownloadFileChangeListener;
        }
    }

    DownloadFileChangeObserver() {
    }

    private void notifyDownloadFileCreated(@Nullable DownloadFileInfo downloadFileInfo, @Nullable OnDownloadFileChangeListener onDownloadFileChangeListener, boolean z6) {
        if (!z6) {
            OnDownloadFileChangeListener.MainThreadHelper.onDownloadFileCreated(downloadFileInfo, onDownloadFileChangeListener);
        } else if (onDownloadFileChangeListener != null) {
            try {
                onDownloadFileChangeListener.onDownloadFileCreated(downloadFileInfo);
            } catch (Exception e7) {
                WLFLog.e(TAG, e7);
            }
        }
        String url = downloadFileInfo != null ? downloadFileInfo.getUrl() : "unknown";
        WLFLog.i(TAG, "file-downloader-listener 通知【下载文件被创建】，被创建文件的url：" + url);
    }

    private void notifyDownloadFileDeleted(@Nullable DownloadFileInfo downloadFileInfo, @Nullable OnDownloadFileChangeListener onDownloadFileChangeListener, boolean z6) {
        if (!z6) {
            OnDownloadFileChangeListener.MainThreadHelper.onDownloadFileDeleted(downloadFileInfo, onDownloadFileChangeListener);
        } else if (onDownloadFileChangeListener != null) {
            try {
                onDownloadFileChangeListener.onDownloadFileDeleted(downloadFileInfo);
            } catch (Exception e7) {
                WLFLog.e(TAG, e7);
            }
        }
        String url = downloadFileInfo != null ? downloadFileInfo.getUrl() : "unknown";
        WLFLog.i(TAG, "file-downloader-listener 通知【下载文件被删除】，被删除文件的url：" + url);
    }

    private void notifyDownloadFileUpdated(@Nullable DownloadFileInfo downloadFileInfo, @Nullable OnDownloadFileChangeListener.Type type, @Nullable OnDownloadFileChangeListener onDownloadFileChangeListener, boolean z6) {
        if (!z6) {
            OnDownloadFileChangeListener.MainThreadHelper.onDownloadFileUpdated(downloadFileInfo, type, onDownloadFileChangeListener);
        } else if (onDownloadFileChangeListener != null) {
            try {
                onDownloadFileChangeListener.onDownloadFileUpdated(downloadFileInfo, type);
            } catch (Exception e7) {
                WLFLog.e(TAG, e7);
            }
        }
        String url = downloadFileInfo != null ? downloadFileInfo.getUrl() : "unknown";
        String strName = type != null ? type.name() : "unknown";
        WLFLog.i(TAG, "file-downloader-listener 通知【下载文件被更新】，更新类型：" + strName + "，被更新文件的url：" + url);
    }

    public void addOnDownloadFileChangeListener(@Nullable OnDownloadFileChangeListener onDownloadFileChangeListener, @Nullable DownloadFileChangeConfiguration downloadFileChangeConfiguration) {
        if (onDownloadFileChangeListener == null) {
            return;
        }
        for (DownloadFileChangeListenerInfo downloadFileChangeListenerInfo : this.mOnDownloadFileChangeListeners) {
            if (downloadFileChangeListenerInfo == null || downloadFileChangeListenerInfo.mListener == onDownloadFileChangeListener) {
                return;
            }
        }
        this.mOnDownloadFileChangeListeners.add(new DownloadFileChangeListenerInfo(downloadFileChangeConfiguration, onDownloadFileChangeListener));
        String string = (downloadFileChangeConfiguration == null || CollectionUtil.isEmpty(downloadFileChangeConfiguration.getListenUrls())) ? "all" : downloadFileChangeConfiguration.getListenUrls().toString();
        WLFLog.i(TAG, "file-downloader-listener 添加【下载文件改变监听器】成功，该listener监听的urls：" + string);
    }

    @Override // org.wlf.filedownloader.listener.OnDownloadFileChangeListener
    public void onDownloadFileCreated(@NonNull DownloadFileInfo downloadFileInfo) {
        if (DownloadFileUtil.isLegal(downloadFileInfo)) {
            String url = downloadFileInfo.getUrl();
            for (DownloadFileChangeListenerInfo downloadFileChangeListenerInfo : this.mOnDownloadFileChangeListeners) {
                if (downloadFileChangeListenerInfo != null && downloadFileChangeListenerInfo.mListener != null && downloadFileChangeListenerInfo.mListener != this) {
                    if (downloadFileChangeListenerInfo.mDownloadFileChangeConfiguration == null || CollectionUtil.isEmpty(downloadFileChangeListenerInfo.mDownloadFileChangeConfiguration.getListenUrls())) {
                        notifyDownloadFileCreated(downloadFileInfo, downloadFileChangeListenerInfo.mListener, downloadFileChangeListenerInfo.mDownloadFileChangeConfiguration != null ? downloadFileChangeListenerInfo.mDownloadFileChangeConfiguration.isTreadCallback() : false);
                    } else {
                        for (String str : downloadFileChangeListenerInfo.mDownloadFileChangeConfiguration.getListenUrls()) {
                            if (UrlUtil.isUrl(str) && (url.equals(str) || url.trim().equals(str.trim()))) {
                                notifyDownloadFileCreated(downloadFileInfo, downloadFileChangeListenerInfo.mListener, downloadFileChangeListenerInfo.mDownloadFileChangeConfiguration.isTreadCallback());
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // org.wlf.filedownloader.listener.OnDownloadFileChangeListener
    public void onDownloadFileDeleted(@NonNull DownloadFileInfo downloadFileInfo) {
        if (DownloadFileUtil.isLegal(downloadFileInfo)) {
            String url = downloadFileInfo.getUrl();
            for (DownloadFileChangeListenerInfo downloadFileChangeListenerInfo : this.mOnDownloadFileChangeListeners) {
                if (downloadFileChangeListenerInfo != null && downloadFileChangeListenerInfo.mListener != null && downloadFileChangeListenerInfo.mListener != this) {
                    if (downloadFileChangeListenerInfo.mDownloadFileChangeConfiguration == null || CollectionUtil.isEmpty(downloadFileChangeListenerInfo.mDownloadFileChangeConfiguration.getListenUrls())) {
                        notifyDownloadFileDeleted(downloadFileInfo, downloadFileChangeListenerInfo.mListener, downloadFileChangeListenerInfo.mDownloadFileChangeConfiguration != null ? downloadFileChangeListenerInfo.mDownloadFileChangeConfiguration.isTreadCallback() : false);
                    } else {
                        for (String str : downloadFileChangeListenerInfo.mDownloadFileChangeConfiguration.getListenUrls()) {
                            if (UrlUtil.isUrl(str) && (url.equals(str) || url.trim().equals(str.trim()))) {
                                notifyDownloadFileDeleted(downloadFileInfo, downloadFileChangeListenerInfo.mListener, downloadFileChangeListenerInfo.mDownloadFileChangeConfiguration.isTreadCallback());
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // org.wlf.filedownloader.listener.OnDownloadFileChangeListener
    public void onDownloadFileUpdated(@NonNull DownloadFileInfo downloadFileInfo, OnDownloadFileChangeListener.Type type) {
        if (DownloadFileUtil.isLegal(downloadFileInfo)) {
            String url = downloadFileInfo.getUrl();
            for (DownloadFileChangeListenerInfo downloadFileChangeListenerInfo : this.mOnDownloadFileChangeListeners) {
                if (downloadFileChangeListenerInfo != null && downloadFileChangeListenerInfo.mListener != null && downloadFileChangeListenerInfo.mListener != this) {
                    if (downloadFileChangeListenerInfo.mDownloadFileChangeConfiguration == null || CollectionUtil.isEmpty(downloadFileChangeListenerInfo.mDownloadFileChangeConfiguration.getListenUrls())) {
                        notifyDownloadFileUpdated(downloadFileInfo, type, downloadFileChangeListenerInfo.mListener, downloadFileChangeListenerInfo.mDownloadFileChangeConfiguration != null ? downloadFileChangeListenerInfo.mDownloadFileChangeConfiguration.isTreadCallback() : false);
                    } else {
                        for (String str : downloadFileChangeListenerInfo.mDownloadFileChangeConfiguration.getListenUrls()) {
                            if (UrlUtil.isUrl(str) && (url.equals(str) || url.trim().equals(str.trim()))) {
                                notifyDownloadFileUpdated(downloadFileInfo, type, downloadFileChangeListenerInfo.mListener, downloadFileChangeListenerInfo.mDownloadFileChangeConfiguration.isTreadCallback());
                            }
                        }
                    }
                }
            }
        }
    }

    public void release() {
        this.mOnDownloadFileChangeListeners.clear();
    }

    public void removeOnDownloadFileChangeListener(@Nullable OnDownloadFileChangeListener onDownloadFileChangeListener) {
        if (onDownloadFileChangeListener == null) {
            return;
        }
        for (DownloadFileChangeListenerInfo downloadFileChangeListenerInfo : this.mOnDownloadFileChangeListeners) {
            if (downloadFileChangeListenerInfo != null && downloadFileChangeListenerInfo.mListener == onDownloadFileChangeListener) {
                this.mOnDownloadFileChangeListeners.remove(downloadFileChangeListenerInfo);
                String string = (downloadFileChangeListenerInfo.mDownloadFileChangeConfiguration == null || CollectionUtil.isEmpty(downloadFileChangeListenerInfo.mDownloadFileChangeConfiguration.getListenUrls())) ? "all" : downloadFileChangeListenerInfo.mDownloadFileChangeConfiguration.getListenUrls().toString();
                WLFLog.i(TAG, "file-downloader-listener 移除【下载文件改变监听器】成功，该listener监听的urls：" + string);
                return;
            }
        }
    }
}
