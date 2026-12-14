package org.wlf.filedownloader.listener;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import org.wlf.filedownloader.DownloadFileInfo;

/* JADX INFO: loaded from: classes8.dex */
public interface OnRetryableFileDownloadStatusListener extends OnFileDownloadStatusListener {

    public static class MainThreadHelper {
        public static void onFileDownloadStatusRetrying(final DownloadFileInfo downloadFileInfo, final int i7, @Nullable final OnRetryableFileDownloadStatusListener onRetryableFileDownloadStatusListener) {
            if (onRetryableFileDownloadStatusListener == null) {
                return;
            }
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: org.wlf.filedownloader.listener.OnRetryableFileDownloadStatusListener.MainThreadHelper.1
                @Override // java.lang.Runnable
                public void run() {
                    onRetryableFileDownloadStatusListener.onFileDownloadStatusRetrying(downloadFileInfo, i7);
                }
            });
        }
    }

    void onFileDownloadStatusRetrying(DownloadFileInfo downloadFileInfo, int i7);
}
