package com.mapbox.geojson.utils;

import androidx.annotation.NonNull;
import com.mapbox.geojson.Point;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class PolylineUtils {
    private static final boolean SIMPLIFY_DEFAULT_HIGHEST_QUALITY = false;
    private static final double SIMPLIFY_DEFAULT_TOLERANCE = 1.0d;

    private PolylineUtils() {
    }

    @NonNull
    public static List<Point> decode(@NonNull String str, int i7) {
        int i8;
        int i9;
        int length = str.length();
        double dPow = Math.pow(10.0d, i7);
        ArrayList arrayList = new ArrayList((length + 1) / 2);
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i10 < length) {
            int i14 = 1;
            int i15 = 0;
            int i16 = 1;
            while (true) {
                i8 = i10 + 1;
                int iCharAt = str.charAt(i10) - '@';
                i16 += iCharAt << i15;
                i15 += 5;
                if (iCharAt < 31) {
                    break;
                }
                i10 = i8;
            }
            int i17 = ((i16 & 1) != 0 ? ~(i16 >> 1) : i16 >> 1) + i12;
            int i18 = 0;
            while (true) {
                i9 = i8 + 1;
                int iCharAt2 = str.charAt(i8) - '@';
                i14 += iCharAt2 << i18;
                i18 += 5;
                if (iCharAt2 < 31) {
                    break;
                }
                i8 = i9;
            }
            i13 += (i14 & 1) != 0 ? ~(i14 >> 1) : i14 >> 1;
            arrayList.add(Point.fromLngLat(((double) i13) / dPow, ((double) i17) / dPow));
            i11++;
            i12 = i17;
            i10 = i9;
        }
        return arrayList.subList(0, i11);
    }

    @NonNull
    public static String encode(@NonNull List<Point> list, int i7) {
        StringBuilder sb = new StringBuilder();
        double dPow = Math.pow(10.0d, i7);
        long j7 = 0;
        long j8 = 0;
        for (Point point : list) {
            long jRound = Math.round(point.latitude() * dPow);
            long jRound2 = Math.round(point.longitude() * dPow);
            encode(jRound - j7, sb);
            encode(jRound2 - j8, sb);
            j7 = jRound;
            j8 = jRound2;
        }
        return sb.toString();
    }

    private static double getSqDist(Point point, Point point2) {
        double dLongitude = point.longitude() - point2.longitude();
        double dLatitude = point.latitude() - point2.latitude();
        return (dLongitude * dLongitude) + (dLatitude * dLatitude);
    }

    private static double getSqSegDist(Point point, Point point2, Point point3) {
        double dLongitude = point2.longitude();
        double dLatitude = point2.latitude();
        double dLongitude2 = point3.longitude() - dLongitude;
        double dLatitude2 = point3.latitude() - dLatitude;
        if (dLongitude2 != 0.0d || dLatitude2 != 0.0d) {
            double dLongitude3 = (((point.longitude() - dLongitude) * dLongitude2) + ((point.latitude() - dLatitude) * dLatitude2)) / ((dLongitude2 * dLongitude2) + (dLatitude2 * dLatitude2));
            if (dLongitude3 > 1.0d) {
                dLongitude = point3.longitude();
                dLatitude = point3.latitude();
            } else if (dLongitude3 > 0.0d) {
                dLongitude += dLongitude2 * dLongitude3;
                dLatitude += dLatitude2 * dLongitude3;
            }
        }
        double dLongitude4 = point.longitude() - dLongitude;
        double dLatitude3 = point.latitude() - dLatitude;
        return (dLongitude4 * dLongitude4) + (dLatitude3 * dLatitude3);
    }

    @NonNull
    @Deprecated
    public static List<Point> simplify(@NonNull List<Point> list) {
        return simplify(list, 1.0d, false);
    }

    private static List<Point> simplifyDouglasPeucker(List<Point> list, double d7) {
        int size = list.size() - 1;
        ArrayList arrayList = new ArrayList();
        arrayList.add(list.get(0));
        arrayList.addAll(simplifyDpStep(list, 0, size, d7, arrayList));
        arrayList.add(list.get(size));
        return arrayList;
    }

    private static List<Point> simplifyDpStep(List<Point> list, int i7, int i8, double d7, List<Point> list2) {
        ArrayList arrayList = new ArrayList();
        int i9 = 0;
        double d8 = d7;
        for (int i10 = i7 + 1; i10 < i8; i10++) {
            double sqSegDist = getSqSegDist(list.get(i10), list.get(i7), list.get(i8));
            if (sqSegDist > d8) {
                i9 = i10;
                d8 = sqSegDist;
            }
        }
        if (d8 > d7) {
            if (i9 - i7 > 1) {
                arrayList.addAll(simplifyDpStep(list, i7, i9, d7, list2));
            }
            arrayList.add(list.get(i9));
            if (i8 - i9 > 1) {
                arrayList.addAll(simplifyDpStep(list, i9, i8, d7, list2));
            }
        }
        return arrayList;
    }

    private static List<Point> simplifyRadialDist(List<Point> list, double d7) {
        Point point = list.get(0);
        ArrayList arrayList = new ArrayList();
        arrayList.add(point);
        int size = list.size();
        Point point2 = null;
        for (int i7 = 1; i7 < size; i7++) {
            point2 = list.get(i7);
            if (getSqDist(point2, point) > d7) {
                arrayList.add(point2);
                point = point2;
            }
        }
        if (!point.equals(point2)) {
            arrayList.add(point2);
        }
        return arrayList;
    }

    @NonNull
    @Deprecated
    public static List<Point> simplify(@NonNull List<Point> list, double d7) {
        return simplify(list, d7, false);
    }

    @NonNull
    @Deprecated
    public static List<Point> simplify(@NonNull List<Point> list, boolean z6) {
        return simplify(list, 1.0d, z6);
    }

    @NonNull
    @Deprecated
    public static List<Point> simplify(@NonNull List<Point> list, double d7, boolean z6) {
        if (list.size() <= 2) {
            return list;
        }
        double d8 = d7 * d7;
        if (!z6) {
            list = simplifyRadialDist(list, d8);
        }
        return simplifyDouglasPeucker(list, d8);
    }

    private static void encode(long j7, StringBuilder sb) {
        long j8 = j7 << 1;
        if (j7 < 0) {
            j8 = ~j8;
        }
        while (j8 >= 32) {
            sb.append(Character.toChars((int) ((32 | (31 & j8)) + 63)));
            j8 >>= 5;
        }
        sb.append(Character.toChars((int) (j8 + 63)));
    }
}
