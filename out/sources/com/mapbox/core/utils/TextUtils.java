package com.mapbox.core.utils;

import com.mapbox.api.directions.v5.DirectionsCriteria;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public final class TextUtils {
    private TextUtils() {
    }

    @Deprecated
    public static String formatApproaches(String[] strArr) {
        for (int i7 = 0; i7 < strArr.length; i7++) {
            String str = strArr[i7];
            if (str == null) {
                strArr[i7] = "";
            } else if (!str.equals(DirectionsCriteria.APPROACH_UNRESTRICTED) && !strArr[i7].equals(DirectionsCriteria.APPROACH_CURB) && !strArr[i7].isEmpty()) {
                return null;
            }
        }
        return join(";", strArr);
    }

    @Deprecated
    public static String formatBearing(List<Double[]> list) {
        if (list.isEmpty()) {
            return null;
        }
        String[] strArr = new String[list.size()];
        for (int i7 = 0; i7 < list.size(); i7++) {
            if (list.get(i7).length == 0) {
                strArr[i7] = "";
            } else {
                strArr[i7] = String.format(Locale.US, "%s,%s", formatCoordinate(list.get(i7)[0].doubleValue()), formatCoordinate(list.get(i7)[1].doubleValue()));
            }
        }
        return join(";", strArr);
    }

    public static String formatCoordinate(double d7) {
        Locale locale = Locale.US;
        return String.format(locale, "%s", new DecimalFormat("0.######", new DecimalFormatSymbols(locale)).format(d7));
    }

    @Deprecated
    public static String formatDistributions(List<Integer[]> list) {
        if (list.isEmpty()) {
            return null;
        }
        String[] strArr = new String[list.size()];
        for (int i7 = 0; i7 < list.size(); i7++) {
            if (list.get(i7).length == 0) {
                strArr[i7] = "";
            } else {
                strArr[i7] = String.format(Locale.US, "%s,%s", formatCoordinate(list.get(i7)[0].intValue()), formatCoordinate(list.get(i7)[1].intValue()));
            }
        }
        return join(";", strArr);
    }

    @Deprecated
    public static String formatRadiuses(double[] dArr) {
        if (dArr == null || dArr.length == 0) {
            return null;
        }
        String[] strArr = new String[dArr.length];
        for (int i7 = 0; i7 < dArr.length; i7++) {
            double d7 = dArr[i7];
            if (d7 == Double.POSITIVE_INFINITY) {
                strArr[i7] = "unlimited";
            } else {
                strArr[i7] = String.format(Locale.US, "%s", formatCoordinate(d7));
            }
        }
        return join(";", strArr);
    }

    @Deprecated
    public static String formatWaypointNames(String[] strArr) {
        for (int i7 = 0; i7 < strArr.length; i7++) {
            if (strArr[i7] == null) {
                strArr[i7] = "";
            }
        }
        return join(";", strArr);
    }

    public static boolean isEmpty(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }

    public static String join(CharSequence charSequence, Object[] objArr) {
        if (objArr == null) {
            return null;
        }
        boolean z6 = true;
        if (objArr.length < 1) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (Object obj : objArr) {
            if (z6) {
                z6 = false;
            } else {
                sb.append(charSequence);
            }
            sb.append(obj);
        }
        return sb.toString();
    }

    public static String formatCoordinate(double d7, int i7) {
        String str = "0." + new String(new char[i7]).replace("\u0000", "0");
        DecimalFormat decimalFormat = (DecimalFormat) NumberFormat.getInstance(Locale.US);
        decimalFormat.applyPattern(str);
        decimalFormat.setRoundingMode(RoundingMode.FLOOR);
        return decimalFormat.format(d7);
    }
}
