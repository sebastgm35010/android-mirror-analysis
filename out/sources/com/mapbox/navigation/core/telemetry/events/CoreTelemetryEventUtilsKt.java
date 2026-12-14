package com.mapbox.navigation.core.telemetry.events;

import androidx.exifinterface.media.ExifInterface;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.mapbox.bindgen.Value;
import com.umeng.analytics.pro.f;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\u0006\n\u0002\u0010\u0007\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0003H\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0004H\u0000\u001a6\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0005*\b\u0012\u0004\u0012\u0002H\u00050\u00062\u0017\u0010\u0000\u001a\u0013\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\bH\u0000¢\u0006\u0002\u0010\t\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\nH\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u000bH\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\fH\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\rH\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u000eH\u0000¨\u0006\u000f"}, d2 = {"toValue", "Lcom/mapbox/bindgen/Value;", "Lcom/mapbox/navigation/core/telemetry/events/AppMetadata;", "Lcom/mapbox/navigation/core/telemetry/events/NavigationStepData;", "Lcom/mapbox/navigation/core/telemetry/events/TelemetryLocation;", ExifInterface.GPS_DIRECTION_TRUE, "", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Lcom/mapbox/bindgen/Value;", "", "", "", "", "", "libnavigation-core_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class CoreTelemetryEventUtilsKt {
    @NotNull
    public static final Value toValue(@NotNull String str) {
        Intrinsics.j(str, "<this>");
        Value valueValueOf = Value.valueOf(str);
        Intrinsics.i(valueValueOf, "valueOf(this)");
        return valueValueOf;
    }

    @NotNull
    public static final Value toValue(boolean z6) {
        Value valueValueOf = Value.valueOf(z6);
        Intrinsics.i(valueValueOf, "valueOf(this)");
        return valueValueOf;
    }

    @NotNull
    public static final Value toValue(int i7) {
        Value valueValueOf = Value.valueOf(i7);
        Intrinsics.i(valueValueOf, "valueOf(this.toLong())");
        return valueValueOf;
    }

    @NotNull
    public static final Value toValue(double d7) {
        Value valueValueOf = Value.valueOf(d7);
        Intrinsics.i(valueValueOf, "valueOf(this)");
        return valueValueOf;
    }

    @NotNull
    public static final Value toValue(float f7) {
        Value valueValueOf = Value.valueOf(f7);
        Intrinsics.i(valueValueOf, "valueOf(this.toDouble())");
        return valueValueOf;
    }

    @NotNull
    public static final Value toValue(@NotNull TelemetryLocation telemetryLocation) {
        Intrinsics.j(telemetryLocation, "<this>");
        HashMap map = new HashMap();
        map.put(f.C, toValue(telemetryLocation.getLatitude()));
        map.put(f.D, toValue(telemetryLocation.getLongitude()));
        map.put(DirectionsCriteria.ANNOTATION_SPEED, toValue(telemetryLocation.getSpeed()));
        map.put("course", toValue(telemetryLocation.getBearing()));
        map.put("altitude", toValue(telemetryLocation.getAltitude()));
        map.put("timestamp", toValue(telemetryLocation.getTimestamp()));
        map.put("horizontalAccuracy", toValue(telemetryLocation.getHorizontalAccuracy()));
        map.put("verticalAccuracy", toValue(telemetryLocation.getVerticalAccuracy()));
        Value valueValueOf = Value.valueOf((HashMap<String, Value>) map);
        Intrinsics.i(valueValueOf, "valueOf(fields)");
        return valueValueOf;
    }

    @NotNull
    public static final Value toValue(@NotNull AppMetadata appMetadata) {
        Intrinsics.j(appMetadata, "<this>");
        HashMap map = new HashMap();
        map.put("name", toValue(appMetadata.getName()));
        map.put(WiseOpenHianalyticsData.UNION_VERSION, toValue(appMetadata.getVersion()));
        String userId = appMetadata.getUserId();
        if (userId != null) {
            map.put("userId", toValue(userId));
        }
        String sessionId = appMetadata.getSessionId();
        if (sessionId != null) {
            map.put("sessionId", toValue(sessionId));
        }
        Value valueValueOf = Value.valueOf((HashMap<String, Value>) map);
        Intrinsics.i(valueValueOf, "valueOf(fields)");
        return valueValueOf;
    }

    @NotNull
    public static final Value toValue(@NotNull NavigationStepData navigationStepData) {
        Intrinsics.j(navigationStepData, "<this>");
        HashMap map = new HashMap();
        String upcomingInstruction = navigationStepData.getUpcomingInstruction();
        if (upcomingInstruction != null) {
            map.put("upcomingInstruction", toValue(upcomingInstruction));
        }
        String upcomingModifier = navigationStepData.getUpcomingModifier();
        if (upcomingModifier != null) {
            map.put("upcomingModifier", toValue(upcomingModifier));
        }
        String upcomingName = navigationStepData.getUpcomingName();
        if (upcomingName != null) {
            map.put("upcomingName", toValue(upcomingName));
        }
        String upcomingType = navigationStepData.getUpcomingType();
        if (upcomingType != null) {
            map.put("upcomingType", toValue(upcomingType));
        }
        String previousInstruction = navigationStepData.getPreviousInstruction();
        if (previousInstruction != null) {
            map.put("previousInstruction", toValue(previousInstruction));
        }
        String previousModifier = navigationStepData.getPreviousModifier();
        if (previousModifier != null) {
            map.put("previousModifier", toValue(previousModifier));
        }
        map.put("previousName", toValue(navigationStepData.getPreviousName()));
        String previousType = navigationStepData.getPreviousType();
        if (previousType != null) {
            map.put("previousType", toValue(previousType));
        }
        map.put("distance", toValue(navigationStepData.getDistance()));
        map.put("duration", toValue(navigationStepData.getDuration()));
        map.put("distanceRemaining", toValue(navigationStepData.getDistanceRemaining()));
        map.put("durationRemaining", toValue(navigationStepData.getDurationRemaining()));
        Value valueValueOf = Value.valueOf((HashMap<String, Value>) map);
        Intrinsics.i(valueValueOf, "valueOf(fields)");
        return valueValueOf;
    }

    @NotNull
    public static final <T> Value toValue(@NotNull T[] tArr, @NotNull Function1<? super T, ? extends Value> toValue) {
        Intrinsics.j(tArr, "<this>");
        Intrinsics.j(toValue, "toValue");
        ArrayList arrayList = new ArrayList();
        int length = tArr.length;
        int i7 = 0;
        while (i7 < length) {
            T t6 = tArr[i7];
            i7++;
            arrayList.add(toValue.invoke(t6));
        }
        Value valueValueOf = Value.valueOf(arrayList);
        Intrinsics.i(valueValueOf, "valueOf(values)");
        return valueValueOf;
    }
}
