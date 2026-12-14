package com.mapbox.common.location.compat;

import android.location.Criteria;
import com.google.android.gms.location.LocationRequest;
import com.mapbox.bindgen.Value;
import com.mapbox.common.ValueUtilsKt;
import com.mapbox.common.location.LiveTrackingClientAccuracyCategory;
import com.mapbox.common.location.LiveTrackingClientSettings;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0007\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u000e\u0010\u0003\u001a\u0004\u0018\u00010\u0004*\u00020\u0002H\u0002\u001a\f\u0010\u0005\u001a\u00020\u0006*\u00020\u0002H\u0000\u001a \u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\b*\u00020\u0002H\u0000¨\u0006\u000b"}, d2 = {"toCommonSettings", "Lcom/mapbox/bindgen/Value;", "Lcom/mapbox/common/location/compat/LocationEngineRequest;", "toCriteria", "Landroid/location/Criteria;", "toGoogleLocationRequest", "Lcom/google/android/gms/location/LocationRequest;", "toLocationManagerRequest", "Lkotlin/Triple;", "", "", "common_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class LocationEngineRequestKt {
    @NotNull
    public static final Value toCommonSettings(@NotNull LocationEngineRequest locationEngineRequest) {
        String str;
        Intrinsics.j(locationEngineRequest, "<this>");
        HashMap map = new HashMap();
        int priority = locationEngineRequest.getPriority();
        if (priority == 0) {
            str = LiveTrackingClientAccuracyCategory.HIGH;
        } else if (priority != 1) {
            str = priority != 2 ? LiveTrackingClientAccuracyCategory.PASSIVE : "low";
        } else {
            str = LiveTrackingClientAccuracyCategory.MEDIUM;
        }
        map.put(LiveTrackingClientSettings.ACCURACY_CATEGORY, ValueUtilsKt.toValue(str));
        map.put("interval", ValueUtilsKt.toValue(Long.valueOf(locationEngineRequest.getInterval())));
        map.put(LiveTrackingClientSettings.MINIMUM_INTERVAL, ValueUtilsKt.toValue(Long.valueOf(locationEngineRequest.getFastestInterval())));
        map.put(LiveTrackingClientSettings.MAXIMUM_INTERVAL, ValueUtilsKt.toValue(Long.valueOf(locationEngineRequest.getMaxWaitTime())));
        map.put(LiveTrackingClientSettings.MINIMUM_DISPLACEMENT, ValueUtilsKt.toValue(Float.valueOf(locationEngineRequest.getDisplacement()), false));
        return new Value((HashMap<String, Value>) map);
    }

    private static final Criteria toCriteria(LocationEngineRequest locationEngineRequest) {
        Pair pair;
        if (locationEngineRequest.getPriority() == 3) {
            return null;
        }
        Criteria criteria = new Criteria();
        int priority = locationEngineRequest.getPriority();
        if (priority == 0) {
            pair = new Pair(3, 3);
        } else if (priority != 1) {
            pair = priority != 2 ? new Pair(0, 0) : new Pair(1, 1);
        } else {
            pair = new Pair(2, 2);
        }
        int iIntValue = ((Number) pair.getCom.mapbox.api.directions.v5.DirectionsCriteria.SOURCE_FIRST java.lang.String()).intValue();
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        criteria.setPowerRequirement(iIntValue);
        criteria.setHorizontalAccuracy(iIntValue2);
        criteria.setVerticalAccuracy(iIntValue2);
        criteria.setBearingAccuracy(iIntValue2);
        criteria.setSpeedAccuracy(iIntValue2);
        return criteria;
    }

    @NotNull
    public static final LocationRequest toGoogleLocationRequest(@NotNull LocationEngineRequest locationEngineRequest) {
        int i7;
        Intrinsics.j(locationEngineRequest, "<this>");
        LocationRequest request = LocationRequest.create();
        int priority = locationEngineRequest.getPriority();
        if (priority == 0) {
            i7 = 100;
        } else if (priority != 1) {
            i7 = priority != 2 ? 105 : 104;
        } else {
            i7 = 102;
        }
        request.setPriority(i7);
        request.setInterval(locationEngineRequest.getInterval());
        request.setFastestInterval(locationEngineRequest.getFastestInterval());
        request.setMaxWaitTime(locationEngineRequest.getMaxWaitTime());
        request.setSmallestDisplacement(locationEngineRequest.getDisplacement());
        Intrinsics.i(request, "request");
        return request;
    }

    @NotNull
    public static final Triple<Long, Float, Criteria> toLocationManagerRequest(@NotNull LocationEngineRequest locationEngineRequest) {
        Intrinsics.j(locationEngineRequest, "<this>");
        return new Triple<>(Long.valueOf(locationEngineRequest.getInterval()), Float.valueOf(locationEngineRequest.getDisplacement()), toCriteria(locationEngineRequest));
    }
}
