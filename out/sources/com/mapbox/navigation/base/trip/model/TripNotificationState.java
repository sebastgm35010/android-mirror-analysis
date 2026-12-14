package com.mapbox.navigation.base.trip.model;

import com.mapbox.api.directions.v5.models.BannerInstructions;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/base/trip/model/TripNotificationState;", "", "()V", "TripNotificationData", "TripNotificationFreeState", "Lcom/mapbox/navigation/base/trip/model/TripNotificationState$TripNotificationData;", "Lcom/mapbox/navigation/base/trip/model/TripNotificationState$TripNotificationFreeState;", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class TripNotificationState {

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J>\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\bHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0011\u0010\r¨\u0006\u001f"}, d2 = {"Lcom/mapbox/navigation/base/trip/model/TripNotificationState$TripNotificationData;", "Lcom/mapbox/navigation/base/trip/model/TripNotificationState;", "bannerInstructions", "Lcom/mapbox/api/directions/v5/models/BannerInstructions;", "distanceRemaining", "", "durationRemaining", "drivingSide", "", "(Lcom/mapbox/api/directions/v5/models/BannerInstructions;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;)V", "getBannerInstructions", "()Lcom/mapbox/api/directions/v5/models/BannerInstructions;", "getDistanceRemaining", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getDrivingSide", "()Ljava/lang/String;", "getDurationRemaining", "component1", "component2", "component3", "component4", "copy", "(Lcom/mapbox/api/directions/v5/models/BannerInstructions;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;)Lcom/mapbox/navigation/base/trip/model/TripNotificationState$TripNotificationData;", "equals", "", "other", "", "hashCode", "", "toString", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class TripNotificationData extends TripNotificationState {

        @Nullable
        private final BannerInstructions bannerInstructions;

        @Nullable
        private final Double distanceRemaining;

        @Nullable
        private final String drivingSide;

        @Nullable
        private final Double durationRemaining;

        public TripNotificationData(@Nullable BannerInstructions bannerInstructions, @Nullable Double d7, @Nullable Double d8, @Nullable String str) {
            super(null);
            this.bannerInstructions = bannerInstructions;
            this.distanceRemaining = d7;
            this.durationRemaining = d8;
            this.drivingSide = str;
        }

        public static /* synthetic */ TripNotificationData copy$default(TripNotificationData tripNotificationData, BannerInstructions bannerInstructions, Double d7, Double d8, String str, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                bannerInstructions = tripNotificationData.bannerInstructions;
            }
            if ((i7 & 2) != 0) {
                d7 = tripNotificationData.distanceRemaining;
            }
            if ((i7 & 4) != 0) {
                d8 = tripNotificationData.durationRemaining;
            }
            if ((i7 & 8) != 0) {
                str = tripNotificationData.drivingSide;
            }
            return tripNotificationData.copy(bannerInstructions, d7, d8, str);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final BannerInstructions getBannerInstructions() {
            return this.bannerInstructions;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Double getDistanceRemaining() {
            return this.distanceRemaining;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Double getDurationRemaining() {
            return this.durationRemaining;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getDrivingSide() {
            return this.drivingSide;
        }

        @NotNull
        public final TripNotificationData copy(@Nullable BannerInstructions bannerInstructions, @Nullable Double distanceRemaining, @Nullable Double durationRemaining, @Nullable String drivingSide) {
            return new TripNotificationData(bannerInstructions, distanceRemaining, durationRemaining, drivingSide);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TripNotificationData)) {
                return false;
            }
            TripNotificationData tripNotificationData = (TripNotificationData) other;
            return Intrinsics.e(this.bannerInstructions, tripNotificationData.bannerInstructions) && Intrinsics.e(this.distanceRemaining, tripNotificationData.distanceRemaining) && Intrinsics.e(this.durationRemaining, tripNotificationData.durationRemaining) && Intrinsics.e(this.drivingSide, tripNotificationData.drivingSide);
        }

        @Nullable
        public final BannerInstructions getBannerInstructions() {
            return this.bannerInstructions;
        }

        @Nullable
        public final Double getDistanceRemaining() {
            return this.distanceRemaining;
        }

        @Nullable
        public final String getDrivingSide() {
            return this.drivingSide;
        }

        @Nullable
        public final Double getDurationRemaining() {
            return this.durationRemaining;
        }

        public int hashCode() {
            BannerInstructions bannerInstructions = this.bannerInstructions;
            int iHashCode = (bannerInstructions == null ? 0 : bannerInstructions.hashCode()) * 31;
            Double d7 = this.distanceRemaining;
            int iHashCode2 = (iHashCode + (d7 == null ? 0 : d7.hashCode())) * 31;
            Double d8 = this.durationRemaining;
            int iHashCode3 = (iHashCode2 + (d8 == null ? 0 : d8.hashCode())) * 31;
            String str = this.drivingSide;
            return iHashCode3 + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TripNotificationData(bannerInstructions=" + this.bannerInstructions + ", distanceRemaining=" + this.distanceRemaining + ", durationRemaining=" + this.durationRemaining + ", drivingSide=" + ((Object) this.drivingSide) + ')';
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0007\b\u0000¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0096\u0002J\b\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"Lcom/mapbox/navigation/base/trip/model/TripNotificationState$TripNotificationFreeState;", "Lcom/mapbox/navigation/base/trip/model/TripNotificationState;", "()V", "equals", "", "other", "", "hashCode", "", "libnavigation-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class TripNotificationFreeState extends TripNotificationState {
        public TripNotificationFreeState() {
            super(null);
        }

        public boolean equals(@Nullable Object other) {
            return this == other;
        }

        public int hashCode() {
            return System.identityHashCode(this);
        }
    }

    public /* synthetic */ TripNotificationState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private TripNotificationState() {
    }
}
