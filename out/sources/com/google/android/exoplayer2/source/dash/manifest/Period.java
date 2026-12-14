package com.google.android.exoplayer2.source.dash.manifest;

import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class Period {
    public final List<AdaptationSet> adaptationSets;

    @Nullable
    public final Descriptor assetIdentifier;
    public final List<EventStream> eventStreams;

    @Nullable
    public final String id;
    public final long startMs;

    public Period(@Nullable String str, long j7, List<AdaptationSet> list) {
        this(str, j7, list, Collections.emptyList(), null);
    }

    public int getAdaptationSetIndex(int i7) {
        int size = this.adaptationSets.size();
        for (int i8 = 0; i8 < size; i8++) {
            if (this.adaptationSets.get(i8).type == i7) {
                return i8;
            }
        }
        return -1;
    }

    public Period(@Nullable String str, long j7, List<AdaptationSet> list, List<EventStream> list2) {
        this(str, j7, list, list2, null);
    }

    public Period(@Nullable String str, long j7, List<AdaptationSet> list, List<EventStream> list2, @Nullable Descriptor descriptor) {
        this.id = str;
        this.startMs = j7;
        this.adaptationSets = Collections.unmodifiableList(list);
        this.eventStreams = Collections.unmodifiableList(list2);
        this.assetIdentifier = descriptor;
    }
}
