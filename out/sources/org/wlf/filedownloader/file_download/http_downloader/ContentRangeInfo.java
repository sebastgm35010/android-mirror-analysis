package org.wlf.filedownloader.file_download.http_downloader;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import org.wlf.filedownloader.base.WLFLog;

/* JADX INFO: loaded from: classes8.dex */
public class ContentRangeInfo {
    static String TAG = "ContentRangeInfo";
    public final String contentType;
    public final long endPos;
    public final long startPos;
    public final long totalLength;

    private ContentRangeInfo(String str, long j7, long j8, long j9) {
        this.contentType = str;
        this.startPos = j7;
        this.endPos = j8;
        this.totalLength = j9;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003b  */
    /* JADX WARN: Code duplicated, block: B:16:0x003f  */
    @Nullable
    public static ContentRangeInfo getContentRangeInfo(@NonNull String str) {
        String str2;
        String str3;
        String str4;
        String str5;
        if (TextUtils.isEmpty(str)) {
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
        } else {
            String[] strArrSplit = str.split(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            if (strArrSplit.length >= 2) {
                str5 = strArrSplit[0];
                String str6 = strArrSplit[1];
                if (TextUtils.isEmpty(str6)) {
                    str2 = null;
                    str3 = null;
                    str4 = null;
                } else {
                    String[] strArrSplit2 = str6.split("/");
                    if (strArrSplit2.length >= 2) {
                        String[] strArrSplit3 = strArrSplit2[0].split("-");
                        if (strArrSplit3.length >= 2) {
                            str3 = strArrSplit3[0];
                            str4 = strArrSplit3[1];
                        } else {
                            str3 = null;
                            str4 = null;
                        }
                        str2 = strArrSplit2[1];
                    } else {
                        str2 = null;
                        str3 = null;
                        str4 = null;
                    }
                }
            } else {
                str2 = null;
                str3 = null;
                str4 = null;
                str5 = null;
            }
        }
        if (TextUtils.isEmpty(str5) || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4) || TextUtils.isEmpty(str2)) {
            return null;
        }
        try {
            return new ContentRangeInfo(str5.trim(), Long.parseLong(str3), Long.parseLong(str4), Long.parseLong(str2));
        } catch (NumberFormatException e7) {
            WLFLog.e(TAG, e7);
            return null;
        }
    }
}
