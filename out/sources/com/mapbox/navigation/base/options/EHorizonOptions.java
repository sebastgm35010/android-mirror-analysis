package com.mapbox.navigation.base.options;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u001dB1\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0018\u001a\u00020\u0005H\u0016J\u0006\u0010\u0019\u001a\u00020\u001aJ\b\u0010\u001b\u001a\u00020\u001cH\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/mapbox/navigation/base/options/EHorizonOptions;", "", "length", "", "expansion", "", "branchLength", "minTimeDeltaBetweenUpdates", "alertServiceOptions", "Lcom/mapbox/navigation/base/options/AlertServiceOptions;", "(DIDLjava/lang/Double;Lcom/mapbox/navigation/base/options/AlertServiceOptions;)V", "getAlertServiceOptions", "()Lcom/mapbox/navigation/base/options/AlertServiceOptions;", "getBranchLength", "()D", "getExpansion", "()I", "getLength", "getMinTimeDeltaBetweenUpdates", "()Ljava/lang/Double;", "Ljava/lang/Double;", "equals", "", "other", "hashCode", "toBuilder", "Lcom/mapbox/navigation/base/options/EHorizonOptions$Builder;", "toString", "", "Builder", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class EHorizonOptions {

    @NotNull
    private final AlertServiceOptions alertServiceOptions;
    private final double branchLength;
    private final int expansion;
    private final double length;

    @Nullable
    private final Double minTimeDeltaBetweenUpdates;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006J\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0006J\u0015\u0010\n\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/mapbox/navigation/base/options/EHorizonOptions$Builder;", "", "()V", "alertServiceOptions", "Lcom/mapbox/navigation/base/options/AlertServiceOptions;", "branchLength", "", "expansion", "", "length", "minTimeDeltaBetweenUpdates", "Ljava/lang/Double;", "build", "Lcom/mapbox/navigation/base/options/EHorizonOptions;", "(Ljava/lang/Double;)Lcom/mapbox/navigation/base/options/EHorizonOptions$Builder;", "Companion", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {

        @NotNull
        private static final Companion Companion = new Companion(null);

        @Deprecated
        private static final double DEFAULT_BRANCH_LENGTH = 50.0d;

        @Deprecated
        private static final int DEFAULT_EXPANSION = 0;

        @Deprecated
        private static final double DEFAULT_LENGTH = 500.0d;

        @Deprecated
        @Nullable
        private static final Void DEFAULT_MIN_DELTA = null;
        private int expansion;
        private double length = DEFAULT_LENGTH;
        private double branchLength = DEFAULT_BRANCH_LENGTH;

        @Nullable
        private Double minTimeDeltaBetweenUpdates = (Double) DEFAULT_MIN_DELTA;

        @NotNull
        private AlertServiceOptions alertServiceOptions = new AlertServiceOptions.Builder().build();

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/mapbox/navigation/base/options/EHorizonOptions$Builder$Companion;", "", "()V", "DEFAULT_BRANCH_LENGTH", "", "DEFAULT_EXPANSION", "", "DEFAULT_LENGTH", "DEFAULT_MIN_DELTA", "", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        private static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }
        }

        @NotNull
        public final Builder alertServiceOptions(@NotNull AlertServiceOptions alertServiceOptions) {
            Intrinsics.j(alertServiceOptions, "alertServiceOptions");
            this.alertServiceOptions = alertServiceOptions;
            return this;
        }

        @NotNull
        public final Builder branchLength(double branchLength) {
            if (branchLength < 0.0d) {
                throw new IllegalArgumentException("EHorizonOptions.branchLength can't be negative.");
            }
            this.branchLength = branchLength;
            return this;
        }

        @NotNull
        public final EHorizonOptions build() {
            return new EHorizonOptions(this.length, this.expansion, this.branchLength, this.minTimeDeltaBetweenUpdates, this.alertServiceOptions, null);
        }

        @NotNull
        public final Builder expansion(int expansion) {
            if (expansion < 0) {
                throw new IllegalArgumentException("EHorizonOptions.expansion can't be negative.");
            }
            this.expansion = expansion;
            return this;
        }

        @NotNull
        public final Builder length(double length) {
            if (length < 0.0d) {
                throw new IllegalArgumentException("EHorizonOptions.length can't be negative.");
            }
            this.length = length;
            return this;
        }

        @NotNull
        public final Builder minTimeDeltaBetweenUpdates(@Nullable Double minTimeDeltaBetweenUpdates) {
            if (minTimeDeltaBetweenUpdates != null && minTimeDeltaBetweenUpdates.doubleValue() < 0.0d) {
                throw new IllegalArgumentException("EHorizonOptions.minTimeDeltaBetweenUpdates can't be negative.");
            }
            this.minTimeDeltaBetweenUpdates = minTimeDeltaBetweenUpdates;
            return this;
        }
    }

    public /* synthetic */ EHorizonOptions(double d7, int i7, double d8, Double d9, AlertServiceOptions alertServiceOptions, DefaultConstructorMarker defaultConstructorMarker) {
        this(d7, i7, d8, d9, alertServiceOptions);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(EHorizonOptions.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.base.options.EHorizonOptions");
        }
        EHorizonOptions eHorizonOptions = (EHorizonOptions) other;
        return this.length == eHorizonOptions.length && this.expansion == eHorizonOptions.expansion && this.branchLength == eHorizonOptions.branchLength && Intrinsics.c(this.minTimeDeltaBetweenUpdates, eHorizonOptions.minTimeDeltaBetweenUpdates) && Intrinsics.e(this.alertServiceOptions, eHorizonOptions.alertServiceOptions);
    }

    @NotNull
    public final AlertServiceOptions getAlertServiceOptions() {
        return this.alertServiceOptions;
    }

    public final double getBranchLength() {
        return this.branchLength;
    }

    public final int getExpansion() {
        return this.expansion;
    }

    public final double getLength() {
        return this.length;
    }

    @Nullable
    public final Double getMinTimeDeltaBetweenUpdates() {
        return this.minTimeDeltaBetweenUpdates;
    }

    public int hashCode() {
        int iHashCode = ((((Double.hashCode(this.length) * 31) + Integer.hashCode(this.expansion)) * 31) + Double.hashCode(this.branchLength)) * 31;
        Double d7 = this.minTimeDeltaBetweenUpdates;
        return ((iHashCode + (d7 != null ? d7.hashCode() : 0)) * 31) + this.alertServiceOptions.hashCode();
    }

    @NotNull
    public final Builder toBuilder() {
        Builder builder = new Builder();
        builder.length(getLength());
        builder.expansion(getExpansion());
        builder.branchLength(getBranchLength());
        builder.minTimeDeltaBetweenUpdates(getMinTimeDeltaBetweenUpdates());
        builder.alertServiceOptions(getAlertServiceOptions());
        return builder;
    }

    @NotNull
    public String toString() {
        return "EHorizonOptions(length=" + this.length + ", expansion=" + this.expansion + ", branchLength=" + this.branchLength + ", minTimeDeltaBetweenUpdates=" + this.minTimeDeltaBetweenUpdates + ", alertServiceOptions=" + this.alertServiceOptions + ')';
    }

    private EHorizonOptions(double d7, int i7, double d8, Double d9, AlertServiceOptions alertServiceOptions) {
        this.length = d7;
        this.expansion = i7;
        this.branchLength = d8;
        this.minTimeDeltaBetweenUpdates = d9;
        this.alertServiceOptions = alertServiceOptions;
    }
}
