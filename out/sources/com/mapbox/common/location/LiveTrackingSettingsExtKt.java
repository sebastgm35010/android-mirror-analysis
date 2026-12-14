package com.mapbox.common.location;

import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.location.LocationRequest;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import com.mapbox.bindgen.Value;
import com.mapbox.common.Logger;
import com.spotify.android.appremote.api.ContentApi;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a6\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\u0006\b\u0000\u0010\u0001\u0018\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0082\b¢\u0006\u0002\u0010\u0007\u001a\u000e\u0010\b\u001a\u00020\t*\u0004\u0018\u00010\u0006H\u0000\u001a\u0018\u0010\n\u001a\u00020\u000b*\u0004\u0018\u00010\u00062\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0000\u001a\u0018\u0010\r\u001a\u00020\u000e*\u0004\u0018\u00010\u00062\b\b\u0002\u0010\f\u001a\u00020\u000eH\u0000\u001a\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010*\u0004\u0018\u00010\u0006H\u0000\u001a\u001a\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00140\u0010*\u0004\u0018\u00010\u0006H\u0000¨\u0006\u0015"}, d2 = {"getValueSafely", ExifInterface.GPS_DIRECTION_TRUE, "key", "", "settings", "Ljava/util/HashMap;", "Lcom/mapbox/bindgen/Value;", "(Ljava/lang/String;Ljava/util/HashMap;)Ljava/lang/Object;", "isPassiveRequest", "", "minimumDisplacement", "", ContentApi.ContentType.DEFAULT, "minimumInterval", "", "toCriteria", "Lcom/mapbox/bindgen/Expected;", "Lcom/mapbox/common/location/LocationError;", "Landroid/location/Criteria;", "toLocationRequest", "Lcom/google/android/gms/location/LocationRequest;", "common_release"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class LiveTrackingSettingsExtKt {
    /* JADX WARN: Multi-variable type inference failed */
    private static final /* synthetic */ <T> T getValueSafely(String str, HashMap<String, Value> map) {
        Value value;
        T t6;
        if (map == null || (value = map.get(str)) == null || (t6 = (T) value.getContents()) == 0) {
            return null;
        }
        Intrinsics.p(4, ExifInterface.GPS_DIRECTION_TRUE);
        KClass kClassB = Reflection.b(Object.class);
        if (Intrinsics.e(kClassB, Reflection.b(Float.TYPE))) {
            if (t6 instanceof Long) {
                T t7 = (T) Float.valueOf(((Number) t6).longValue());
                Intrinsics.p(1, ExifInterface.GPS_DIRECTION_TRUE);
                return t7;
            }
        } else if (Intrinsics.e(kClassB, Reflection.b(Double.TYPE)) && (t6 instanceof Long)) {
            T t8 = (T) Double.valueOf(((Number) t6).longValue());
            Intrinsics.p(1, ExifInterface.GPS_DIRECTION_TRUE);
            return t8;
        }
        Intrinsics.p(3, ExifInterface.GPS_DIRECTION_TRUE);
        return t6;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0063  */
    /* JADX WARN: Code duplicated, block: B:27:0x0068  */
    /* JADX WARN: Instruction removed from duplicated block: B:27:0x0068, please report this as an issue */
    public static final boolean isPassiveRequest(@Nullable Value value) {
        Object contents;
        Value value2;
        if (value == null) {
            return false;
        }
        HashMap map = (HashMap) value.getContents();
        if (map == null || (value2 = (Value) map.get(LiveTrackingClientSettings.ACCURACY_CATEGORY)) == null || (contents = value2.getContents()) == null) {
            contents = null;
        } else {
            KClass kClassB = Reflection.b(String.class);
            if (Intrinsics.e(kClassB, Reflection.b(Float.TYPE))) {
                if (contents instanceof Long) {
                    contents = (String) Float.valueOf(((Number) contents).longValue());
                } else if (!(contents instanceof String)) {
                    Logger.e(BaseLiveTrackingClient.TAG, "Invalid type of \"" + LiveTrackingClientSettings.ACCURACY_CATEGORY + "\" parameter: " + Reflection.b(contents.getClass()));
                    contents = null;
                }
            } else if (Intrinsics.e(kClassB, Reflection.b(Double.TYPE)) && (contents instanceof Long)) {
                contents = (String) Double.valueOf(((Number) contents).longValue());
            } else if (!(contents instanceof String)) {
                Logger.e(BaseLiveTrackingClient.TAG, "Invalid type of \"" + LiveTrackingClientSettings.ACCURACY_CATEGORY + "\" parameter: " + Reflection.b(contents.getClass()));
                contents = null;
            }
        }
        String str = (String) contents;
        return str != null && Intrinsics.e(str, LiveTrackingClientAccuracyCategory.PASSIVE);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0064  */
    /* JADX WARN: Instruction removed from duplicated block: B:25:0x0064, please report this as an issue */
    public static final double minimumDisplacement(@Nullable Value value, double d7) {
        Object contents;
        if (value != null) {
            Object contents2 = value.getContents();
            if (contents2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.util.HashMap<kotlin.String, com.mapbox.bindgen.Value>");
            }
            Value value2 = (Value) ((HashMap) contents2).get(LiveTrackingClientSettings.MINIMUM_DISPLACEMENT);
            if (value2 == null || (contents = value2.getContents()) == null) {
                contents = null;
            } else {
                KClass kClassB = Reflection.b(Double.class);
                if (Intrinsics.e(kClassB, Reflection.b(Float.TYPE))) {
                    if (contents instanceof Long) {
                        contents = (Double) Float.valueOf(((Number) contents).longValue());
                    } else if (!(contents instanceof Double)) {
                        Logger.e(BaseLiveTrackingClient.TAG, "Invalid type of \"" + LiveTrackingClientSettings.MINIMUM_DISPLACEMENT + "\" parameter: " + Reflection.b(contents.getClass()));
                        contents = null;
                    }
                } else if (Intrinsics.e(kClassB, Reflection.b(Double.TYPE)) && (contents instanceof Long)) {
                    contents = Double.valueOf(((Number) contents).longValue());
                } else if (!(contents instanceof Double)) {
                    Logger.e(BaseLiveTrackingClient.TAG, "Invalid type of \"" + LiveTrackingClientSettings.MINIMUM_DISPLACEMENT + "\" parameter: " + Reflection.b(contents.getClass()));
                    contents = null;
                }
            }
            Double d8 = (Double) contents;
            if (d8 != null) {
                return d8.doubleValue();
            }
        }
        return d7;
    }

    public static /* synthetic */ double minimumDisplacement$default(Value value, double d7, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            d7 = 1.0d;
        }
        return minimumDisplacement(value, d7);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0061  */
    /* JADX WARN: Code duplicated, block: B:25:0x0066  */
    /* JADX WARN: Instruction removed from duplicated block: B:25:0x0066, please report this as an issue */
    public static final long minimumInterval(@Nullable Value value, long j7) {
        Object contents;
        if (value != null) {
            Object contents2 = value.getContents();
            if (contents2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.util.HashMap<kotlin.String, com.mapbox.bindgen.Value>");
            }
            Value value2 = (Value) ((HashMap) contents2).get(LiveTrackingClientSettings.MINIMUM_INTERVAL);
            if (value2 == null || (contents = value2.getContents()) == null) {
                contents = null;
            } else {
                KClass kClassB = Reflection.b(Long.class);
                if (Intrinsics.e(kClassB, Reflection.b(Float.TYPE))) {
                    if (contents instanceof Long) {
                        contents = (Long) Float.valueOf(((Number) contents).longValue());
                    } else if (!(contents instanceof Long)) {
                        Logger.e(BaseLiveTrackingClient.TAG, "Invalid type of \"" + LiveTrackingClientSettings.MINIMUM_INTERVAL + "\" parameter: " + Reflection.b(contents.getClass()));
                        contents = null;
                    }
                } else if (Intrinsics.e(kClassB, Reflection.b(Double.TYPE)) && (contents instanceof Long)) {
                    contents = (Long) Double.valueOf(((Number) contents).longValue());
                } else if (!(contents instanceof Long)) {
                    Logger.e(BaseLiveTrackingClient.TAG, "Invalid type of \"" + LiveTrackingClientSettings.MINIMUM_INTERVAL + "\" parameter: " + Reflection.b(contents.getClass()));
                    contents = null;
                }
            }
            Long l6 = (Long) contents;
            if (l6 != null) {
                return l6.longValue();
            }
        }
        return j7;
    }

    public static /* synthetic */ long minimumInterval$default(Value value, long j7, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            j7 = 1000;
        }
        return minimumInterval(value, j7);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:24:0x0068  */
    /* JADX WARN: Code duplicated, block: B:27:0x006d  */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00f8, code lost:
    
        if (r4.equals(com.mapbox.common.location.LiveTrackingClientAccuracyCategory.PASSIVE) == false) goto L52;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Instruction removed from duplicated block: B:27:0x006d, please report this as an issue */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.mapbox.bindgen.Expected<com.mapbox.common.location.LocationError, android.location.Criteria> toCriteria(@org.jetbrains.annotations.Nullable com.mapbox.bindgen.Value r4) {
        /*
            Method dump skipped, instruction units count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mapbox.common.location.LiveTrackingSettingsExtKt.toCriteria(com.mapbox.bindgen.Value):com.mapbox.bindgen.Expected");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:103:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:127:0x0288  */
    /* JADX WARN: Code duplicated, block: B:130:0x028d  */
    /* JADX WARN: Code duplicated, block: B:154:0x031a  */
    /* JADX WARN: Code duplicated, block: B:156:0x031e  */
    /* JADX WARN: Code duplicated, block: B:157:0x0320  */
    /* JADX WARN: Code duplicated, block: B:23:0x006e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0073  */
    /* JADX WARN: Code duplicated, block: B:73:0x0168  */
    /* JADX WARN: Code duplicated, block: B:76:0x016d  */
    /* JADX WARN: Instruction removed from duplicated block: B:103:0x01fd, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:130:0x028d, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:157:0x0320, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:26:0x0073, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:76:0x016d, please report this as an issue */
    @NotNull
    public static final Expected<LocationError, LocationRequest> toLocationRequest(@Nullable Value value) {
        Object contents;
        Object contents2;
        Object contents3;
        Object contents4;
        Object contents5;
        LocationRequest locationRequestCreate = LocationRequest.create();
        if (value != null) {
            Object contents6 = value.getContents();
            if (contents6 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.util.HashMap<kotlin.String, com.mapbox.bindgen.Value>");
            }
            Value value2 = (Value) ((HashMap) contents6).get(LiveTrackingClientSettings.ACCURACY_CATEGORY);
            Object objValueOf = null;
            if (value2 == null || (contents = value2.getContents()) == null) {
                contents = null;
            } else {
                KClass kClassB = Reflection.b(String.class);
                if (Intrinsics.e(kClassB, Reflection.b(Float.TYPE))) {
                    if (contents instanceof Long) {
                        contents = (String) Float.valueOf(((Number) contents).longValue());
                    } else if (contents instanceof String) {
                        Logger.e(BaseLiveTrackingClient.TAG, "Invalid type of \"" + LiveTrackingClientSettings.ACCURACY_CATEGORY + "\" parameter: " + Reflection.b(contents.getClass()));
                        Unit unit = Unit.f48771a;
                        contents = null;
                    }
                } else if (Intrinsics.e(kClassB, Reflection.b(Double.TYPE)) && (contents instanceof Long)) {
                    contents = (String) Double.valueOf(((Number) contents).longValue());
                } else if (contents instanceof String) {
                    Logger.e(BaseLiveTrackingClient.TAG, "Invalid type of \"" + LiveTrackingClientSettings.ACCURACY_CATEGORY + "\" parameter: " + Reflection.b(contents.getClass()));
                    Unit unit2 = Unit.f48771a;
                    contents = null;
                }
            }
            String str = (String) contents;
            if (str != null) {
                switch (str) {
                    case "medium":
                        locationRequestCreate.setPriority(102);
                        Unit unit3 = Unit.f48771a;
                        break;
                    case "passive":
                        locationRequestCreate.setPriority(105);
                        Unit unit4 = Unit.f48771a;
                        break;
                    case "low":
                        locationRequestCreate.setPriority(104);
                        Unit unit5 = Unit.f48771a;
                        break;
                    case "high":
                        locationRequestCreate.setPriority(100);
                        Unit unit6 = Unit.f48771a;
                        break;
                    case "extra_high":
                        locationRequestCreate.setPriority(100);
                        Unit unit7 = Unit.f48771a;
                        break;
                    default:
                        if (str.equals(LiveTrackingClientAccuracyCategory.MEDIUM)) {
                            locationRequestCreate.setPriority(102);
                            Unit unit8 = Unit.f48771a;
                            break;
                        }
                        Expected<LocationError, LocationRequest> expectedCreateError = ExpectedFactory.createError(new LocationError(LocationErrorCode.INVALID_ARGUMENT, Intrinsics.s("invalid \"accuracy_category\" value: ", str)));
                        Intrinsics.i(expectedCreateError, "createError(error)");
                        return expectedCreateError;
                }
            }
            Object contents7 = value.getContents();
            if (contents7 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.util.HashMap<kotlin.String, com.mapbox.bindgen.Value>");
            }
            Value value3 = (Value) ((HashMap) contents7).get("interval");
            if (value3 == null || (contents2 = value3.getContents()) == null) {
                contents2 = null;
            } else {
                KClass kClassB2 = Reflection.b(Long.class);
                if (Intrinsics.e(kClassB2, Reflection.b(Float.TYPE))) {
                    if (contents2 instanceof Long) {
                        contents2 = (Long) Float.valueOf(((Number) contents2).longValue());
                    } else if (contents2 instanceof Long) {
                        Logger.e(BaseLiveTrackingClient.TAG, "Invalid type of \"interval\" parameter: " + Reflection.b(contents2.getClass()));
                        Unit unit9 = Unit.f48771a;
                        contents2 = null;
                    }
                } else if (Intrinsics.e(kClassB2, Reflection.b(Double.TYPE)) && (contents2 instanceof Long)) {
                    contents2 = (Long) Double.valueOf(((Number) contents2).longValue());
                } else if (contents2 instanceof Long) {
                    Logger.e(BaseLiveTrackingClient.TAG, "Invalid type of \"interval\" parameter: " + Reflection.b(contents2.getClass()));
                    Unit unit10 = Unit.f48771a;
                    contents2 = null;
                }
            }
            Long l6 = (Long) contents2;
            if (l6 != null) {
                locationRequestCreate.setInterval(l6.longValue());
                Unit unit11 = Unit.f48771a;
            }
            Object contents8 = value.getContents();
            if (contents8 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.util.HashMap<kotlin.String, com.mapbox.bindgen.Value>");
            }
            Value value4 = (Value) ((HashMap) contents8).get(LiveTrackingClientSettings.MINIMUM_INTERVAL);
            if (value4 == null || (contents3 = value4.getContents()) == null) {
                contents3 = null;
            } else {
                KClass kClassB3 = Reflection.b(Long.class);
                if (Intrinsics.e(kClassB3, Reflection.b(Float.TYPE))) {
                    if (contents3 instanceof Long) {
                        contents3 = (Long) Float.valueOf(((Number) contents3).longValue());
                    } else if (contents3 instanceof Long) {
                        Logger.e(BaseLiveTrackingClient.TAG, "Invalid type of \"" + LiveTrackingClientSettings.MINIMUM_INTERVAL + "\" parameter: " + Reflection.b(contents3.getClass()));
                        Unit unit12 = Unit.f48771a;
                        contents3 = null;
                    }
                } else if (Intrinsics.e(kClassB3, Reflection.b(Double.TYPE)) && (contents3 instanceof Long)) {
                    contents3 = (Long) Double.valueOf(((Number) contents3).longValue());
                } else if (contents3 instanceof Long) {
                    Logger.e(BaseLiveTrackingClient.TAG, "Invalid type of \"" + LiveTrackingClientSettings.MINIMUM_INTERVAL + "\" parameter: " + Reflection.b(contents3.getClass()));
                    Unit unit13 = Unit.f48771a;
                    contents3 = null;
                }
            }
            Long l7 = (Long) contents3;
            if (l7 != null) {
                locationRequestCreate.setFastestInterval(l7.longValue());
                Unit unit14 = Unit.f48771a;
            }
            Object contents9 = value.getContents();
            if (contents9 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.util.HashMap<kotlin.String, com.mapbox.bindgen.Value>");
            }
            Value value5 = (Value) ((HashMap) contents9).get(LiveTrackingClientSettings.MAXIMUM_INTERVAL);
            if (value5 == null || (contents4 = value5.getContents()) == null) {
                contents4 = null;
            } else {
                KClass kClassB4 = Reflection.b(Long.class);
                if (Intrinsics.e(kClassB4, Reflection.b(Float.TYPE))) {
                    if (contents4 instanceof Long) {
                        contents4 = (Long) Float.valueOf(((Number) contents4).longValue());
                    } else if (contents4 instanceof Long) {
                        Logger.e(BaseLiveTrackingClient.TAG, "Invalid type of \"" + LiveTrackingClientSettings.MAXIMUM_INTERVAL + "\" parameter: " + Reflection.b(contents4.getClass()));
                        Unit unit15 = Unit.f48771a;
                        contents4 = null;
                    }
                } else if (Intrinsics.e(kClassB4, Reflection.b(Double.TYPE)) && (contents4 instanceof Long)) {
                    contents4 = (Long) Double.valueOf(((Number) contents4).longValue());
                } else if (contents4 instanceof Long) {
                    Logger.e(BaseLiveTrackingClient.TAG, "Invalid type of \"" + LiveTrackingClientSettings.MAXIMUM_INTERVAL + "\" parameter: " + Reflection.b(contents4.getClass()));
                    Unit unit16 = Unit.f48771a;
                    contents4 = null;
                }
            }
            Long l8 = (Long) contents4;
            if (l8 != null) {
                locationRequestCreate.setMaxWaitTime(l8.longValue());
                Unit unit17 = Unit.f48771a;
            }
            Object contents10 = value.getContents();
            if (contents10 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.util.HashMap<kotlin.String, com.mapbox.bindgen.Value>");
            }
            Value value6 = (Value) ((HashMap) contents10).get(LiveTrackingClientSettings.MINIMUM_DISPLACEMENT);
            if (value6 != null && (contents5 = value6.getContents()) != null) {
                KClass kClassB5 = Reflection.b(Double.class);
                if (Intrinsics.e(kClassB5, Reflection.b(Float.TYPE))) {
                    if (contents5 instanceof Long) {
                        objValueOf = (Double) Float.valueOf(((Number) contents5).longValue());
                    } else if (contents5 instanceof Double) {
                        objValueOf = contents5;
                    } else {
                        Logger.e(BaseLiveTrackingClient.TAG, "Invalid type of \"" + LiveTrackingClientSettings.MINIMUM_DISPLACEMENT + "\" parameter: " + Reflection.b(contents5.getClass()));
                        Unit unit18 = Unit.f48771a;
                    }
                } else if (Intrinsics.e(kClassB5, Reflection.b(Double.TYPE)) && (contents5 instanceof Long)) {
                    objValueOf = Double.valueOf(((Number) contents5).longValue());
                } else if (contents5 instanceof Double) {
                    objValueOf = contents5;
                } else {
                    Logger.e(BaseLiveTrackingClient.TAG, "Invalid type of \"" + LiveTrackingClientSettings.MINIMUM_DISPLACEMENT + "\" parameter: " + Reflection.b(contents5.getClass()));
                    Unit unit19 = Unit.f48771a;
                }
            }
            Double d7 = (Double) objValueOf;
            if (d7 != null) {
                locationRequestCreate.setSmallestDisplacement((float) d7.doubleValue());
                Unit unit20 = Unit.f48771a;
            }
        }
        Expected<LocationError, LocationRequest> expectedCreateValue = ExpectedFactory.createValue(locationRequestCreate);
        Intrinsics.i(expectedCreateValue, "createValue(request)");
        return expectedCreateValue;
    }
}
