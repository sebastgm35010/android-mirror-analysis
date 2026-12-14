package com.mapbox.navigation.core.navigator;

import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import com.mapbox.bindgen.Value;
import com.mapbox.geojson.Point;
import com.mapbox.navigation.utils.internal.LoggerProviderKt;
import com.mapbox.navigator.FixLocation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.g;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002\u001a&\u0010\f\u001a\u00020\r*\u0012\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000f0\u000ej\u0002`\u00102\b\b\u0002\u0010\u0011\u001a\u00020\rH\u0000\u001a\f\u0010\u0012\u001a\u00020\u0013*\u00020\u0014H\u0000\u001a\f\u0010\u0015\u001a\u00020\u0014*\u00020\u0013H\u0000\u001a\u0018\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\u0017*\b\u0012\u0004\u0012\u00020\u00130\u0017H\u0000\u001a\u001c\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000f0\u000ej\u0002`\u0010*\u00020\rH\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u001d\u0010\u0002\u001a\u0004\u0018\u00010\u00038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0004\u0010\u0005*$\b\u0000\u0010\u0019\"\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000f`\u001a2\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000f0\u000e¨\u0006\u001b"}, d2 = {"LOG_CATEGORY", "", "setIsFromMockProviderMethod", "Ljava/lang/reflect/Method;", "getSetIsFromMockProviderMethod", "()Ljava/lang/reflect/Method;", "setIsFromMockProviderMethod$delegate", "Lkotlin/Lazy;", "isCurrentSdkVersionEqualOrGreaterThan", "", "sdkCode", "", "toBundle", "Landroid/os/Bundle;", "Ljava/util/HashMap;", "Lcom/mapbox/bindgen/Value;", "Lcom/mapbox/navigation/core/navigator/FixLocationExtras;", "bundle", "toFixLocation", "Lcom/mapbox/navigator/FixLocation;", "Landroid/location/Location;", "toLocation", "toLocations", "", "toMap", "FixLocationExtras", "Lkotlin/collections/HashMap;", "libnavigation-core_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
@JvmName(name = LocationEx.LOG_CATEGORY)
public final class LocationEx {

    @NotNull
    private static final String LOG_CATEGORY = "LocationEx";

    @NotNull
    private static final Lazy setIsFromMockProviderMethod$delegate = LazyKt__LazyJVMKt.b(new Function0<Method>() { // from class: com.mapbox.navigation.core.navigator.LocationEx$setIsFromMockProviderMethod$2
        @Override // kotlin.jvm.functions.Function0
        @Nullable
        public final Method invoke() {
            LocationEx$setIsFromMockProviderMethod$2$printError$1 locationEx$setIsFromMockProviderMethod$2$printError$1 = new Function1<Exception, Unit>() { // from class: com.mapbox.navigation.core.navigator.LocationEx$setIsFromMockProviderMethod$2$printError$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Exception) obj);
                    return Unit.f48771a;
                }

                public final void invoke(@NotNull Exception it) {
                    Intrinsics.j(it, "it");
                    LoggerProviderKt.logE(Intrinsics.s("Unable to find method for setting mock provider exception=", it), "LocationEx");
                }
            };
            try {
                return Location.class.getDeclaredMethod("setIsFromMockProvider", Boolean.TYPE);
            } catch (NoSuchMethodException e7) {
                locationEx$setIsFromMockProviderMethod$2$printError$1.invoke((Object) e7);
                return null;
            } catch (SecurityException e8) {
                locationEx$setIsFromMockProviderMethod$2$printError$1.invoke((Object) e8);
                return null;
            }
        }
    });

    private static final Method getSetIsFromMockProviderMethod() {
        return (Method) setIsFromMockProviderMethod$delegate.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
    }

    private static final boolean isCurrentSdkVersionEqualOrGreaterThan(int i7) {
        return Build.VERSION.SDK_INT >= i7;
    }

    @NotNull
    public static final Bundle toBundle(@NotNull HashMap<String, Value> map, @NotNull Bundle bundle) {
        Intrinsics.j(map, "<this>");
        Intrinsics.j(bundle, "bundle");
        for (Map.Entry<String, Value> entry : map.entrySet()) {
            Object contents = entry.getValue().getContents();
            if (contents instanceof Double) {
                bundle.putDouble(entry.getKey(), ((Number) contents).doubleValue());
            } else if (contents instanceof Long) {
                bundle.putLong(entry.getKey(), ((Number) contents).longValue());
            } else if (contents instanceof Boolean) {
                bundle.putBoolean(entry.getKey(), ((Boolean) contents).booleanValue());
            } else if (contents instanceof String) {
                bundle.putString(entry.getKey(), (String) contents);
            }
        }
        return bundle;
    }

    public static /* synthetic */ Bundle toBundle$default(HashMap map, Bundle bundle, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            bundle = new Bundle();
        }
        return toBundle(map, bundle);
    }

    @NotNull
    public static final FixLocation toFixLocation(@NotNull Location location) {
        Float fValueOf;
        Float fValueOf2;
        Float fValueOf3;
        Intrinsics.j(location, "<this>");
        if (isCurrentSdkVersionEqualOrGreaterThan(26)) {
            fValueOf = location.hasBearingAccuracy() ? Float.valueOf(location.getBearingAccuracyDegrees()) : null;
            fValueOf2 = location.hasSpeedAccuracy() ? Float.valueOf(location.getSpeedAccuracyMetersPerSecond()) : null;
            fValueOf3 = location.hasVerticalAccuracy() ? Float.valueOf(location.getVerticalAccuracyMeters()) : null;
        } else {
            fValueOf = null;
            fValueOf2 = null;
            fValueOf3 = null;
        }
        Point pointFromLngLat = Point.fromLngLat(location.getLongitude(), location.getLatitude());
        long elapsedRealtimeNanos = location.getElapsedRealtimeNanos();
        Date date = new Date(location.getTime());
        Float fValueOf4 = location.hasSpeed() ? Float.valueOf(location.getSpeed()) : null;
        Float fValueOf5 = location.hasBearing() ? Float.valueOf(location.getBearing()) : null;
        Float fValueOf6 = location.hasAltitude() ? Float.valueOf((float) location.getAltitude()) : null;
        Float fValueOf7 = location.hasAccuracy() ? Float.valueOf(location.getAccuracy()) : null;
        String provider = location.getProvider();
        Bundle extras = location.getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        return new FixLocation(pointFromLngLat, elapsedRealtimeNanos, date, fValueOf4, fValueOf5, fValueOf6, fValueOf7, provider, fValueOf, fValueOf2, fValueOf3, toMap(extras), location.isFromMockProvider());
    }

    @NotNull
    public static final Location toLocation(@NotNull FixLocation fixLocation) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.j(fixLocation, "<this>");
        Location location = new Location(fixLocation.getProvider());
        location.setLatitude(fixLocation.getCoordinate().latitude());
        location.setLongitude(fixLocation.getCoordinate().longitude());
        location.setTime(fixLocation.getTime().getTime());
        location.setElapsedRealtimeNanos(fixLocation.getMonotonicTimestampNanoseconds());
        Float speed = fixLocation.getSpeed();
        if (speed != null) {
            location.setSpeed(speed.floatValue());
        }
        Float bearing = fixLocation.getBearing();
        if (bearing != null) {
            location.setBearing(bearing.floatValue());
        }
        Float altitude = fixLocation.getAltitude();
        if (altitude != null) {
            location.setAltitude(altitude.floatValue());
        }
        Float accuracyHorizontal = fixLocation.getAccuracyHorizontal();
        if (accuracyHorizontal != null) {
            location.setAccuracy(accuracyHorizontal.floatValue());
        }
        if (isCurrentSdkVersionEqualOrGreaterThan(26)) {
            Float bearingAccuracy = fixLocation.getBearingAccuracy();
            if (bearingAccuracy != null) {
                location.setBearingAccuracyDegrees(bearingAccuracy.floatValue());
            }
            Float speedAccuracy = fixLocation.getSpeedAccuracy();
            if (speedAccuracy != null) {
                location.setSpeedAccuracyMetersPerSecond(speedAccuracy.floatValue());
            }
            Float verticalAccuracy = fixLocation.getVerticalAccuracy();
            if (verticalAccuracy != null) {
                location.setVerticalAccuracyMeters(verticalAccuracy.floatValue());
            }
        }
        HashMap<String, Value> extras = fixLocation.getExtras();
        Intrinsics.i(extras, "extras");
        location.setExtras(toBundle$default(extras, null, 1, null));
        Method setIsFromMockProviderMethod = getSetIsFromMockProviderMethod();
        if (setIsFromMockProviderMethod != null) {
            setIsFromMockProviderMethod.invoke(location, Boolean.valueOf(fixLocation.getIsMock()));
        }
        return location;
    }

    @NotNull
    public static final List<Location> toLocations(@NotNull List<? extends FixLocation> list) {
        Intrinsics.j(list, "<this>");
        List<? extends FixLocation> list2 = list;
        ArrayList arrayList = new ArrayList(g.v(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(toLocation((FixLocation) it.next()));
        }
        return arrayList;
    }

    @NotNull
    public static final HashMap<String, Value> toMap(@NotNull Bundle bundle) {
        Intrinsics.j(bundle, "<this>");
        HashMap<String, Value> map = new HashMap<>();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            if (obj instanceof Boolean) {
                map.put(str, new Value(((Boolean) obj).booleanValue()));
            } else if (obj instanceof Byte) {
                map.put(str, new Value(((Number) obj).byteValue()));
            } else if (obj instanceof Character) {
                map.put(str, new Value(String.valueOf(((Character) obj).charValue())));
            } else if (obj instanceof Double) {
                map.put(str, new Value(((Number) obj).doubleValue()));
            } else if (obj instanceof Float) {
                map.put(str, new Value(((Number) obj).floatValue()));
            } else if (obj instanceof Integer) {
                map.put(str, new Value(((Number) obj).intValue()));
            } else if (obj instanceof Long) {
                map.put(str, new Value(((Number) obj).longValue()));
            } else if (obj instanceof Short) {
                map.put(str, new Value(((Number) obj).shortValue()));
            } else if (obj instanceof String) {
                map.put(str, new Value((String) obj));
            } else {
                LoggerProviderKt.logW("Unsupported type in location extras", LOG_CATEGORY);
            }
        }
        return map;
    }
}
