package com.mapbox.turf;

import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import com.mapbox.geojson.Point;
import com.mapbox.geojson.Polygon;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class TurfTransformation {
    private static final int DEFAULT_STEPS = 64;
    private static final boolean SIMPLIFY_DEFAULT_HIGH_QUALITY = false;
    private static final double SIMPLIFY_DEFAULT_TOLERANCE = 1.0d;

    private TurfTransformation() {
    }

    public static Polygon circle(@NonNull Point point, double d7) {
        return circle(point, d7, 64, "kilometers");
    }

    @NonNull
    public static List<Point> simplify(@NonNull List<Point> list) {
        return simplify(list, 1.0d, false);
    }

    private static List<Point> simplifyDouglasPeucker(@NonNull List<Point> list, double d7) {
        if (list.size() <= 2) {
            return list;
        }
        int size = list.size() - 1;
        ArrayList arrayList = new ArrayList();
        arrayList.add(list.get(0));
        simplifyDouglasPeuckerStep(list, 0, size, d7, arrayList);
        arrayList.add(list.get(size));
        return arrayList;
    }

    private static void simplifyDouglasPeuckerStep(@NonNull List<Point> list, int i7, int i8, double d7, @NonNull List<Point> list2) {
        int i9 = 0;
        double d8 = d7;
        for (int i10 = i7 + 1; i10 < i8; i10++) {
            double dSquaredSegmentDistance = squaredSegmentDistance(list.get(i10), list.get(i7), list.get(i8));
            if (dSquaredSegmentDistance > d8) {
                i9 = i10;
                d8 = dSquaredSegmentDistance;
            }
        }
        if (d8 > d7) {
            if (i9 - i7 > 1) {
                simplifyDouglasPeuckerStep(list, i7, i9, d7, list2);
            }
            list2.add(list.get(i9));
            if (i8 - i9 > 1) {
                simplifyDouglasPeuckerStep(list, i9, i8, d7, list2);
            }
        }
    }

    private static List<Point> simplifyRadial(@NonNull List<Point> list, double d7) {
        if (list.size() <= 2) {
            return list;
        }
        Point point = list.get(0);
        ArrayList arrayList = new ArrayList();
        arrayList.add(point);
        Point point2 = list.get(1);
        for (int i7 = 1; i7 < list.size(); i7++) {
            point2 = list.get(i7);
            if (squaredDistance(point2, point) > d7) {
                arrayList.add(point2);
                point = point2;
            }
        }
        if (point != point2) {
            arrayList.add(point2);
        }
        return arrayList;
    }

    private static double squaredDistance(@NonNull Point point, @NonNull Point point2) {
        double dLongitude = point2.longitude() - point.longitude();
        double dLatitude = point2.latitude() - point.latitude();
        return (dLongitude * dLongitude) + (dLatitude * dLatitude);
    }

    private static double squaredSegmentDistance(@NonNull Point point, @NonNull Point point2, @NonNull Point point3) {
        double dLatitude = point2.latitude();
        double dLongitude = point2.longitude();
        double dLatitude2 = point3.latitude() - dLatitude;
        double dLongitude2 = point3.longitude() - dLongitude;
        if (dLatitude2 != 0.0d || dLongitude2 != 0.0d) {
            double dLatitude3 = (((point.latitude() - dLatitude) * dLatitude2) + ((point.longitude() - dLongitude) * dLongitude2)) / ((dLatitude2 * dLatitude2) + (dLongitude2 * dLongitude2));
            if (dLatitude3 > 1.0d) {
                dLatitude = point3.latitude();
                dLongitude = point3.longitude();
            } else if (dLatitude3 > 0.0d) {
                dLatitude += dLatitude2 * dLatitude3;
                dLongitude += dLongitude2 * dLatitude3;
            }
        }
        double dLatitude4 = point.latitude() - dLatitude;
        double dLongitude3 = point.longitude() - dLongitude;
        return (dLatitude4 * dLatitude4) + (dLongitude3 * dLongitude3);
    }

    public static Polygon circle(@NonNull Point point, double d7, @TurfConstants.TurfUnitCriteria String str) {
        return circle(point, d7, 64, str);
    }

    @NonNull
    public static List<Point> simplify(@NonNull List<Point> list, double d7) {
        return simplify(list, d7, false);
    }

    public static Polygon circle(@NonNull Point point, double d7, @IntRange(from = 1) int i7, @TurfConstants.TurfUnitCriteria String str) {
        ArrayList arrayList = new ArrayList();
        for (int i8 = 0; i8 < i7; i8++) {
            arrayList.add(TurfMeasurement.destination(point, d7, (((double) i8) * 360.0d) / ((double) i7), str));
        }
        if (arrayList.size() > 0) {
            arrayList.add((Point) arrayList.get(0));
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(arrayList);
        return Polygon.fromLngLats(arrayList2);
    }

    @NonNull
    public static List<Point> simplify(@NonNull List<Point> list, boolean z6) {
        return simplify(list, 1.0d, z6);
    }

    @NonNull
    public static List<Point> simplify(@NonNull List<Point> list, double d7, boolean z6) {
        if (list.size() <= 2) {
            return list;
        }
        double d8 = d7 * d7;
        if (!z6) {
            list = simplifyRadial(list, d8);
        }
        return simplifyDouglasPeucker(list, d8);
    }
}
