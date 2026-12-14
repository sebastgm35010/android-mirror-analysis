package org.wlf.filedownloader.file_download;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.Date;
import org.wlf.filedownloader.base.BaseUrlFileInfo;
import org.wlf.filedownloader.util.DateUtil;
import org.wlf.filedownloader.util.UrlUtil;
import org.wlf.filedownloader.util.WLF_FileUtil;

/* JADX INFO: loaded from: classes8.dex */
public class DetectUrlFileInfo extends BaseUrlFileInfo {
    private DetectUrlFileInfo() {
    }

    void setFileDir(String str) {
        this.mFileDir = str;
    }

    void setFileName(String str) {
        this.mFileName = str;
    }

    void update(@NonNull DetectUrlFileInfo detectUrlFileInfo) {
        if (UrlUtil.isUrl(detectUrlFileInfo.mUrl)) {
            this.mUrl = detectUrlFileInfo.mUrl;
        }
        long j7 = detectUrlFileInfo.mFileSize;
        if (j7 > 0 && j7 != this.mFileSize) {
            this.mFileSize = j7;
        }
        if (!TextUtils.isEmpty(detectUrlFileInfo.mETag)) {
            this.mETag = detectUrlFileInfo.mETag;
        }
        if (!TextUtils.isEmpty(detectUrlFileInfo.mLastModified)) {
            this.mLastModified = detectUrlFileInfo.mLastModified;
        }
        if (!TextUtils.isEmpty(detectUrlFileInfo.mAcceptRangeType)) {
            this.mAcceptRangeType = detectUrlFileInfo.mAcceptRangeType;
        }
        if (WLF_FileUtil.isFilePath(detectUrlFileInfo.mFileDir)) {
            this.mFileDir = detectUrlFileInfo.mFileDir;
        }
        if (!TextUtils.isEmpty(detectUrlFileInfo.mFileName)) {
            this.mFileName = detectUrlFileInfo.mFileName;
        }
        if (TextUtils.isEmpty(detectUrlFileInfo.mCreateDatetime)) {
            return;
        }
        this.mCreateDatetime = detectUrlFileInfo.mCreateDatetime;
    }

    DetectUrlFileInfo(String str, long j7, String str2, String str3, String str4, String str5, String str6) {
        this.mUrl = str;
        this.mFileSize = j7;
        this.mETag = str2;
        this.mLastModified = str3;
        this.mAcceptRangeType = str4;
        this.mFileDir = str5;
        this.mFileName = str6;
        this.mCreateDatetime = DateUtil.date2String_yyyy_MM_dd_HH_mm_ss(new Date());
    }
}
