package org.wlf.filedownloader.listener;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import java.util.List;
import org.wlf.filedownloader.DownloadFileInfo;

/* JADX INFO: loaded from: classes8.dex */
public interface OnMoveDownloadFilesListener {

    public static class MainThreadHelper {
        public static void onMoveDownloadFilesCompleted(final List<DownloadFileInfo> list, final List<DownloadFileInfo> list2, @Nullable final OnMoveDownloadFilesListener onMoveDownloadFilesListener) {
            if (onMoveDownloadFilesListener == null) {
                return;
            }
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: org.wlf.filedownloader.listener.OnMoveDownloadFilesListener.MainThreadHelper.3
                @Override // java.lang.Runnable
                public void run() {
                    onMoveDownloadFilesListener.onMoveDownloadFilesCompleted(list, list2);
                }
            });
        }

        public static void onMoveDownloadFilesPrepared(final List<DownloadFileInfo> list, @Nullable final OnMoveDownloadFilesListener onMoveDownloadFilesListener) {
            if (onMoveDownloadFilesListener == null) {
                return;
            }
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: org.wlf.filedownloader.listener.OnMoveDownloadFilesListener.MainThreadHelper.1
                @Override // java.lang.Runnable
                public void run() {
                    onMoveDownloadFilesListener.onMoveDownloadFilesPrepared(list);
                }
            });
        }

        public static void onMovingDownloadFiles(final List<DownloadFileInfo> list, final List<DownloadFileInfo> list2, final List<DownloadFileInfo> list3, final DownloadFileInfo downloadFileInfo, @Nullable final OnMoveDownloadFilesListener onMoveDownloadFilesListener) {
            if (onMoveDownloadFilesListener == null) {
                return;
            }
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: org.wlf.filedownloader.listener.OnMoveDownloadFilesListener.MainThreadHelper.2
                @Override // java.lang.Runnable
                public void run() {
                    onMoveDownloadFilesListener.onMovingDownloadFiles(list, list2, list3, downloadFileInfo);
                }
            });
        }
    }

    void onMoveDownloadFilesCompleted(List<DownloadFileInfo> list, List<DownloadFileInfo> list2);

    void onMoveDownloadFilesPrepared(List<DownloadFileInfo> list);

    void onMovingDownloadFiles(List<DownloadFileInfo> list, List<DownloadFileInfo> list2, List<DownloadFileInfo> list3, DownloadFileInfo downloadFileInfo);
}
