package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;

/* JADX INFO: loaded from: classes3.dex */
public final class MediaLoadData {
    public final int dataType;
    public final long mediaEndTimeMs;
    public final long mediaStartTimeMs;

    @Nullable
    public final Format trackFormat;

    @Nullable
    public final Object trackSelectionData;
    public final int trackSelectionReason;
    public final int trackType;

    public MediaLoadData(int i7) {
        this(i7, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET);
    }

    public MediaLoadData(int i7, int i8, @Nullable Format format, int i9, @Nullable Object obj, long j7, long j8) {
        this.dataType = i7;
        this.trackType = i8;
        this.trackFormat = format;
        this.trackSelectionReason = i9;
        this.trackSelectionData = obj;
        this.mediaStartTimeMs = j7;
        this.mediaEndTimeMs = j8;
    }
}
