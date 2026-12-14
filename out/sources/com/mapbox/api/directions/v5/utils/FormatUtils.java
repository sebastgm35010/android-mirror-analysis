package com.mapbox.api.directions.v5.utils;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.api.directions.v5.models.Bearing;
import com.mapbox.geojson.Point;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class FormatUtils {
    public static final String ISO_8601_PATTERN = "yyyy-MM-dd'T'HH:mm";

    @Nullable
    public static String formatBearings(@Nullable List<Bearing> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Bearing bearing : list) {
            if (bearing == null) {
                arrayList.add(null);
            } else {
                arrayList.add(String.format(Locale.US, "%s,%s", formatDouble(bearing.angle()), formatDouble(bearing.degrees())));
            }
        }
        return join(";", arrayList);
    }

    @Nullable
    public static String formatDistributions(@Nullable List<Integer[]> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Integer[] numArr : list) {
            if (numArr.length == 0) {
                arrayList.add(null);
            } else {
                arrayList.add(String.format(Locale.US, "%s,%s", formatDouble(numArr[0].intValue()), formatDouble(numArr[1].intValue())));
            }
        }
        return join(";", arrayList);
    }

    @NonNull
    public static String formatDouble(double d7) {
        Locale locale = Locale.US;
        return String.format(locale, "%s", new DecimalFormat("0.#######", new DecimalFormatSymbols(locale)).format(d7));
    }

    @Nullable
    public static String formatIntegers(@Nullable List<Integer> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Integer num : list) {
            if (num == null) {
                arrayList.add(null);
            } else {
                arrayList.add(Integer.toString(num.intValue()));
            }
        }
        return join(";", arrayList);
    }

    @Nullable
    public static String formatPointsList(@Nullable List<Point> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Point point : list) {
            if (point == null) {
                arrayList.add(null);
            } else {
                arrayList.add(String.format(Locale.US, "%s,%s", formatDouble(point.longitude()), formatDouble(point.latitude())));
            }
        }
        return join(";", arrayList);
    }

    @Nullable
    public static String formatRadiuses(@Nullable List<Double> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Double d7 : list) {
            if (d7 == null) {
                arrayList.add(null);
            } else if (d7.doubleValue() == Double.POSITIVE_INFINITY) {
                arrayList.add("unlimited");
            } else {
                arrayList.add(String.format(Locale.US, "%s", formatDouble(d7.doubleValue())));
            }
        }
        return join(";", arrayList);
    }

    @Nullable
    public static String join(@NonNull CharSequence charSequence, @Nullable List<?> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        boolean z6 = true;
        for (int i7 = 0; i7 <= list.size() - 1; i7++) {
            if (z6) {
                z6 = false;
            } else {
                sb.append(charSequence);
            }
            Object obj = list.get(i7);
            if (obj != null) {
                sb.append(obj);
            }
        }
        return sb.toString();
    }
}
