package com.google.android.exoplayer2.text;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface Subtitle {
    List<Cue> getCues(long j7);

    long getEventTime(int i7);

    int getEventTimeCount();

    int getNextEventTimeIndex(long j7);
}
