package com.mapbox.navigation.core.telemetry;

import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003¢\u0006\u0002\u0010\u000bJ\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003JG\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\u0003HÖ\u0001J\u0006\u0010,\u001a\u00020\u001fJ\u0006\u0010-\u001a\u00020\u001fJ\t\u0010.\u001a\u00020/HÖ\u0001R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\r\"\u0004\b\u001d\u0010\u000f¨\u00060"}, d2 = {"Lcom/mapbox/navigation/core/telemetry/DynamicSessionValues;", "", "rerouteCount", "", "timeOfReroute", "", "timeSinceLastReroute", "driverModeArrivalTime", "Ljava/util/Date;", "currentDistanceTraveled", "accumulatedDistanceTraveled", "(IJILjava/util/Date;II)V", "getAccumulatedDistanceTraveled", "()I", "setAccumulatedDistanceTraveled", "(I)V", "getCurrentDistanceTraveled", "setCurrentDistanceTraveled", "getDriverModeArrivalTime", "()Ljava/util/Date;", "setDriverModeArrivalTime", "(Ljava/util/Date;)V", "getRerouteCount", "setRerouteCount", "getTimeOfReroute", "()J", "setTimeOfReroute", "(J)V", "getTimeSinceLastReroute", "setTimeSinceLastReroute", "accumulateDistanceTraveled", "", "distance", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "reset", "resetCurrentDistanceTraveled", "toString", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
final /* data */ class DynamicSessionValues {
    private int accumulatedDistanceTraveled;
    private int currentDistanceTraveled;

    @Nullable
    private Date driverModeArrivalTime;
    private int rerouteCount;
    private long timeOfReroute;
    private int timeSinceLastReroute;

    public DynamicSessionValues() {
        this(0, 0L, 0, null, 0, 0, 63, null);
    }

    public static /* synthetic */ DynamicSessionValues copy$default(DynamicSessionValues dynamicSessionValues, int i7, long j7, int i8, Date date, int i9, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i7 = dynamicSessionValues.rerouteCount;
        }
        if ((i11 & 2) != 0) {
            j7 = dynamicSessionValues.timeOfReroute;
        }
        long j8 = j7;
        if ((i11 & 4) != 0) {
            i8 = dynamicSessionValues.timeSinceLastReroute;
        }
        int i12 = i8;
        if ((i11 & 8) != 0) {
            date = dynamicSessionValues.driverModeArrivalTime;
        }
        Date date2 = date;
        if ((i11 & 16) != 0) {
            i9 = dynamicSessionValues.currentDistanceTraveled;
        }
        int i13 = i9;
        if ((i11 & 32) != 0) {
            i10 = dynamicSessionValues.accumulatedDistanceTraveled;
        }
        return dynamicSessionValues.copy(i7, j8, i12, date2, i13, i10);
    }

    public final void accumulateDistanceTraveled(int distance) {
        this.accumulatedDistanceTraveled += distance;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRerouteCount() {
        return this.rerouteCount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getTimeOfReroute() {
        return this.timeOfReroute;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTimeSinceLastReroute() {
        return this.timeSinceLastReroute;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Date getDriverModeArrivalTime() {
        return this.driverModeArrivalTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getCurrentDistanceTraveled() {
        return this.currentDistanceTraveled;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getAccumulatedDistanceTraveled() {
        return this.accumulatedDistanceTraveled;
    }

    @NotNull
    public final DynamicSessionValues copy(int rerouteCount, long timeOfReroute, int timeSinceLastReroute, @Nullable Date driverModeArrivalTime, int currentDistanceTraveled, int accumulatedDistanceTraveled) {
        return new DynamicSessionValues(rerouteCount, timeOfReroute, timeSinceLastReroute, driverModeArrivalTime, currentDistanceTraveled, accumulatedDistanceTraveled);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DynamicSessionValues)) {
            return false;
        }
        DynamicSessionValues dynamicSessionValues = (DynamicSessionValues) other;
        return this.rerouteCount == dynamicSessionValues.rerouteCount && this.timeOfReroute == dynamicSessionValues.timeOfReroute && this.timeSinceLastReroute == dynamicSessionValues.timeSinceLastReroute && Intrinsics.e(this.driverModeArrivalTime, dynamicSessionValues.driverModeArrivalTime) && this.currentDistanceTraveled == dynamicSessionValues.currentDistanceTraveled && this.accumulatedDistanceTraveled == dynamicSessionValues.accumulatedDistanceTraveled;
    }

    public final int getAccumulatedDistanceTraveled() {
        return this.accumulatedDistanceTraveled;
    }

    public final int getCurrentDistanceTraveled() {
        return this.currentDistanceTraveled;
    }

    @Nullable
    public final Date getDriverModeArrivalTime() {
        return this.driverModeArrivalTime;
    }

    public final int getRerouteCount() {
        return this.rerouteCount;
    }

    public final long getTimeOfReroute() {
        return this.timeOfReroute;
    }

    public final int getTimeSinceLastReroute() {
        return this.timeSinceLastReroute;
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.rerouteCount) * 31) + Long.hashCode(this.timeOfReroute)) * 31) + Integer.hashCode(this.timeSinceLastReroute)) * 31;
        Date date = this.driverModeArrivalTime;
        return ((((iHashCode + (date == null ? 0 : date.hashCode())) * 31) + Integer.hashCode(this.currentDistanceTraveled)) * 31) + Integer.hashCode(this.accumulatedDistanceTraveled);
    }

    public final void reset() {
        this.rerouteCount = 0;
        this.timeOfReroute = 0L;
        this.timeSinceLastReroute = 0;
        this.driverModeArrivalTime = null;
        this.currentDistanceTraveled = 0;
        this.accumulatedDistanceTraveled = 0;
    }

    public final void resetCurrentDistanceTraveled() {
        this.currentDistanceTraveled = 0;
    }

    public final void setAccumulatedDistanceTraveled(int i7) {
        this.accumulatedDistanceTraveled = i7;
    }

    public final void setCurrentDistanceTraveled(int i7) {
        this.currentDistanceTraveled = i7;
    }

    public final void setDriverModeArrivalTime(@Nullable Date date) {
        this.driverModeArrivalTime = date;
    }

    public final void setRerouteCount(int i7) {
        this.rerouteCount = i7;
    }

    public final void setTimeOfReroute(long j7) {
        this.timeOfReroute = j7;
    }

    public final void setTimeSinceLastReroute(int i7) {
        this.timeSinceLastReroute = i7;
    }

    @NotNull
    public String toString() {
        return "DynamicSessionValues(rerouteCount=" + this.rerouteCount + ", timeOfReroute=" + this.timeOfReroute + ", timeSinceLastReroute=" + this.timeSinceLastReroute + ", driverModeArrivalTime=" + this.driverModeArrivalTime + ", currentDistanceTraveled=" + this.currentDistanceTraveled + ", accumulatedDistanceTraveled=" + this.accumulatedDistanceTraveled + ')';
    }

    public DynamicSessionValues(int i7, long j7, int i8, @Nullable Date date, int i9, int i10) {
        this.rerouteCount = i7;
        this.timeOfReroute = j7;
        this.timeSinceLastReroute = i8;
        this.driverModeArrivalTime = date;
        this.currentDistanceTraveled = i9;
        this.accumulatedDistanceTraveled = i10;
    }

    public /* synthetic */ DynamicSessionValues(int i7, long j7, int i8, Date date, int i9, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i7, (i11 & 2) != 0 ? 0L : j7, (i11 & 4) != 0 ? 0 : i8, (i11 & 8) != 0 ? null : date, (i11 & 16) != 0 ? 0 : i9, (i11 & 32) != 0 ? 0 : i10);
    }
}
