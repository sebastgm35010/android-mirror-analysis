package org.wlf.filedownloader.listener;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import org.wlf.filedownloader.file_download.base.HttpFailReason;

/* JADX INFO: loaded from: classes8.dex */
public interface OnDetectBigUrlFileListener {

    public static class DetectBigUrlFileFailReason extends HttpFailReason {
        public static final String TYPE_URL_ILLEGAL = DetectBigUrlFileFailReason.class.getName() + "_TYPE_URL_ILLEGAL";
        public static final String TYPE_URL_OVER_REDIRECT_COUNT = DetectBigUrlFileFailReason.class.getName() + "_TYPE_URL_OVER_REDIRECT_COUNT";
        public static final String TYPE_BAD_HTTP_RESPONSE_CODE = DetectBigUrlFileFailReason.class.getName() + "_TYPE_BAD_HTTP_RESPONSE_CODE";
        public static final String TYPE_HTTP_FILE_NOT_EXIST = DetectBigUrlFileFailReason.class.getName() + "_TYPE_HTTP_FILE_NOT_EXIST";

        public DetectBigUrlFileFailReason(String str, String str2, String str3) {
            super(str, str2, str3);
        }

        public DetectBigUrlFileFailReason(String str, Throwable th) {
            super(str, th);
        }
    }

    public static class MainThreadHelper {
        public static void onDetectNewDownloadFile(final String str, final String str2, final String str3, final long j7, @Nullable final OnDetectBigUrlFileListener onDetectBigUrlFileListener) {
            if (onDetectBigUrlFileListener == null) {
                return;
            }
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: org.wlf.filedownloader.listener.OnDetectBigUrlFileListener.MainThreadHelper.1
                @Override // java.lang.Runnable
                public void run() {
                    onDetectBigUrlFileListener.onDetectNewDownloadFile(str, str2, str3, j7);
                }
            });
        }

        public static void onDetectUrlFileExist(final String str, @Nullable final OnDetectBigUrlFileListener onDetectBigUrlFileListener) {
            if (onDetectBigUrlFileListener == null) {
                return;
            }
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: org.wlf.filedownloader.listener.OnDetectBigUrlFileListener.MainThreadHelper.2
                @Override // java.lang.Runnable
                public void run() {
                    onDetectBigUrlFileListener.onDetectUrlFileExist(str);
                }
            });
        }

        public static void onDetectUrlFileFailed(final String str, final DetectBigUrlFileFailReason detectBigUrlFileFailReason, @Nullable final OnDetectBigUrlFileListener onDetectBigUrlFileListener) {
            if (onDetectBigUrlFileListener == null) {
                return;
            }
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: org.wlf.filedownloader.listener.OnDetectBigUrlFileListener.MainThreadHelper.3
                @Override // java.lang.Runnable
                public void run() {
                    onDetectBigUrlFileListener.onDetectUrlFileFailed(str, detectBigUrlFileFailReason);
                }
            });
        }
    }

    void onDetectNewDownloadFile(String str, String str2, String str3, long j7);

    void onDetectUrlFileExist(String str);

    void onDetectUrlFileFailed(String str, DetectBigUrlFileFailReason detectBigUrlFileFailReason);
}
