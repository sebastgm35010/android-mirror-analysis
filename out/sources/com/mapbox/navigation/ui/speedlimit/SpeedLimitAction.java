package com.mapbox.navigation.ui.speedlimit;

import com.mapbox.navigation.base.formatter.DistanceFormatterOptions;
import com.mapbox.navigation.base.speed.model.SpeedLimit;
import com.mapbox.navigation.core.trip.session.LocationMatcherResult;
import com.mapbox.navigation.ui.base.formatter.ValueFormatter;
import com.mapbox.navigation.ui.speedlimit.model.SpeedData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/ui/speedlimit/SpeedLimitAction;", "", "()V", "CalculateSpeedLimitUpdate", "FindPostedAndCurrentSpeed", "Lcom/mapbox/navigation/ui/speedlimit/SpeedLimitAction$CalculateSpeedLimitUpdate;", "Lcom/mapbox/navigation/ui/speedlimit/SpeedLimitAction$FindPostedAndCurrentSpeed;", "libnavui-speedlimit_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class SpeedLimitAction {

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/mapbox/navigation/ui/speedlimit/SpeedLimitAction$CalculateSpeedLimitUpdate;", "Lcom/mapbox/navigation/ui/speedlimit/SpeedLimitAction;", "speedLimit", "Lcom/mapbox/navigation/base/speed/model/SpeedLimit;", "(Lcom/mapbox/navigation/base/speed/model/SpeedLimit;)V", "getSpeedLimit", "()Lcom/mapbox/navigation/base/speed/model/SpeedLimit;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libnavui-speedlimit_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class CalculateSpeedLimitUpdate extends SpeedLimitAction {

        @NotNull
        private final SpeedLimit speedLimit;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CalculateSpeedLimitUpdate(@NotNull SpeedLimit speedLimit) {
            super(null);
            Intrinsics.j(speedLimit, "speedLimit");
            this.speedLimit = speedLimit;
        }

        public static /* synthetic */ CalculateSpeedLimitUpdate copy$default(CalculateSpeedLimitUpdate calculateSpeedLimitUpdate, SpeedLimit speedLimit, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                speedLimit = calculateSpeedLimitUpdate.speedLimit;
            }
            return calculateSpeedLimitUpdate.copy(speedLimit);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final SpeedLimit getSpeedLimit() {
            return this.speedLimit;
        }

        @NotNull
        public final CalculateSpeedLimitUpdate copy(@NotNull SpeedLimit speedLimit) {
            Intrinsics.j(speedLimit, "speedLimit");
            return new CalculateSpeedLimitUpdate(speedLimit);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CalculateSpeedLimitUpdate) && Intrinsics.e(this.speedLimit, ((CalculateSpeedLimitUpdate) other).speedLimit);
        }

        @NotNull
        public final SpeedLimit getSpeedLimit() {
            return this.speedLimit;
        }

        public int hashCode() {
            return this.speedLimit.hashCode();
        }

        @NotNull
        public String toString() {
            return "CalculateSpeedLimitUpdate(speedLimit=" + this.speedLimit + ')';
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0015\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0013\u001a\u00020\tHÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/mapbox/navigation/ui/speedlimit/SpeedLimitAction$FindPostedAndCurrentSpeed;", "Lcom/mapbox/navigation/ui/speedlimit/SpeedLimitAction;", "formatter", "Lcom/mapbox/navigation/ui/base/formatter/ValueFormatter;", "Lcom/mapbox/navigation/ui/speedlimit/model/SpeedData;", "", "locationMatcherResult", "Lcom/mapbox/navigation/core/trip/session/LocationMatcherResult;", "distanceFormatterOptions", "Lcom/mapbox/navigation/base/formatter/DistanceFormatterOptions;", "(Lcom/mapbox/navigation/ui/base/formatter/ValueFormatter;Lcom/mapbox/navigation/core/trip/session/LocationMatcherResult;Lcom/mapbox/navigation/base/formatter/DistanceFormatterOptions;)V", "getDistanceFormatterOptions", "()Lcom/mapbox/navigation/base/formatter/DistanceFormatterOptions;", "getFormatter", "()Lcom/mapbox/navigation/ui/base/formatter/ValueFormatter;", "getLocationMatcherResult", "()Lcom/mapbox/navigation/core/trip/session/LocationMatcherResult;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "", "libnavui-speedlimit_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final /* data */ class FindPostedAndCurrentSpeed extends SpeedLimitAction {

        @NotNull
        private final DistanceFormatterOptions distanceFormatterOptions;

        @NotNull
        private final ValueFormatter<SpeedData, Integer> formatter;

        @NotNull
        private final LocationMatcherResult locationMatcherResult;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public FindPostedAndCurrentSpeed(@NotNull ValueFormatter<? super SpeedData, Integer> formatter, @NotNull LocationMatcherResult locationMatcherResult, @NotNull DistanceFormatterOptions distanceFormatterOptions) {
            super(null);
            Intrinsics.j(formatter, "formatter");
            Intrinsics.j(locationMatcherResult, "locationMatcherResult");
            Intrinsics.j(distanceFormatterOptions, "distanceFormatterOptions");
            this.formatter = formatter;
            this.locationMatcherResult = locationMatcherResult;
            this.distanceFormatterOptions = distanceFormatterOptions;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FindPostedAndCurrentSpeed copy$default(FindPostedAndCurrentSpeed findPostedAndCurrentSpeed, ValueFormatter valueFormatter, LocationMatcherResult locationMatcherResult, DistanceFormatterOptions distanceFormatterOptions, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                valueFormatter = findPostedAndCurrentSpeed.formatter;
            }
            if ((i7 & 2) != 0) {
                locationMatcherResult = findPostedAndCurrentSpeed.locationMatcherResult;
            }
            if ((i7 & 4) != 0) {
                distanceFormatterOptions = findPostedAndCurrentSpeed.distanceFormatterOptions;
            }
            return findPostedAndCurrentSpeed.copy(valueFormatter, locationMatcherResult, distanceFormatterOptions);
        }

        @NotNull
        public final ValueFormatter<SpeedData, Integer> component1() {
            return this.formatter;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LocationMatcherResult getLocationMatcherResult() {
            return this.locationMatcherResult;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final DistanceFormatterOptions getDistanceFormatterOptions() {
            return this.distanceFormatterOptions;
        }

        @NotNull
        public final FindPostedAndCurrentSpeed copy(@NotNull ValueFormatter<? super SpeedData, Integer> formatter, @NotNull LocationMatcherResult locationMatcherResult, @NotNull DistanceFormatterOptions distanceFormatterOptions) {
            Intrinsics.j(formatter, "formatter");
            Intrinsics.j(locationMatcherResult, "locationMatcherResult");
            Intrinsics.j(distanceFormatterOptions, "distanceFormatterOptions");
            return new FindPostedAndCurrentSpeed(formatter, locationMatcherResult, distanceFormatterOptions);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FindPostedAndCurrentSpeed)) {
                return false;
            }
            FindPostedAndCurrentSpeed findPostedAndCurrentSpeed = (FindPostedAndCurrentSpeed) other;
            return Intrinsics.e(this.formatter, findPostedAndCurrentSpeed.formatter) && Intrinsics.e(this.locationMatcherResult, findPostedAndCurrentSpeed.locationMatcherResult) && Intrinsics.e(this.distanceFormatterOptions, findPostedAndCurrentSpeed.distanceFormatterOptions);
        }

        @NotNull
        public final DistanceFormatterOptions getDistanceFormatterOptions() {
            return this.distanceFormatterOptions;
        }

        @NotNull
        public final ValueFormatter<SpeedData, Integer> getFormatter() {
            return this.formatter;
        }

        @NotNull
        public final LocationMatcherResult getLocationMatcherResult() {
            return this.locationMatcherResult;
        }

        public int hashCode() {
            return (((this.formatter.hashCode() * 31) + this.locationMatcherResult.hashCode()) * 31) + this.distanceFormatterOptions.hashCode();
        }

        @NotNull
        public String toString() {
            return "FindPostedAndCurrentSpeed(formatter=" + this.formatter + ", locationMatcherResult=" + this.locationMatcherResult + ", distanceFormatterOptions=" + this.distanceFormatterOptions + ')';
        }
    }

    public /* synthetic */ SpeedLimitAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private SpeedLimitAction() {
    }
}
