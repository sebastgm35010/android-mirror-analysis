package org.wlf.filedownloader.file_download.http_downloader;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public class Range {
    public final long endPos;
    public final long startPos;

    public Range(long j7, long j8) {
        this.startPos = j7;
        this.endPos = j8;
    }

    public static boolean isLegal(@Nullable Range range) {
        if (range != null) {
            long j7 = range.startPos;
            if (j7 >= 0) {
                long j8 = range.endPos;
                if (j8 > 0 && j8 > j7) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Range)) {
            return false;
        }
        Range range = (Range) obj;
        return range.startPos == this.startPos && range.endPos == this.endPos;
    }

    public long getLength() {
        return (this.endPos - this.startPos) + 1;
    }

    @NonNull
    public String toString() {
        return "[" + this.startPos + "," + this.endPos + "]";
    }
}
