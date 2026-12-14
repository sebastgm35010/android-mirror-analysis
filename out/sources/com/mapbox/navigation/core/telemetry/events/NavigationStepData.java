package com.mapbox.navigation.core.telemetry.events;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010$\u001a\u00020\u0006H\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\bR\u0011\u0010\r\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0015\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0012R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0012¨\u0006%"}, d2 = {"Lcom/mapbox/navigation/core/telemetry/events/NavigationStepData;", "", "metricsRouteProgress", "Lcom/mapbox/navigation/core/telemetry/events/MetricsRouteProgress;", "(Lcom/mapbox/navigation/core/telemetry/events/MetricsRouteProgress;)V", "distance", "", "getDistance", "()I", "distanceRemaining", "getDistanceRemaining", "duration", "getDuration", "durationRemaining", "getDurationRemaining", "previousInstruction", "", "getPreviousInstruction", "()Ljava/lang/String;", "previousModifier", "getPreviousModifier", "previousName", "getPreviousName", "previousType", "getPreviousType", "upcomingInstruction", "getUpcomingInstruction", "upcomingModifier", "getUpcomingModifier", "upcomingName", "getUpcomingName", "upcomingType", "getUpcomingType", "equals", "", "other", "hashCode", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class NavigationStepData {
    private final int distance;
    private final int distanceRemaining;
    private final int duration;
    private final int durationRemaining;

    @Nullable
    private final String previousInstruction;

    @Nullable
    private final String previousModifier;

    @NotNull
    private final String previousName;

    @Nullable
    private final String previousType;

    @Nullable
    private final String upcomingInstruction;

    @Nullable
    private final String upcomingModifier;

    @Nullable
    private final String upcomingName;

    @Nullable
    private final String upcomingType;

    public NavigationStepData(@NotNull MetricsRouteProgress metricsRouteProgress) {
        Intrinsics.j(metricsRouteProgress, "metricsRouteProgress");
        String upcomingStepInstruction = metricsRouteProgress.getUpcomingStepInstruction();
        String str = null;
        this.upcomingInstruction = (upcomingStepInstruction == null || StringsKt__StringsKt.c0(upcomingStepInstruction)) ? null : upcomingStepInstruction;
        this.upcomingModifier = metricsRouteProgress.getUpcomingStepModifier();
        this.upcomingName = metricsRouteProgress.getUpcomingStepName();
        String upcomingStepType = metricsRouteProgress.getUpcomingStepType();
        this.upcomingType = (upcomingStepType == null || StringsKt__StringsKt.c0(upcomingStepType)) ? null : upcomingStepType;
        String previousStepInstruction = metricsRouteProgress.getPreviousStepInstruction();
        this.previousInstruction = (previousStepInstruction == null || StringsKt__StringsKt.c0(previousStepInstruction)) ? null : previousStepInstruction;
        this.previousModifier = metricsRouteProgress.getPreviousStepModifier();
        this.previousName = metricsRouteProgress.getPreviousStepName();
        String previousStepType = metricsRouteProgress.getPreviousStepType();
        if (previousStepType != null && !StringsKt__StringsKt.c0(previousStepType)) {
            str = previousStepType;
        }
        this.previousType = str;
        this.distance = metricsRouteProgress.getCurrentStepDistance();
        this.duration = metricsRouteProgress.getCurrentStepDuration();
        this.distanceRemaining = metricsRouteProgress.getCurrentStepDistanceRemaining();
        this.durationRemaining = metricsRouteProgress.getCurrentStepDurationRemaining();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(NavigationStepData.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.core.telemetry.events.NavigationStepData");
        }
        NavigationStepData navigationStepData = (NavigationStepData) other;
        return Intrinsics.e(this.upcomingInstruction, navigationStepData.upcomingInstruction) && Intrinsics.e(this.upcomingModifier, navigationStepData.upcomingModifier) && Intrinsics.e(this.upcomingName, navigationStepData.upcomingName) && Intrinsics.e(this.upcomingType, navigationStepData.upcomingType) && Intrinsics.e(this.previousInstruction, navigationStepData.previousInstruction) && Intrinsics.e(this.previousModifier, navigationStepData.previousModifier) && Intrinsics.e(this.previousName, navigationStepData.previousName) && Intrinsics.e(this.previousType, navigationStepData.previousType) && this.distance == navigationStepData.distance && this.duration == navigationStepData.duration && this.distanceRemaining == navigationStepData.distanceRemaining && this.durationRemaining == navigationStepData.durationRemaining;
    }

    public final int getDistance() {
        return this.distance;
    }

    public final int getDistanceRemaining() {
        return this.distanceRemaining;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final int getDurationRemaining() {
        return this.durationRemaining;
    }

    @Nullable
    public final String getPreviousInstruction() {
        return this.previousInstruction;
    }

    @Nullable
    public final String getPreviousModifier() {
        return this.previousModifier;
    }

    @NotNull
    public final String getPreviousName() {
        return this.previousName;
    }

    @Nullable
    public final String getPreviousType() {
        return this.previousType;
    }

    @Nullable
    public final String getUpcomingInstruction() {
        return this.upcomingInstruction;
    }

    @Nullable
    public final String getUpcomingModifier() {
        return this.upcomingModifier;
    }

    @Nullable
    public final String getUpcomingName() {
        return this.upcomingName;
    }

    @Nullable
    public final String getUpcomingType() {
        return this.upcomingType;
    }

    public int hashCode() {
        String str = this.upcomingInstruction;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.upcomingModifier;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.upcomingName;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.upcomingType;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.previousInstruction;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.previousModifier;
        int iHashCode6 = (((iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.previousName.hashCode()) * 31;
        String str7 = this.previousType;
        return ((((((((iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31) + this.distance) * 31) + this.duration) * 31) + this.distanceRemaining) * 31) + this.durationRemaining;
    }
}
