package com.mapbox.navigation.core.sensor;

import android.os.SystemClock;
import com.mapbox.bindgen.Value;
import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.mapbox.navigator.SensorType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.annotation.AnnotationRetention;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001:\u0002\n\u000bB\u0007\b\u0000¢\u0006\u0002\u0010\u0002J\r\u0010\u0003\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\u0005J\f\u0010\u0006\u001a\u00020\u0007*\u00020\bH\u0002J\f\u0010\u0006\u001a\u00020\u0007*\u00020\tH\u0002¨\u0006\f"}, d2 = {"Lcom/mapbox/navigation/core/sensor/SensorData;", "", "()V", "toNativeSensorData", "Lcom/mapbox/navigator/SensorData;", "toNativeSensorData$libnavigation_core_release", "toValue", "Lcom/mapbox/bindgen/Value;", "Lcom/mapbox/navigation/core/sensor/SensorData$Lane;", "Lcom/mapbox/navigation/core/sensor/SensorData$Weather;", "Lane", "Weather", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@ExperimentalPreviewMapboxNavigationAPI
public abstract class SensorData {

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096\u0002J\b\u0010\r\u001a\u00020\u0003H\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/mapbox/navigation/core/sensor/SensorData$Lane;", "Lcom/mapbox/navigation/core/sensor/SensorData;", "currentLaneIndex", "", "laneCount", "(II)V", "getCurrentLaneIndex", "()I", "getLaneCount", "equals", "", "other", "", "hashCode", "toString", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Lane extends SensorData {
        private final int currentLaneIndex;
        private final int laneCount;

        public Lane(int i7, int i8) {
            this.currentLaneIndex = i7;
            this.laneCount = i8;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.e(Lane.class, other == null ? null : other.getClass())) {
                return false;
            }
            if (other == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.core.sensor.SensorData.Lane");
            }
            Lane lane = (Lane) other;
            return this.currentLaneIndex == lane.currentLaneIndex && this.laneCount == lane.laneCount;
        }

        public final int getCurrentLaneIndex() {
            return this.currentLaneIndex;
        }

        public final int getLaneCount() {
            return this.laneCount;
        }

        public int hashCode() {
            return (this.currentLaneIndex * 31) + this.laneCount;
        }

        @NotNull
        public String toString() {
            return "Lane(currentLaneIndex=" + this.currentLaneIndex + ", laneCount=" + this.laneCount + ')';
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u000eB\u000f\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0096\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0016J\b\u0010\f\u001a\u00020\rH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/mapbox/navigation/core/sensor/SensorData$Weather;", "Lcom/mapbox/navigation/core/sensor/SensorData;", "conditionType", "", "(I)V", "getConditionType", "()I", "equals", "", "other", "", "hashCode", "toString", "", "ConditionType", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Weather extends SensorData {

        /* JADX INFO: renamed from: conditionType, reason: from kotlin metadata and from toString */
        private final int condition;

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\fB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nH\u0001¢\u0006\u0002\b\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/mapbox/navigation/core/sensor/SensorData$Weather$ConditionType;", "", "()V", "FOG", "", "RAIN", "SNOW", "WET_ROAD", "createConditionType", "nativeObject", "Lcom/mapbox/navigator/Weather;", "createConditionType$libnavigation_core_release", "Type", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class ConditionType {
            public static final int FOG = 2;

            @NotNull
            public static final ConditionType INSTANCE = new ConditionType();
            public static final int RAIN = 0;
            public static final int SNOW = 1;
            public static final int WET_ROAD = 3;

            @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/mapbox/navigation/core/sensor/SensorData$Weather$ConditionType$Type;", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
            @Retention(RetentionPolicy.CLASS)
            @kotlin.annotation.Retention(AnnotationRetention.BINARY)
            public @interface Type {
            }

            @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[com.mapbox.navigator.Weather.values().length];
                    iArr[com.mapbox.navigator.Weather.FOG.ordinal()] = 1;
                    iArr[com.mapbox.navigator.Weather.RAIN.ordinal()] = 2;
                    iArr[com.mapbox.navigator.Weather.SNOW.ordinal()] = 3;
                    iArr[com.mapbox.navigator.Weather.WET_ROAD.ordinal()] = 4;
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            private ConditionType() {
            }

            @Type
            public final /* synthetic */ int createConditionType$libnavigation_core_release(com.mapbox.navigator.Weather nativeObject) {
                Intrinsics.j(nativeObject, "nativeObject");
                int i7 = WhenMappings.$EnumSwitchMapping$0[nativeObject.ordinal()];
                if (i7 == 1) {
                    return 2;
                }
                if (i7 == 2) {
                    return 0;
                }
                if (i7 == 3) {
                    return 1;
                }
                if (i7 == 4) {
                    return 3;
                }
                throw new NoWhenBranchMatchedException();
            }
        }

        public Weather(@ConditionType.Type int i7) {
            this.condition = i7;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.e(Weather.class, other == null ? null : other.getClass())) {
                return false;
            }
            if (other != null) {
                return this.condition == ((Weather) other).condition;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.core.sensor.SensorData.Weather");
        }

        /* JADX INFO: renamed from: getConditionType, reason: from getter */
        public final int getCondition() {
            return this.condition;
        }

        public int hashCode() {
            return Integer.hashCode(this.condition);
        }

        @NotNull
        public String toString() {
            return "Weather(condition=" + this.condition + ')';
        }
    }

    private final Value toValue(Weather weather) {
        long j7;
        int condition = weather.getCondition();
        if (condition == 0) {
            j7 = 0;
        } else if (condition == 1) {
            j7 = 1;
        } else if (condition == 2) {
            j7 = 2;
        } else {
            if (condition != 3) {
                throw new IllegalStateException(Intrinsics.s("Unsupported weather condition type: ", Integer.valueOf(weather.getCondition())).toString());
            }
            j7 = 3;
        }
        Value valueValueOf = Value.valueOf(j7);
        Intrinsics.i(valueValueOf, "valueOf(order)");
        return valueValueOf;
    }

    public final /* synthetic */ com.mapbox.navigator.SensorData toNativeSensorData$libnavigation_core_release() {
        Pair pairA;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        if (this instanceof Weather) {
            pairA = TuplesKt.a(SensorType.WEATHER, toValue((Weather) this));
        } else {
            if (!(this instanceof Lane)) {
                throw new IllegalStateException(Intrinsics.s("Unsupported type: ", getClass()).toString());
            }
            pairA = TuplesKt.a(SensorType.LANE, toValue((Lane) this));
        }
        return new com.mapbox.navigator.SensorData((SensorType) pairA.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String(), jElapsedRealtimeNanos, (Value) pairA.getSecond());
    }

    private final Value toValue(Lane lane) {
        Value valueValueOf = Value.valueOf("{\"currentLaneIndex\": " + lane.getCurrentLaneIndex() + ", \"laneCount\": " + lane.getLaneCount() + '}');
        Intrinsics.i(valueValueOf, "valueOf(str)");
        return valueValueOf;
    }
}
