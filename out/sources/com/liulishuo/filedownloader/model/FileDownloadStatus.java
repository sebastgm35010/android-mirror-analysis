package com.liulishuo.filedownloader.model;

import com.liulishuo.filedownloader.BaseDownloadTask;

/* JADX INFO: loaded from: classes5.dex */
public class FileDownloadStatus {
    public static final byte INVALID_STATUS = 0;
    public static final byte blockComplete = 4;
    public static final byte completed = -3;
    public static final byte connected = 2;
    public static final byte error = -1;
    public static final byte paused = -2;
    public static final byte pending = 1;
    public static final byte progress = 3;
    public static final byte retry = 5;
    public static final byte started = 6;
    public static final byte toFileDownloadService = 11;
    public static final byte toLaunchPool = 10;
    public static final byte warn = -4;

    public static boolean isIng(int i7) {
        return i7 > 0;
    }

    public static boolean isKeepAhead(int i7, int i8) {
        if ((i7 != 3 && i7 != 5 && i7 == i8) || isOver(i7)) {
            return false;
        }
        if (i7 >= 1 && i7 <= 6 && i8 >= 10 && i8 <= 11) {
            return false;
        }
        if (i7 == 1) {
            return i8 != 0;
        }
        if (i7 == 2) {
            return (i8 == 0 || i8 == 1 || i8 == 6) ? false : true;
        }
        if (i7 == 3) {
            return (i8 == 0 || i8 == 1 || i8 == 2 || i8 == 6) ? false : true;
        }
        if (i7 == 5) {
            return (i8 == 1 || i8 == 6) ? false : true;
        }
        if (i7 != 6) {
            return true;
        }
        return (i8 == 0 || i8 == 1) ? false : true;
    }

    public static boolean isKeepFlow(int i7, int i8) {
        if ((i7 != 3 && i7 != 5 && i7 == i8) || isOver(i7)) {
            return false;
        }
        if (i8 == -2 || i8 == -1) {
            return true;
        }
        if (i7 == 0) {
            return i8 == 10;
        }
        if (i7 == 1) {
            return i8 == 6;
        }
        if (i7 == 2 || i7 == 3) {
            return i8 == -3 || i8 == 3 || i8 == 5;
        }
        if (i7 == 5 || i7 == 6) {
            return i8 == 2 || i8 == 5;
        }
        if (i7 == 10) {
            return i8 == 11;
        }
        if (i7 != 11) {
            return false;
        }
        return i8 == -4 || i8 == -3 || i8 == 1;
    }

    public static boolean isMoreLikelyCompleted(BaseDownloadTask baseDownloadTask) {
        return baseDownloadTask.getStatus() == 0 || baseDownloadTask.getStatus() == 3;
    }

    public static boolean isOver(int i7) {
        return i7 < 0;
    }
}
