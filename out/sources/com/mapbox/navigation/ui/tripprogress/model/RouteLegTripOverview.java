package com.mapbox.navigation.ui.tripprogress.model;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\u0018\u00002\u00020\u0001B'\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/ui/tripprogress/model/RouteLegTripOverview;", "", "legIndex", "", "legTime", "", "legDistance", "estimatedTimeToArrival", "", "(IDDJ)V", "getEstimatedTimeToArrival", "()J", "getLegDistance", "()D", "getLegIndex", "()I", "getLegTime", "libnavui-tripprogress_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RouteLegTripOverview {
    private final long estimatedTimeToArrival;
    private final double legDistance;
    private final int legIndex;
    private final double legTime;

    public RouteLegTripOverview(int i7, double d7, double d8, long j7) {
        this.legIndex = i7;
        this.legTime = d7;
        this.legDistance = d8;
        this.estimatedTimeToArrival = j7;
    }

    public final long getEstimatedTimeToArrival() {
        return this.estimatedTimeToArrival;
    }

    public final double getLegDistance() {
        return this.legDistance;
    }

    public final int getLegIndex() {
        return this.legIndex;
    }

    public final double getLegTime() {
        return this.legTime;
    }
}
