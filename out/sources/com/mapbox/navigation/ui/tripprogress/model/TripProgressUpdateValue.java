package com.mapbox.navigation.ui.tripprogress.model;

import androidx.annotation.ColorInt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001BA\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\b\u0001\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/mapbox/navigation/ui/tripprogress/model/TripProgressUpdateValue;", "", "estimatedTimeToArrival", "", "distanceRemaining", "", "currentLegTimeRemaining", "totalTimeRemaining", "percentRouteTraveled", "trafficCongestionColor", "", "formatter", "Lcom/mapbox/navigation/ui/tripprogress/model/TripProgressUpdateFormatter;", "(JDDDDILcom/mapbox/navigation/ui/tripprogress/model/TripProgressUpdateFormatter;)V", "getCurrentLegTimeRemaining", "()D", "getDistanceRemaining", "getEstimatedTimeToArrival", "()J", "getFormatter", "()Lcom/mapbox/navigation/ui/tripprogress/model/TripProgressUpdateFormatter;", "getPercentRouteTraveled", "getTotalTimeRemaining", "getTrafficCongestionColor", "()I", "libnavui-tripprogress_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class TripProgressUpdateValue {
    private final double currentLegTimeRemaining;
    private final double distanceRemaining;
    private final long estimatedTimeToArrival;

    @NotNull
    private final TripProgressUpdateFormatter formatter;
    private final double percentRouteTraveled;
    private final double totalTimeRemaining;
    private final int trafficCongestionColor;

    public TripProgressUpdateValue(long j7, double d7, double d8, double d9, double d10, @ColorInt int i7, @NotNull TripProgressUpdateFormatter formatter) {
        Intrinsics.j(formatter, "formatter");
        this.estimatedTimeToArrival = j7;
        this.distanceRemaining = d7;
        this.currentLegTimeRemaining = d8;
        this.totalTimeRemaining = d9;
        this.percentRouteTraveled = d10;
        this.trafficCongestionColor = i7;
        this.formatter = formatter;
    }

    public final double getCurrentLegTimeRemaining() {
        return this.currentLegTimeRemaining;
    }

    public final double getDistanceRemaining() {
        return this.distanceRemaining;
    }

    public final long getEstimatedTimeToArrival() {
        return this.estimatedTimeToArrival;
    }

    @NotNull
    public final TripProgressUpdateFormatter getFormatter() {
        return this.formatter;
    }

    public final double getPercentRouteTraveled() {
        return this.percentRouteTraveled;
    }

    public final double getTotalTimeRemaining() {
        return this.totalTimeRemaining;
    }

    public final int getTrafficCongestionColor() {
        return this.trafficCongestionColor;
    }
}
