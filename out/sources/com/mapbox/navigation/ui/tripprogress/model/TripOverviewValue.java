package com.mapbox.navigation.ui.tripprogress.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B5\b\u0000\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/mapbox/navigation/ui/tripprogress/model/TripOverviewValue;", "", "routeLegTripDetail", "", "Lcom/mapbox/navigation/ui/tripprogress/model/RouteLegTripOverview;", "totalTime", "", "totalDistance", "totalEstimatedTimeToArrival", "", "formatter", "Lcom/mapbox/navigation/ui/tripprogress/model/TripProgressUpdateFormatter;", "(Ljava/util/List;DDJLcom/mapbox/navigation/ui/tripprogress/model/TripProgressUpdateFormatter;)V", "getFormatter", "()Lcom/mapbox/navigation/ui/tripprogress/model/TripProgressUpdateFormatter;", "getRouteLegTripDetail", "()Ljava/util/List;", "getTotalDistance", "()D", "getTotalEstimatedTimeToArrival", "()J", "getTotalTime", "libnavui-tripprogress_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class TripOverviewValue {

    @NotNull
    private final TripProgressUpdateFormatter formatter;

    @NotNull
    private final List<RouteLegTripOverview> routeLegTripDetail;
    private final double totalDistance;
    private final long totalEstimatedTimeToArrival;
    private final double totalTime;

    public TripOverviewValue(@NotNull List<RouteLegTripOverview> routeLegTripDetail, double d7, double d8, long j7, @NotNull TripProgressUpdateFormatter formatter) {
        Intrinsics.j(routeLegTripDetail, "routeLegTripDetail");
        Intrinsics.j(formatter, "formatter");
        this.routeLegTripDetail = routeLegTripDetail;
        this.totalTime = d7;
        this.totalDistance = d8;
        this.totalEstimatedTimeToArrival = j7;
        this.formatter = formatter;
    }

    @NotNull
    public final TripProgressUpdateFormatter getFormatter() {
        return this.formatter;
    }

    @NotNull
    public final List<RouteLegTripOverview> getRouteLegTripDetail() {
        return this.routeLegTripDetail;
    }

    public final double getTotalDistance() {
        return this.totalDistance;
    }

    public final long getTotalEstimatedTimeToArrival() {
        return this.totalEstimatedTimeToArrival;
    }

    public final double getTotalTime() {
        return this.totalTime;
    }
}
