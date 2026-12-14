package com.google.android.exoplayer2.source;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.util.Assertions;

/* JADX INFO: loaded from: classes3.dex */
public final class SinglePeriodTimeline extends Timeline {
    private final long elapsedRealtimeEpochOffsetMs;
    private final boolean isDynamic;
    private final boolean isSeekable;

    @Nullable
    private final MediaItem.LiveConfiguration liveConfiguration;

    @Nullable
    private final Object manifest;

    @Nullable
    private final MediaItem mediaItem;
    private final long periodDurationUs;
    private final long presentationStartTimeMs;
    private final boolean suppressPositionProjection;
    private final long windowDefaultStartPositionUs;
    private final long windowDurationUs;
    private final long windowPositionInPeriodUs;
    private final long windowStartTimeMs;
    private static final Object UID = new Object();
    private static final MediaItem MEDIA_ITEM = new MediaItem.Builder().setMediaId("SinglePeriodTimeline").setUri(Uri.EMPTY).build();

    @Deprecated
    public SinglePeriodTimeline(long j7, boolean z6, boolean z7, boolean z8, @Nullable Object obj, @Nullable Object obj2) {
        this(j7, j7, 0L, 0L, z6, z7, z8, obj, obj2);
    }

    @Override // com.google.android.exoplayer2.Timeline
    public int getIndexOfPeriod(Object obj) {
        return UID.equals(obj) ? 0 : -1;
    }

    @Override // com.google.android.exoplayer2.Timeline
    public Timeline.Period getPeriod(int i7, Timeline.Period period, boolean z6) {
        Assertions.checkIndex(i7, 0, 1);
        return period.set(null, z6 ? UID : null, 0, this.periodDurationUs, -this.windowPositionInPeriodUs);
    }

    @Override // com.google.android.exoplayer2.Timeline
    public int getPeriodCount() {
        return 1;
    }

    @Override // com.google.android.exoplayer2.Timeline
    public Object getUidOfPeriod(int i7) {
        Assertions.checkIndex(i7, 0, 1);
        return UID;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002e A[PHI: r1
  0x002e: PHI (r1v2 long) = (r1v1 long), (r1v1 long), (r1v1 long), (r1v6 long) binds: [B:3:0x000d, B:5:0x0011, B:7:0x0017, B:12:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.exoplayer2.Timeline
    public Timeline.Window getWindow(int i7, Timeline.Window window, long j7) {
        long j8;
        Assertions.checkIndex(i7, 0, 1);
        long j9 = this.windowDefaultStartPositionUs;
        boolean z6 = this.isDynamic;
        if (!z6 || this.suppressPositionProjection || j7 == 0) {
            j8 = j9;
        } else {
            long j10 = this.windowDurationUs;
            if (j10 != C.TIME_UNSET) {
                j9 += j7;
                if (j9 <= j10) {
                    j8 = j9;
                }
            }
            j8 = -9223372036854775807L;
        }
        return window.set(Timeline.Window.SINGLE_WINDOW_UID, this.mediaItem, this.manifest, this.presentationStartTimeMs, this.windowStartTimeMs, this.elapsedRealtimeEpochOffsetMs, this.isSeekable, z6, this.liveConfiguration, j8, this.windowDurationUs, 0, 0, this.windowPositionInPeriodUs);
    }

    @Override // com.google.android.exoplayer2.Timeline
    public int getWindowCount() {
        return 1;
    }

    public SinglePeriodTimeline(long j7, boolean z6, boolean z7, boolean z8, @Nullable Object obj, MediaItem mediaItem) {
        this(j7, j7, 0L, 0L, z6, z7, z8, obj, mediaItem);
    }

    @Deprecated
    public SinglePeriodTimeline(long j7, long j8, long j9, long j10, boolean z6, boolean z7, boolean z8, @Nullable Object obj, @Nullable Object obj2) {
        this(C.TIME_UNSET, C.TIME_UNSET, C.TIME_UNSET, j7, j8, j9, j10, z6, z7, z8, obj, obj2);
    }

    public SinglePeriodTimeline(long j7, long j8, long j9, long j10, boolean z6, boolean z7, boolean z8, @Nullable Object obj, MediaItem mediaItem) {
        this(C.TIME_UNSET, C.TIME_UNSET, C.TIME_UNSET, j7, j8, j9, j10, z6, z7, false, obj, mediaItem, z8 ? mediaItem.liveConfiguration : null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @Deprecated
    public SinglePeriodTimeline(long j7, long j8, long j9, long j10, long j11, long j12, long j13, boolean z6, boolean z7, boolean z8, @Nullable Object obj, @Nullable Object obj2) {
        MediaItem mediaItem = MEDIA_ITEM;
        this(j7, j8, j9, j10, j11, j12, j13, z6, z7, false, obj, mediaItem.buildUpon().setTag(obj2).build(), z8 ? mediaItem.liveConfiguration : null);
    }

    @Deprecated
    public SinglePeriodTimeline(long j7, long j8, long j9, long j10, long j11, long j12, long j13, boolean z6, boolean z7, @Nullable Object obj, MediaItem mediaItem, @Nullable MediaItem.LiveConfiguration liveConfiguration) {
        this(j7, j8, j9, j10, j11, j12, j13, z6, z7, false, obj, mediaItem, liveConfiguration);
    }

    public SinglePeriodTimeline(long j7, long j8, long j9, long j10, long j11, long j12, long j13, boolean z6, boolean z7, boolean z8, @Nullable Object obj, MediaItem mediaItem, @Nullable MediaItem.LiveConfiguration liveConfiguration) {
        this.presentationStartTimeMs = j7;
        this.windowStartTimeMs = j8;
        this.elapsedRealtimeEpochOffsetMs = j9;
        this.periodDurationUs = j10;
        this.windowDurationUs = j11;
        this.windowPositionInPeriodUs = j12;
        this.windowDefaultStartPositionUs = j13;
        this.isSeekable = z6;
        this.isDynamic = z7;
        this.suppressPositionProjection = z8;
        this.manifest = obj;
        this.mediaItem = (MediaItem) Assertions.checkNotNull(mediaItem);
        this.liveConfiguration = liveConfiguration;
    }
}
