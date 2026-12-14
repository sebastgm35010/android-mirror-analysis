package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.Timeline;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ForwardingTimeline extends Timeline {
    protected final Timeline timeline;

    public ForwardingTimeline(Timeline timeline) {
        this.timeline = timeline;
    }

    @Override // com.google.android.exoplayer2.Timeline
    public int getFirstWindowIndex(boolean z6) {
        return this.timeline.getFirstWindowIndex(z6);
    }

    @Override // com.google.android.exoplayer2.Timeline
    public int getIndexOfPeriod(Object obj) {
        return this.timeline.getIndexOfPeriod(obj);
    }

    @Override // com.google.android.exoplayer2.Timeline
    public int getLastWindowIndex(boolean z6) {
        return this.timeline.getLastWindowIndex(z6);
    }

    @Override // com.google.android.exoplayer2.Timeline
    public int getNextWindowIndex(int i7, int i8, boolean z6) {
        return this.timeline.getNextWindowIndex(i7, i8, z6);
    }

    @Override // com.google.android.exoplayer2.Timeline
    public Timeline.Period getPeriod(int i7, Timeline.Period period, boolean z6) {
        return this.timeline.getPeriod(i7, period, z6);
    }

    @Override // com.google.android.exoplayer2.Timeline
    public int getPeriodCount() {
        return this.timeline.getPeriodCount();
    }

    @Override // com.google.android.exoplayer2.Timeline
    public int getPreviousWindowIndex(int i7, int i8, boolean z6) {
        return this.timeline.getPreviousWindowIndex(i7, i8, z6);
    }

    @Override // com.google.android.exoplayer2.Timeline
    public Object getUidOfPeriod(int i7) {
        return this.timeline.getUidOfPeriod(i7);
    }

    @Override // com.google.android.exoplayer2.Timeline
    public Timeline.Window getWindow(int i7, Timeline.Window window, long j7) {
        return this.timeline.getWindow(i7, window, j7);
    }

    @Override // com.google.android.exoplayer2.Timeline
    public int getWindowCount() {
        return this.timeline.getWindowCount();
    }
}
