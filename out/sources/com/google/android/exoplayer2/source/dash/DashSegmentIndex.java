package com.google.android.exoplayer2.source.dash;

import com.google.android.exoplayer2.source.dash.manifest.RangedUri;

/* JADX INFO: loaded from: classes3.dex */
public interface DashSegmentIndex {
    public static final int INDEX_UNBOUNDED = -1;

    long getAvailableSegmentCount(long j7, long j8);

    long getDurationUs(long j7, long j8);

    long getFirstAvailableSegmentNum(long j7, long j8);

    long getFirstSegmentNum();

    long getNextSegmentAvailableTimeUs(long j7, long j8);

    long getSegmentCount(long j7);

    long getSegmentNum(long j7, long j8);

    RangedUri getSegmentUrl(long j7);

    long getTimeUs(long j7);

    boolean isExplicit();
}
