package com.mapbox.navigation.core.adas;

import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.mapbox.navigator.AdasisConfigProfileshortTypeOptions;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001cB7\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\u0013\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0006\u0010\u0015\u001a\u00020\u0016J\r\u0010\u0017\u001a\u00020\u0018H\u0000¢\u0006\u0002\b\u0019J\b\u0010\u001a\u001a\u00020\u001bH\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/mapbox/navigation/core/adas/AdasisConfigProfileShortTypeOptions;", "", "slopeStep", "", "curvature", "roadCondition", "variableSpeedSign", "headingChange", "historyAverageSpeed", "(ZZZZZZ)V", "getCurvature", "()Z", "getHeadingChange", "getHistoryAverageSpeed", "getRoadCondition", "getSlopeStep", "getVariableSpeedSign", "equals", "other", "hashCode", "", "toBuilder", "Lcom/mapbox/navigation/core/adas/AdasisConfigProfileShortTypeOptions$Builder;", "toNativeAdasisConfigProfileShortTypeOptions", "Lcom/mapbox/navigator/AdasisConfigProfileshortTypeOptions;", "toNativeAdasisConfigProfileShortTypeOptions$libnavigation_core_release", "toString", "", "Builder", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@ExperimentalPreviewMapboxNavigationAPI
public final class AdasisConfigProfileShortTypeOptions {
    private final boolean curvature;
    private final boolean headingChange;
    private final boolean historyAverageSpeed;
    private final boolean roadCondition;
    private final boolean slopeStep;
    private final boolean variableSpeedSign;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0004J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0004J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0004J\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/mapbox/navigation/core/adas/AdasisConfigProfileShortTypeOptions$Builder;", "", "()V", "curvature", "", "headingChange", "historyAverageSpeed", "roadCondition", "slopeStep", "variableSpeedSign", "build", "Lcom/mapbox/navigation/core/adas/AdasisConfigProfileShortTypeOptions;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {
        private boolean historyAverageSpeed;
        private boolean slopeStep;
        private boolean variableSpeedSign;
        private boolean curvature = true;
        private boolean roadCondition = true;
        private boolean headingChange = true;

        @NotNull
        public final AdasisConfigProfileShortTypeOptions build() {
            return new AdasisConfigProfileShortTypeOptions(this.slopeStep, this.curvature, this.roadCondition, this.variableSpeedSign, this.headingChange, this.historyAverageSpeed, null);
        }

        @NotNull
        public final Builder curvature(boolean curvature) {
            this.curvature = curvature;
            return this;
        }

        @NotNull
        public final Builder headingChange(boolean headingChange) {
            this.headingChange = headingChange;
            return this;
        }

        @NotNull
        public final Builder historyAverageSpeed(boolean historyAverageSpeed) {
            this.historyAverageSpeed = historyAverageSpeed;
            return this;
        }

        @NotNull
        public final Builder roadCondition(boolean roadCondition) {
            this.roadCondition = roadCondition;
            return this;
        }

        @NotNull
        public final Builder slopeStep(boolean slopeStep) {
            this.slopeStep = slopeStep;
            return this;
        }

        @NotNull
        public final Builder variableSpeedSign(boolean variableSpeedSign) {
            this.variableSpeedSign = variableSpeedSign;
            return this;
        }
    }

    public /* synthetic */ AdasisConfigProfileShortTypeOptions(boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, DefaultConstructorMarker defaultConstructorMarker) {
        this(z6, z7, z8, z9, z10, z11);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(AdasisConfigProfileShortTypeOptions.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.core.adas.AdasisConfigProfileShortTypeOptions");
        }
        AdasisConfigProfileShortTypeOptions adasisConfigProfileShortTypeOptions = (AdasisConfigProfileShortTypeOptions) other;
        return this.slopeStep == adasisConfigProfileShortTypeOptions.slopeStep && this.curvature == adasisConfigProfileShortTypeOptions.curvature && this.roadCondition == adasisConfigProfileShortTypeOptions.roadCondition && this.variableSpeedSign == adasisConfigProfileShortTypeOptions.variableSpeedSign && this.headingChange == adasisConfigProfileShortTypeOptions.headingChange && this.historyAverageSpeed == adasisConfigProfileShortTypeOptions.historyAverageSpeed;
    }

    public final boolean getCurvature() {
        return this.curvature;
    }

    public final boolean getHeadingChange() {
        return this.headingChange;
    }

    public final boolean getHistoryAverageSpeed() {
        return this.historyAverageSpeed;
    }

    public final boolean getRoadCondition() {
        return this.roadCondition;
    }

    public final boolean getSlopeStep() {
        return this.slopeStep;
    }

    public final boolean getVariableSpeedSign() {
        return this.variableSpeedSign;
    }

    public int hashCode() {
        return (((((((((Boolean.hashCode(this.slopeStep) * 31) + Boolean.hashCode(this.curvature)) * 31) + Boolean.hashCode(this.roadCondition)) * 31) + Boolean.hashCode(this.variableSpeedSign)) * 31) + Boolean.hashCode(this.headingChange)) * 31) + Boolean.hashCode(this.historyAverageSpeed);
    }

    @NotNull
    public final Builder toBuilder() {
        return new Builder().slopeStep(this.slopeStep).curvature(this.curvature).roadCondition(this.roadCondition).variableSpeedSign(this.variableSpeedSign).headingChange(this.headingChange).historyAverageSpeed(this.historyAverageSpeed);
    }

    public final /* synthetic */ AdasisConfigProfileshortTypeOptions toNativeAdasisConfigProfileShortTypeOptions$libnavigation_core_release() {
        return new AdasisConfigProfileshortTypeOptions(this.slopeStep, this.curvature, this.roadCondition, this.variableSpeedSign, this.headingChange, this.historyAverageSpeed);
    }

    @NotNull
    public String toString() {
        return "AdasisConfigProfileShortTypeOptions(slopeStep=" + this.slopeStep + ", curvature=" + this.curvature + ", roadCondition=" + this.roadCondition + ", variableSpeedSign=" + this.variableSpeedSign + ", headingChange=" + this.headingChange + "historyAverageSpeed=" + this.historyAverageSpeed + ')';
    }

    private AdasisConfigProfileShortTypeOptions(boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11) {
        this.slopeStep = z6;
        this.curvature = z7;
        this.roadCondition = z8;
        this.variableSpeedSign = z9;
        this.headingChange = z10;
        this.historyAverageSpeed = z11;
    }
}
