package com.google.android.exoplayer2.source.dash.manifest;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.offline.FilterableManifest;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DashManifest implements FilterableManifest<DashManifest> {
    public final long availabilityStartTimeMs;
    public final long durationMs;
    public final boolean dynamic;

    @Nullable
    public final Uri location;
    public final long minBufferTimeMs;
    public final long minUpdatePeriodMs;
    private final List<Period> periods;

    @Nullable
    public final ProgramInformation programInformation;
    public final long publishTimeMs;

    @Nullable
    public final ServiceDescriptionElement serviceDescription;
    public final long suggestedPresentationDelayMs;
    public final long timeShiftBufferDepthMs;

    @Nullable
    public final UtcTimingElement utcTiming;

    public DashManifest(long j7, long j8, long j9, boolean z6, long j10, long j11, long j12, long j13, @Nullable ProgramInformation programInformation, @Nullable UtcTimingElement utcTimingElement, @Nullable ServiceDescriptionElement serviceDescriptionElement, @Nullable Uri uri, List<Period> list) {
        this.availabilityStartTimeMs = j7;
        this.durationMs = j8;
        this.minBufferTimeMs = j9;
        this.dynamic = z6;
        this.minUpdatePeriodMs = j10;
        this.timeShiftBufferDepthMs = j11;
        this.suggestedPresentationDelayMs = j12;
        this.publishTimeMs = j13;
        this.programInformation = programInformation;
        this.utcTiming = utcTimingElement;
        this.location = uri;
        this.serviceDescription = serviceDescriptionElement;
        this.periods = list == null ? Collections.emptyList() : list;
    }

    private static ArrayList<AdaptationSet> copyAdaptationSets(List<AdaptationSet> list, LinkedList<StreamKey> linkedList) {
        StreamKey streamKeyPoll = linkedList.poll();
        int i7 = streamKeyPoll.periodIndex;
        ArrayList<AdaptationSet> arrayList = new ArrayList<>();
        do {
            int i8 = streamKeyPoll.groupIndex;
            AdaptationSet adaptationSet = list.get(i8);
            List<Representation> list2 = adaptationSet.representations;
            ArrayList arrayList2 = new ArrayList();
            do {
                arrayList2.add(list2.get(streamKeyPoll.streamIndex));
                streamKeyPoll = linkedList.poll();
                if (streamKeyPoll.periodIndex != i7) {
                    break;
                }
            } while (streamKeyPoll.groupIndex == i8);
            arrayList.add(new AdaptationSet(adaptationSet.id, adaptationSet.type, arrayList2, adaptationSet.accessibilityDescriptors, adaptationSet.essentialProperties, adaptationSet.supplementalProperties));
        } while (streamKeyPoll.periodIndex == i7);
        linkedList.addFirst(streamKeyPoll);
        return arrayList;
    }

    @Override // com.google.android.exoplayer2.offline.FilterableManifest
    public /* bridge */ /* synthetic */ DashManifest copy(List list) {
        return copy((List<StreamKey>) list);
    }

    public final Period getPeriod(int i7) {
        return this.periods.get(i7);
    }

    public final int getPeriodCount() {
        return this.periods.size();
    }

    public final long getPeriodDurationMs(int i7) {
        long j7;
        long j8;
        if (i7 == this.periods.size() - 1) {
            j7 = this.durationMs;
            if (j7 == C.TIME_UNSET) {
                return C.TIME_UNSET;
            }
            j8 = this.periods.get(i7).startMs;
        } else {
            j7 = this.periods.get(i7 + 1).startMs;
            j8 = this.periods.get(i7).startMs;
        }
        return j7 - j8;
    }

    public final long getPeriodDurationUs(int i7) {
        return Util.msToUs(getPeriodDurationMs(i7));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer2.offline.FilterableManifest
    public final DashManifest copy(List<StreamKey> list) {
        long j7;
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new StreamKey(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j8 = 0;
        int i7 = 0;
        while (true) {
            int periodCount = getPeriodCount();
            j7 = C.TIME_UNSET;
            if (i7 >= periodCount) {
                break;
            }
            if (((StreamKey) linkedList.peek()).periodIndex != i7) {
                long periodDurationMs = getPeriodDurationMs(i7);
                if (periodDurationMs != C.TIME_UNSET) {
                    j8 += periodDurationMs;
                }
            } else {
                Period period = getPeriod(i7);
                arrayList.add(new Period(period.id, period.startMs - j8, copyAdaptationSets(period.adaptationSets, linkedList), period.eventStreams));
            }
            i7++;
        }
        long j9 = this.durationMs;
        if (j9 != C.TIME_UNSET) {
            j7 = j9 - j8;
        }
        return new DashManifest(this.availabilityStartTimeMs, j7, this.minBufferTimeMs, this.dynamic, this.minUpdatePeriodMs, this.timeShiftBufferDepthMs, this.suggestedPresentationDelayMs, this.publishTimeMs, this.programInformation, this.utcTiming, this.serviceDescription, this.location, arrayList);
    }
}
