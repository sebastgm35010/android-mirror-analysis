package com.mapbox.navigation.core.adas;

import com.mapbox.navigation.base.ExperimentalPreviewMapboxNavigationAPI;
import com.mapbox.navigation.core.sensor.SensorData;
import com.mapbox.navigator.Weather;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.annotation.AnnotationRetention;
import kotlin.collections.g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.mapbox.navigation.core.adas.AdasSpeedLimitRestriction, reason: from toString */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0002\u0016\u0017B9\b\u0002\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0003¢\u0006\u0002\u0010\nJ\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0014\u001a\u00020\u0004H\u0016J\b\u0010\u0015\u001a\u00020\u0006H\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/mapbox/navigation/core/adas/AdasSpeedLimitRestriction;", "", "weatherConditionTypes", "", "", "dateTimeCondition", "", "vehicleTypes", "lanes", "", "(Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getDateTimeCondition", "()Ljava/lang/String;", "getLanes", "()Ljava/util/List;", "getVehicleTypes", "getWeatherConditionTypes", "equals", "", "other", "hashCode", "toString", "Companion", "VehicleType", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@ExperimentalPreviewMapboxNavigationAPI
public final class SpeedLimitRestriction {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String dateTimeCondition;

    @NotNull
    private final List<Byte> lanes;

    @NotNull
    private final List<Integer> vehicleTypes;

    @NotNull
    private final List<Integer> weatherConditionTypes;

    /* JADX INFO: renamed from: com.mapbox.navigation.core.adas.AdasSpeedLimitRestriction$Companion, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/mapbox/navigation/core/adas/AdasSpeedLimitRestriction$Companion;", "", "()V", "createFromNativeObject", "Lcom/mapbox/navigation/core/adas/AdasSpeedLimitRestriction;", "nativeObj", "Lcom/mapbox/navigator/SpeedLimitRestriction;", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final /* synthetic */ SpeedLimitRestriction createFromNativeObject(com.mapbox.navigator.SpeedLimitRestriction nativeObj) {
            Intrinsics.j(nativeObj, "nativeObj");
            List<Weather> weather = nativeObj.getWeather();
            Intrinsics.i(weather, "nativeObj.weather");
            List<Weather> list = weather;
            ArrayList arrayList = new ArrayList(g.v(list, 10));
            for (Weather it : list) {
                SensorData.Weather.ConditionType conditionType = SensorData.Weather.ConditionType.INSTANCE;
                Intrinsics.i(it, "it");
                arrayList.add(Integer.valueOf(conditionType.createConditionType$libnavigation_core_release(it)));
            }
            String dateTimeCondition = nativeObj.getDateTimeCondition();
            Intrinsics.i(dateTimeCondition, "nativeObj.dateTimeCondition");
            List<com.mapbox.navigator.VehicleType> vehicleTypes = nativeObj.getVehicleTypes();
            Intrinsics.i(vehicleTypes, "nativeObj.vehicleTypes");
            List<com.mapbox.navigator.VehicleType> list2 = vehicleTypes;
            ArrayList arrayList2 = new ArrayList(g.v(list2, 10));
            for (com.mapbox.navigator.VehicleType it2 : list2) {
                VehicleType vehicleType = VehicleType.INSTANCE;
                Intrinsics.i(it2, "it");
                arrayList2.add(Integer.valueOf(vehicleType.createVehicleType$libnavigation_core_release(it2)));
            }
            List<Byte> lanes = nativeObj.getLanes();
            Intrinsics.i(lanes, "nativeObj.lanes");
            return new SpeedLimitRestriction(arrayList, dateTimeCondition, arrayList2, lanes, null);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.mapbox.navigation.core.adas.AdasSpeedLimitRestriction$VehicleType */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\rB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000bH\u0001¢\u0006\u0002\b\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/mapbox/navigation/core/adas/AdasSpeedLimitRestriction$VehicleType;", "", "()V", "BUS", "", "CAR", "MOTORCYCLE", "TRAILER", "TRUCK", "createVehicleType", "nativeObj", "Lcom/mapbox/navigator/VehicleType;", "createVehicleType$libnavigation_core_release", "Type", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class VehicleType {
        public static final int BUS = 2;
        public static final int CAR = 0;

        @NotNull
        public static final VehicleType INSTANCE = new VehicleType();
        public static final int MOTORCYCLE = 4;
        public static final int TRAILER = 3;
        public static final int TRUCK = 1;

        /* JADX INFO: renamed from: com.mapbox.navigation.core.adas.AdasSpeedLimitRestriction$VehicleType$Type */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/mapbox/navigation/core/adas/AdasSpeedLimitRestriction$VehicleType$Type;", "", "libnavigation-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        @Retention(RetentionPolicy.CLASS)
        @kotlin.annotation.Retention(AnnotationRetention.BINARY)
        public @interface Type {
        }

        /* JADX INFO: renamed from: com.mapbox.navigation.core.adas.AdasSpeedLimitRestriction$VehicleType$WhenMappings */
        @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[com.mapbox.navigator.VehicleType.values().length];
                iArr[com.mapbox.navigator.VehicleType.CAR.ordinal()] = 1;
                iArr[com.mapbox.navigator.VehicleType.TRUCK.ordinal()] = 2;
                iArr[com.mapbox.navigator.VehicleType.BUS.ordinal()] = 3;
                iArr[com.mapbox.navigator.VehicleType.TRAILER.ordinal()] = 4;
                iArr[com.mapbox.navigator.VehicleType.MOTORCYCLE.ordinal()] = 5;
                $EnumSwitchMapping$0 = iArr;
            }
        }

        private VehicleType() {
        }

        @Type
        public final /* synthetic */ int createVehicleType$libnavigation_core_release(com.mapbox.navigator.VehicleType nativeObj) {
            Intrinsics.j(nativeObj, "nativeObj");
            int i7 = WhenMappings.$EnumSwitchMapping$0[nativeObj.ordinal()];
            if (i7 == 1) {
                return 0;
            }
            int i8 = 2;
            if (i7 == 2) {
                return 1;
            }
            if (i7 != 3) {
                i8 = 4;
                if (i7 == 4) {
                    return 3;
                }
                if (i7 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            return i8;
        }
    }

    public /* synthetic */ SpeedLimitRestriction(List list, String str, List list2, List list3, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, str, list2, list3);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(SpeedLimitRestriction.class, other == null ? null : other.getClass())) {
            return false;
        }
        if (other == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.mapbox.navigation.core.adas.AdasSpeedLimitRestriction");
        }
        SpeedLimitRestriction speedLimitRestriction = (SpeedLimitRestriction) other;
        if (Intrinsics.e(this.weatherConditionTypes, speedLimitRestriction.weatherConditionTypes) && Intrinsics.e(this.dateTimeCondition, speedLimitRestriction.dateTimeCondition) && Intrinsics.e(this.vehicleTypes, speedLimitRestriction.vehicleTypes)) {
            return Intrinsics.e(this.lanes, speedLimitRestriction.lanes);
        }
        return false;
    }

    @NotNull
    public final String getDateTimeCondition() {
        return this.dateTimeCondition;
    }

    @NotNull
    public final List<Byte> getLanes() {
        return this.lanes;
    }

    @NotNull
    public final List<Integer> getVehicleTypes() {
        return this.vehicleTypes;
    }

    @NotNull
    public final List<Integer> getWeatherConditionTypes() {
        return this.weatherConditionTypes;
    }

    public int hashCode() {
        return (((((this.weatherConditionTypes.hashCode() * 31) + this.dateTimeCondition.hashCode()) * 31) + this.vehicleTypes.hashCode()) * 31) + this.lanes.hashCode();
    }

    @NotNull
    public String toString() {
        return "SpeedLimitRestriction(weatherConditionTypes=" + this.weatherConditionTypes + ", dateTimeCondition='" + this.dateTimeCondition + "', vehicleTypes=" + this.vehicleTypes + ", lanes=" + this.lanes + ')';
    }

    private SpeedLimitRestriction(List<Integer> list, String str, List<Integer> list2, List<Byte> list3) {
        this.weatherConditionTypes = list;
        this.dateTimeCondition = str;
        this.vehicleTypes = list2;
        this.lanes = list3;
    }
}
