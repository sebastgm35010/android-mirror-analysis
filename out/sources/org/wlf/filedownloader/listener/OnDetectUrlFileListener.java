package org.wlf.filedownloader.listener;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public interface OnDetectUrlFileListener {

    @Deprecated
    public static class DetectUrlFileFailReason extends OnDetectBigUrlFileListener.DetectBigUrlFileFailReason {
        public DetectUrlFileFailReason(String str, String str2, String str3) {
            super(str, str2, str3);
        }

        public DetectUrlFileFailReason(String str, Throwable th) {
            super(str, th);
        }
    }

    void onDetectNewDownloadFile(String str, String str2, String str3, int i7);

    void onDetectUrlFileExist(String str);

    void onDetectUrlFileFailed(String str, DetectUrlFileFailReason detectUrlFileFailReason);
}
