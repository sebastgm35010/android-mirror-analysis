package com.mapbox.navigation.ui.tripprogress;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/ui/tripprogress/TripProgressResult;", "", "()V", "RouteProgressCalculation", "TripOverview", "Lcom/mapbox/navigation/ui/tripprogress/TripProgressResult$RouteProgressCalculation;", "Lcom/mapbox/navigation/ui/tripprogress/TripProgressResult$TripOverview;", "libnavui-tripprogress_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class TripProgressResult {

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J;\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001f"}, d2 = {"Lcom/mapbox/navigation/ui/tripprogress/TripProgressResult$RouteProgressCalculation;", "Lcom/mapbox/navigation/ui/tripprogress/TripProgressResult;", "estimatedTimeToArrival", "", "distanceRemaining", "", "currentLegTimeRemaining", "totalTimeRemaining", "percentRouteTraveled", "(JDDDD)V", "getCurrentLegTimeRemaining", "()D", "getDistanceRemaining", "getEstimatedTimeToArrival", "()J", "getPercentRouteTraveled", "getTotalTimeRemaining", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libnavui-tripprogress_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class RouteProgressCalculation extends TripProgressResult {
        private final double currentLegTimeRemaining;
        private final double distanceRemaining;
        private final long estimatedTimeToArrival;
        private final double percentRouteTraveled;
        private final double totalTimeRemaining;

        public RouteProgressCalculation(long j7, double d7, double d8, double d9, double d10) {
            super(null);
            this.estimatedTimeToArrival = j7;
            this.distanceRemaining = d7;
            this.currentLegTimeRemaining = d8;
            this.totalTimeRemaining = d9;
            this.percentRouteTraveled = d10;
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getEstimatedTimeToArrival() {
            return this.estimatedTimeToArrival;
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
        public final RouteProgressCalculation copy(long estimatedTimeToArrival, double distanceRemaining, double currentLegTimeRemaining, double totalTimeRemaining, double percentRouteTraveled) {
            return new RouteProgressCalculation(estimatedTimeToArrival, distanceRemaining, currentLegTimeRemaining, totalTimeRemaining, percentRouteTraveled);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RouteProgressCalculation)) {
                return false;
            }
            RouteProgressCalculation routeProgressCalculation = (RouteProgressCalculation) other;
            return this.estimatedTimeToArrival == routeProgressCalculation.estimatedTimeToArrival && Intrinsics.e(Double.valueOf(this.distanceRemaining), Double.valueOf(routeProgressCalculation.distanceRemaining)) && Intrinsics.e(Double.valueOf(this.currentLegTimeRemaining), Double.valueOf(routeProgressCalculation.currentLegTimeRemaining)) && Intrinsics.e(Double.valueOf(this.totalTimeRemaining), Double.valueOf(routeProgressCalculation.totalTimeRemaining)) && Intrinsics.e(Double.valueOf(this.percentRouteTraveled), Double.valueOf(routeProgressCalculation.percentRouteTraveled));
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

        public final double getPercentRouteTraveled() {
            return this.percentRouteTraveled;
        }

        public final double getTotalTimeRemaining() {
            return this.totalTimeRemaining;
        }

        public int hashCode() {
            return (((((((Long.hashCode(this.estimatedTimeToArrival) * 31) + Double.hashCode(this.distanceRemaining)) * 31) + Double.hashCode(this.currentLegTimeRemaining)) * 31) + Double.hashCode(this.totalTimeRemaining)) * 31) + Double.hashCode(this.percentRouteTraveled);
        }

        @NotNull
        public String toString() {
            return "RouteProgressCalculation(estimatedTimeToArrival=" + this.estimatedTimeToArrival + ", distanceRemaining=" + this.distanceRemaining + ", currentLegTimeRemaining=" + this.currentLegTimeRemaining + ", totalTimeRemaining=" + this.totalTimeRemaining + ", percentRouteTraveled=" + this.percentRouteTraveled + ')';
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/mapbox/navigation/ui/tripprogress/TripProgressResult$TripOverview;", "Lcom/mapbox/navigation/ui/tripprogress/TripProgressResult;", "()V", "Failure", "RouteLegTripOverview", "Success", "Lcom/mapbox/navigation/ui/tripprogress/TripProgressResult$TripOverview$Success;", "Lcom/mapbox/navigation/ui/tripprogress/TripProgressResult$TripOverview$Failure;", "libnavui-tripprogress_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static abstract class TripOverview extends TripProgressResult {

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/mapbox/navigation/ui/tripprogress/TripProgressResult$TripOverview$Failure;", "Lcom/mapbox/navigation/ui/tripprogress/TripProgressResult$TripOverview;", "errorMessage", "", "throwable", "", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "getErrorMessage", "()Ljava/lang/String;", "getThrowable", "()Ljava/lang/Throwable;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "libnavui-tripprogress_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final /* data */ class Failure extends TripOverview {

            @Nullable
            private final String errorMessage;

            @Nullable
            private final Throwable throwable;

            public Failure(@Nullable String str, @Nullable Throwable th) {
                super(null);
                this.errorMessage = str;
                this.throwable = th;
            }

            public static /* synthetic */ Failure copy$default(Failure failure, String str, Throwable th, int i7, Object obj) {
                if ((i7 & 1) != 0) {
                    str = failure.errorMessage;
                }
                if ((i7 & 2) != 0) {
                    th = failure.throwable;
                }
                return failure.copy(str, th);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getErrorMessage() {
                return this.errorMessage;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final Throwable getThrowable() {
                return this.throwable;
            }

            @NotNull
            public final Failure copy(@Nullable String errorMessage, @Nullable Throwable throwable) {
                return new Failure(errorMessage, throwable);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Failure)) {
                    return false;
                }
                Failure failure = (Failure) other;
                return Intrinsics.e(this.errorMessage, failure.errorMessage) && Intrinsics.e(this.throwable, failure.throwable);
            }

            @Nullable
            public final String getErrorMessage() {
                return this.errorMessage;
            }

            @Nullable
            public final Throwable getThrowable() {
                return this.throwable;
            }

            public int hashCode() {
                String str = this.errorMessage;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                Throwable th = this.throwable;
                return iHashCode + (th != null ? th.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "Failure(errorMessage=" + ((Object) this.errorMessage) + ", throwable=" + this.throwable + ')';
            }
        }

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/mapbox/navigation/ui/tripprogress/TripProgressResult$TripOverview$RouteLegTripOverview;", "", "legIndex", "", "legTime", "", "legDistance", "estimatedTimeToArrival", "", "(IDDJ)V", "getEstimatedTimeToArrival", "()J", "getLegDistance", "()D", "getLegIndex", "()I", "getLegTime", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "libnavui-tripprogress_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final /* data */ class RouteLegTripOverview {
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

            public static /* synthetic */ RouteLegTripOverview copy$default(RouteLegTripOverview routeLegTripOverview, int i7, double d7, double d8, long j7, int i8, Object obj) {
                if ((i8 & 1) != 0) {
                    i7 = routeLegTripOverview.legIndex;
                }
                if ((i8 & 2) != 0) {
                    d7 = routeLegTripOverview.legTime;
                }
                double d9 = d7;
                if ((i8 & 4) != 0) {
                    d8 = routeLegTripOverview.legDistance;
                }
                double d10 = d8;
                if ((i8 & 8) != 0) {
                    j7 = routeLegTripOverview.estimatedTimeToArrival;
                }
                return routeLegTripOverview.copy(i7, d9, d10, j7);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getLegIndex() {
                return this.legIndex;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final double getLegTime() {
                return this.legTime;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final double getLegDistance() {
                return this.legDistance;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final long getEstimatedTimeToArrival() {
                return this.estimatedTimeToArrival;
            }

            @NotNull
            public final RouteLegTripOverview copy(int legIndex, double legTime, double legDistance, long estimatedTimeToArrival) {
                return new RouteLegTripOverview(legIndex, legTime, legDistance, estimatedTimeToArrival);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof RouteLegTripOverview)) {
                    return false;
                }
                RouteLegTripOverview routeLegTripOverview = (RouteLegTripOverview) other;
                return this.legIndex == routeLegTripOverview.legIndex && Intrinsics.e(Double.valueOf(this.legTime), Double.valueOf(routeLegTripOverview.legTime)) && Intrinsics.e(Double.valueOf(this.legDistance), Double.valueOf(routeLegTripOverview.legDistance)) && this.estimatedTimeToArrival == routeLegTripOverview.estimatedTimeToArrival;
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

            public int hashCode() {
                return (((((Integer.hashCode(this.legIndex) * 31) + Double.hashCode(this.legTime)) * 31) + Double.hashCode(this.legDistance)) * 31) + Long.hashCode(this.estimatedTimeToArrival);
            }

            @NotNull
            public String toString() {
                return "RouteLegTripOverview(legIndex=" + this.legIndex + ", legTime=" + this.legTime + ", legDistance=" + this.legDistance + ", estimatedTimeToArrival=" + this.estimatedTimeToArrival + ')';
            }
        }

        @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\tHÆ\u0003J7\u0010\u0016\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001f"}, d2 = {"Lcom/mapbox/navigation/ui/tripprogress/TripProgressResult$TripOverview$Success;", "Lcom/mapbox/navigation/ui/tripprogress/TripProgressResult$TripOverview;", "routeLegTripDetail", "", "Lcom/mapbox/navigation/ui/tripprogress/TripProgressResult$TripOverview$RouteLegTripOverview;", "totalTime", "", "totalDistance", "totalEstimatedTimeToArrival", "", "(Ljava/util/List;DDJ)V", "getRouteLegTripDetail", "()Ljava/util/List;", "getTotalDistance", "()D", "getTotalEstimatedTimeToArrival", "()J", "getTotalTime", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libnavui-tripprogress_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final /* data */ class Success extends TripOverview {

            @NotNull
            private final List<RouteLegTripOverview> routeLegTripDetail;
            private final double totalDistance;
            private final long totalEstimatedTimeToArrival;
            private final double totalTime;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(@NotNull List<RouteLegTripOverview> routeLegTripDetail, double d7, double d8, long j7) {
                super(null);
                Intrinsics.j(routeLegTripDetail, "routeLegTripDetail");
                this.routeLegTripDetail = routeLegTripDetail;
                this.totalTime = d7;
                this.totalDistance = d8;
                this.totalEstimatedTimeToArrival = j7;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Success copy$default(Success success, List list, double d7, double d8, long j7, int i7, Object obj) {
                if ((i7 & 1) != 0) {
                    list = success.routeLegTripDetail;
                }
                if ((i7 & 2) != 0) {
                    d7 = success.totalTime;
                }
                double d9 = d7;
                if ((i7 & 4) != 0) {
                    d8 = success.totalDistance;
                }
                double d10 = d8;
                if ((i7 & 8) != 0) {
                    j7 = success.totalEstimatedTimeToArrival;
                }
                return success.copy(list, d9, d10, j7);
            }

            @NotNull
            public final List<RouteLegTripOverview> component1() {
                return this.routeLegTripDetail;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final double getTotalTime() {
                return this.totalTime;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final double getTotalDistance() {
                return this.totalDistance;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final long getTotalEstimatedTimeToArrival() {
                return this.totalEstimatedTimeToArrival;
            }

            @NotNull
            public final Success copy(@NotNull List<RouteLegTripOverview> routeLegTripDetail, double totalTime, double totalDistance, long totalEstimatedTimeToArrival) {
                Intrinsics.j(routeLegTripDetail, "routeLegTripDetail");
                return new Success(routeLegTripDetail, totalTime, totalDistance, totalEstimatedTimeToArrival);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Success)) {
                    return false;
                }
                Success success = (Success) other;
                return Intrinsics.e(this.routeLegTripDetail, success.routeLegTripDetail) && Intrinsics.e(Double.valueOf(this.totalTime), Double.valueOf(success.totalTime)) && Intrinsics.e(Double.valueOf(this.totalDistance), Double.valueOf(success.totalDistance)) && this.totalEstimatedTimeToArrival == success.totalEstimatedTimeToArrival;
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

            public int hashCode() {
                return (((((this.routeLegTripDetail.hashCode() * 31) + Double.hashCode(this.totalTime)) * 31) + Double.hashCode(this.totalDistance)) * 31) + Long.hashCode(this.totalEstimatedTimeToArrival);
            }

            @NotNull
            public String toString() {
                return "Success(routeLegTripDetail=" + this.routeLegTripDetail + ", totalTime=" + this.totalTime + ", totalDistance=" + this.totalDistance + ", totalEstimatedTimeToArrival=" + this.totalEstimatedTimeToArrival + ')';
            }
        }

        public /* synthetic */ TripOverview(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private TripOverview() {
            super(null);
        }
    }

    public /* synthetic */ TripProgressResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private TripProgressResult() {
    }
}
