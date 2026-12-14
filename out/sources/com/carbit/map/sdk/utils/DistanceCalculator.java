package com.carbit.map.sdk.utils;

import com.blankj.utilcode.constant.CacheConstants;
import com.carbit.base.utils.NumberUtilsKt;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mapbox.geojson.Point;
import java.math.RoundingMode;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0002J\u0012\u0010\u0011\u001a\u00020\u0004*\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012J\u0012\u0010\u0014\u001a\u00020\u0004*\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012J\n\u0010\u0015\u001a\u00020\u000b*\u00020\u000bJ\n\u0010\u0016\u001a\u00020\u000b*\u00020\u0017J\n\u0010\u0018\u001a\u00020\u000b*\u00020\u0004J\n\u0010\u0019\u001a\u00020\u000b*\u00020\u0004J\n\u0010\u001a\u001a\u00020\u000b*\u00020\u0004J\n\u0010\u001b\u001a\u00020\u000b*\u00020\u0004J\n\u0010\u001c\u001a\u00020\u000b*\u00020\u0004J\n\u0010\u001d\u001a\u00020\u000b*\u00020\u0004J\n\u0010\u001e\u001a\u00020\u000e*\u00020\u0004J\n\u0010\u001f\u001a\u00020\u000e*\u00020\u0004J\n\u0010 \u001a\u00020\u0004*\u00020\u0004J\n\u0010!\u001a\u00020\u0004*\u00020\u0004J\n\u0010\"\u001a\u00020\u0004*\u00020\u0004J\n\u0010#\u001a\u00020\u0004*\u00020\u0004R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006$"}, d2 = {"Lcom/carbit/map/sdk/utils/DistanceCalculator;", "", "()V", "EARTH_RADIUS", "", "getEARTH_RADIUS", "()D", "setEARTH_RADIUS", "(D)V", "coverDistance", "", "", "distance", "showUnit", "", "rad", "d", "angleFrom", "Lcom/mapbox/geojson/Point;", TtmlNode.END, "distanceFrom", "fixDecade", "getDurationStr", "", "getHour", "getHourMinuteFormat", "getMinute", "getMinuteForHour", "getMinuteForHourFormat", "getRemainingTime", "isHours", "isMinutes", "kmToFt", "kmToMiles", "mToKm", "mToMiles", "module_map_sdk_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class DistanceCalculator {

    @NotNull
    public static final DistanceCalculator INSTANCE = new DistanceCalculator();
    private static double EARTH_RADIUS = 6378.137d;

    private DistanceCalculator() {
    }

    private final double rad(double d7) {
        return (d7 * 3.141592653589793d) / 180.0d;
    }

    public final double angleFrom(@NotNull Point point, @NotNull Point end) {
        Intrinsics.j(point, "<this>");
        Intrinsics.j(end, "end");
        double d7 = 360;
        double degrees = (Math.toDegrees(Math.atan2(Math.sin(end.longitude() - point.longitude()) * Math.cos(end.latitude()), (Math.cos(point.latitude()) * Math.sin(end.latitude())) - ((Math.sin(point.latitude()) * Math.cos(end.latitude())) * Math.cos(end.longitude() - point.longitude())))) + d7) % d7;
        return point.longitude() < 0.0d ? d7 - degrees : degrees;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003e A[PHI: r0
  0x003e: PHI (r0v14 java.lang.String) = (r0v13 java.lang.String), (r0v16 java.lang.String) binds: [B:18:0x0053, B:13:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    @NotNull
    public final Map<String, String> coverDistance(double distance, boolean showUnit) {
        String str;
        String strDigits$default;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str2 = "";
        if (MapSettingUtil.INSTANCE.isMetricUnits()) {
            if (distance < 1.0d) {
                strDigits$default = NumberUtilsKt.digits$default(distance * ((double) 1000), 0, 0, 2, (Object) null);
                if (showUnit) {
                    str2 = "m";
                }
            } else if (distance < 100.0d) {
                strDigits$default = NumberUtilsKt.digits$default(distance, 1, 0, 2, (Object) null);
                if (showUnit) {
                    str2 = "km";
                }
            } else if (distance < 1000.0d) {
                strDigits$default = NumberUtilsKt.digits$default(distance, 0, 0, 2, (Object) null);
                if (showUnit) {
                    str2 = "km";
                }
            } else if (distance < 9000.0d) {
                strDigits$default = NumberUtilsKt.digits$default(distance / ((double) 1000), 0, 0, 2, (Object) null);
                if (showUnit) {
                    str2 = "kkm";
                }
            } else {
                str2 = showUnit ? "kkm" : "";
                strDigits$default = "9";
            }
            String str3 = str2;
            str2 = strDigits$default;
            str = str3;
        } else {
            str = "";
        }
        linkedHashMap.put("distance", str2);
        linkedHashMap.put("unit", str);
        return linkedHashMap;
    }

    public final double distanceFrom(@NotNull Point point, @NotNull Point end) {
        Intrinsics.j(point, "<this>");
        Intrinsics.j(end, "end");
        double dRad = rad(point.latitude());
        double dRad2 = rad(end.latitude());
        double dRad3 = rad(point.longitude()) - rad(end.longitude());
        double d7 = 2;
        return d7 * Math.asin(Math.sqrt(Math.pow(Math.sin((dRad - dRad2) / d7), 2.0d) + (Math.cos(dRad) * Math.cos(dRad2) * Math.pow(Math.sin(dRad3 / d7), 2.0d)))) * EARTH_RADIUS;
    }

    @NotNull
    public final String fixDecade(@NotNull String str) {
        Intrinsics.j(str, "<this>");
        return str.length() < 2 ? Intrinsics.s("0", str) : str;
    }

    @NotNull
    public final String getDurationStr(long j7) {
        StringBuilder sb = new StringBuilder();
        long j8 = CacheConstants.HOUR;
        sb.append(j7 / j8);
        sb.append(':');
        long j9 = 60;
        sb.append(fixDecade(String.valueOf((j7 % j8) / j9)));
        sb.append(':');
        sb.append(fixDecade(String.valueOf(j7 % j9)));
        return sb.toString();
    }

    public final double getEARTH_RADIUS() {
        return EARTH_RADIUS;
    }

    @NotNull
    public final String getHour(double d7) {
        return NumberUtilsKt.digits(d7 / ((double) CacheConstants.HOUR), 0, RoundingMode.FLOOR.ordinal());
    }

    @NotNull
    public final String getHourMinuteFormat(double d7) {
        double d8 = CacheConstants.HOUR;
        RoundingMode roundingMode = RoundingMode.FLOOR;
        String strDigits = NumberUtilsKt.digits(d7 / d8, 0, roundingMode.ordinal());
        String strDigits2 = NumberUtilsKt.digits((d7 % d8) / ((double) 60), 0, roundingMode.ordinal());
        if (strDigits2.length() != 2) {
            strDigits2 = Intrinsics.s("0", strDigits2);
        }
        return strDigits + ':' + strDigits2;
    }

    @NotNull
    public final String getMinute(double d7) {
        return NumberUtilsKt.digits(d7 / ((double) 60), 0, RoundingMode.FLOOR.ordinal());
    }

    @NotNull
    public final String getMinuteForHour(double d7) {
        return NumberUtilsKt.digits((d7 % ((double) CacheConstants.HOUR)) / ((double) 60), 0, RoundingMode.FLOOR.ordinal());
    }

    @NotNull
    public final String getMinuteForHourFormat(double d7) {
        String strDigits = NumberUtilsKt.digits((d7 % ((double) CacheConstants.HOUR)) / ((double) 60), 0, RoundingMode.FLOOR.ordinal());
        return strDigits.length() == 2 ? strDigits : Intrinsics.s("0", strDigits);
    }

    @NotNull
    public final String getRemainingTime(double d7) {
        return d7 > 3600.0d ? NumberUtilsKt.digits$default(d7 / ((double) CacheConstants.HOUR), 1, 0, 2, (Object) null) : NumberUtilsKt.digits$default(d7 / ((double) 60), 0, 0, 2, (Object) null);
    }

    public final boolean isHours(double d7) {
        return d7 >= 3600.0d;
    }

    public final boolean isMinutes(double d7) {
        return d7 >= 60.0d;
    }

    public final double kmToFt(double d7) {
        return d7 * 3280.839895d;
    }

    public final double kmToMiles(double d7) {
        return d7 * 0.621371d;
    }

    public final double mToKm(double d7) {
        return d7 / ((double) 1000);
    }

    public final double mToMiles(double d7) {
        return (d7 / ((double) 1000)) * 0.621371d;
    }

    public final void setEARTH_RADIUS(double d7) {
        EARTH_RADIUS = d7;
    }
}
