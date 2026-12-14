package org.wlf.filedownloader.file_download.file_saver;

import android.support.v4.media.session.PlaybackStateCompat;

/* JADX INFO: loaded from: classes8.dex */
public enum DownloadNoticeStrategy {
    NOTICE_AUTO(-1),
    NOTICE_BY_SIZE(PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED),
    NOTICE_BY_TIME(2000);

    private long mValue;

    DownloadNoticeStrategy(long j7) {
        this.mValue = j7;
    }

    public long getValue() {
        return this.mValue;
    }
}
