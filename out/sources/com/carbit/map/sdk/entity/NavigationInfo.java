package com.carbit.map.sdk.entity;

import com.mapbox.navigation.ui.tripprogress.model.TripProgressUpdateValue;
import com.mapbox.turf.TurfConstants;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0002\u0010\u000bBU\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u0007\u0012\u0006\u0010\u0010\u001a\u00020\u0007\u0012\u0006\u0010\u0011\u001a\u00020\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0002\u0010\u0012J\t\u0010 \u001a\u00020\rHÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0007HÆ\u0003J\t\u0010(\u001a\u00020\u0007HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003Jm\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u0005HÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u000f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\u0011\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0011\u0010\u0010\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001a¨\u00061"}, d2 = {"Lcom/carbit/map/sdk/entity/NavigationInfo;", "", "tripProgressValue", "Lcom/mapbox/navigation/ui/tripprogress/model/TripProgressUpdateValue;", "nextIntention", "", "nextDistanceRemaining", "", TurfConstants.UNIT_DEGREES, "modifier", "type", "(Lcom/mapbox/navigation/ui/tripprogress/model/TripProgressUpdateValue;Ljava/lang/String;DDLjava/lang/String;Ljava/lang/String;)V", "estimatedTimeToArrival", "", "distanceRemaining", "currentLegTimeRemaining", "totalTimeRemaining", "percentRouteTraveled", "(JDDDDLjava/lang/String;DDLjava/lang/String;Ljava/lang/String;)V", "getCurrentLegTimeRemaining", "()D", "getDegrees", "getDistanceRemaining", "getEstimatedTimeToArrival", "()J", "getModifier", "()Ljava/lang/String;", "getNextDistanceRemaining", "getNextIntention", "getPercentRouteTraveled", "getTotalTimeRemaining", "getType", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class NavigationInfo {
    private final double currentLegTimeRemaining;
    private final double degrees;
    private final double distanceRemaining;
    private final long estimatedTimeToArrival;

    @NotNull
    private final String modifier;
    private final double nextDistanceRemaining;

    @NotNull
    private final String nextIntention;
    private final double percentRouteTraveled;
    private final double totalTimeRemaining;

    @NotNull
    private final String type;

    public NavigationInfo(long j7, double d7, double d8, double d9, double d10, @NotNull String nextIntention, double d11, double d12, @NotNull String modifier, @NotNull String type) {
        Intrinsics.j(nextIntention, "nextIntention");
        Intrinsics.j(modifier, "modifier");
        Intrinsics.j(type, "type");
        this.estimatedTimeToArrival = j7;
        this.distanceRemaining = d7;
        this.currentLegTimeRemaining = d8;
        this.totalTimeRemaining = d9;
        this.percentRouteTraveled = d10;
        this.nextIntention = nextIntention;
        this.nextDistanceRemaining = d11;
        this.degrees = d12;
        this.modifier = modifier;
        this.type = type;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getEstimatedTimeToArrival() {
        return this.estimatedTimeToArrival;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getDistanceRemaining() {
        return this.distanceRemaining;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getCurrentLegTimeRemaining() {
        return this.currentLegTimeRemaining;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getTotalTimeRemaining() {
        return this.totalTimeRemaining;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getPercentRouteTraveled() {
        return this.percentRouteTraveled;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getNextIntention() {
        return this.nextIntention;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final double getNextDistanceRemaining() {
        return this.nextDistanceRemaining;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final double getDegrees() {
        return this.degrees;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getModifier() {
        return this.modifier;
    }

    @NotNull
    public final NavigationInfo copy(long estimatedTimeToArrival, double distanceRemaining, double currentLegTimeRemaining, double totalTimeRemaining, double percentRouteTraveled, @NotNull String nextIntention, double nextDistanceRemaining, double degrees, @NotNull String modifier, @NotNull String type) {
        Intrinsics.j(nextIntention, "nextIntention");
        Intrinsics.j(modifier, "modifier");
        Intrinsics.j(type, "type");
        return new NavigationInfo(estimatedTimeToArrival, distanceRemaining, currentLegTimeRemaining, totalTimeRemaining, percentRouteTraveled, nextIntention, nextDistanceRemaining, degrees, modifier, type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavigationInfo)) {
            return false;
        }
        NavigationInfo navigationInfo = (NavigationInfo) other;
        return this.estimatedTimeToArrival == navigationInfo.estimatedTimeToArrival && Intrinsics.e(Double.valueOf(this.distanceRemaining), Double.valueOf(navigationInfo.distanceRemaining)) && Intrinsics.e(Double.valueOf(this.currentLegTimeRemaining), Double.valueOf(navigationInfo.currentLegTimeRemaining)) && Intrinsics.e(Double.valueOf(this.totalTimeRemaining), Double.valueOf(navigationInfo.totalTimeRemaining)) && Intrinsics.e(Double.valueOf(this.percentRouteTraveled), Double.valueOf(navigationInfo.percentRouteTraveled)) && Intrinsics.e(this.nextIntention, navigationInfo.nextIntention) && Intrinsics.e(Double.valueOf(this.nextDistanceRemaining), Double.valueOf(navigationInfo.nextDistanceRemaining)) && Intrinsics.e(Double.valueOf(this.degrees), Double.valueOf(navigationInfo.degrees)) && Intrinsics.e(this.modifier, navigationInfo.modifier) && Intrinsics.e(this.type, navigationInfo.type);
    }

    public final double getCurrentLegTimeRemaining() {
        return this.currentLegTimeRemaining;
    }

    public final double getDegrees() {
        return this.degrees;
    }

    public final double getDistanceRemaining() {
        return this.distanceRemaining;
    }

    public final long getEstimatedTimeToArrival() {
        return this.estimatedTimeToArrival;
    }

    @NotNull
    public final String getModifier() {
        return this.modifier;
    }

    public final double getNextDistanceRemaining() {
        return this.nextDistanceRemaining;
    }

    @NotNull
    public final String getNextIntention() {
        return this.nextIntention;
    }

    public final double getPercentRouteTraveled() {
        return this.percentRouteTraveled;
    }

    public final double getTotalTimeRemaining() {
        return this.totalTimeRemaining;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((((((((((((((Long.hashCode(this.estimatedTimeToArrival) * 31) + Double.hashCode(this.distanceRemaining)) * 31) + Double.hashCode(this.currentLegTimeRemaining)) * 31) + Double.hashCode(this.totalTimeRemaining)) * 31) + Double.hashCode(this.percentRouteTraveled)) * 31) + this.nextIntention.hashCode()) * 31) + Double.hashCode(this.nextDistanceRemaining)) * 31) + Double.hashCode(this.degrees)) * 31) + this.modifier.hashCode()) * 31) + this.type.hashCode();
    }

    @NotNull
    public String toString() {
        return "NavigationInfo(estimatedTimeToArrival=" + this.estimatedTimeToArrival + ", distanceRemaining=" + this.distanceRemaining + ", currentLegTimeRemaining=" + this.currentLegTimeRemaining + ", totalTimeRemaining=" + this.totalTimeRemaining + ", percentRouteTraveled=" + this.percentRouteTraveled + ", nextIntention=" + this.nextIntention + ", nextDistanceRemaining=" + this.nextDistanceRemaining + ", degrees=" + this.degrees + ", modifier=" + this.modifier + ", type=" + this.type + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NavigationInfo(@NotNull TripProgressUpdateValue tripProgressValue, @NotNull String nextIntention, double d7, double d8, @NotNull String modifier, @NotNull String type) {
        this(tripProgressValue.getEstimatedTimeToArrival(), tripProgressValue.getDistanceRemaining(), tripProgressValue.getCurrentLegTimeRemaining(), tripProgressValue.getTotalTimeRemaining(), tripProgressValue.getPercentRouteTraveled(), nextIntention, d7, d8, modifier, type);
        Intrinsics.j(tripProgressValue, "tripProgressValue");
        Intrinsics.j(nextIntention, "nextIntention");
        Intrinsics.j(modifier, "modifier");
        Intrinsics.j(type, "type");
    }
}
