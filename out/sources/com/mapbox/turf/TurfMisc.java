package com.mapbox.turf;

import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.LineString;
import com.mapbox.geojson.Point;
import com.mapbox.turf.models.LineIntersectsResult;
import java.util.ArrayList;
import java.util.List;
import net.easyconn.carman.utils.FileUtils;

/* JADX INFO: loaded from: classes7.dex */
public final class TurfMisc {
    private static final String INDEX_KEY = "index";

    private TurfMisc() {
        throw new AssertionError("No Instances.");
    }

    @NonNull
    public static List<Point> lineIntersect(@NonNull LineString lineString, @NonNull LineString lineString2) {
        ArrayList arrayList = new ArrayList();
        Point[] pointArr = (Point[]) lineString.coordinates().toArray(new Point[lineString.coordinates().size()]);
        Point[] pointArr2 = (Point[]) lineString2.coordinates().toArray(new Point[lineString2.coordinates().size()]);
        for (int i7 = 0; i7 < pointArr.length - 1; i7++) {
            int i8 = 0;
            while (i8 < pointArr2.length - 1) {
                double dLongitude = pointArr[i7].longitude();
                double dLatitude = pointArr[i7].latitude();
                int i9 = i7 + 1;
                double dLongitude2 = pointArr[i9].longitude();
                double dLatitude2 = pointArr[i9].latitude();
                double dLongitude3 = pointArr2[i8].longitude();
                double dLatitude3 = pointArr2[i8].latitude();
                i8++;
                LineIntersectsResult lineIntersectsResultLineIntersects = lineIntersects(dLongitude, dLatitude, dLongitude2, dLatitude2, dLongitude3, dLatitude3, pointArr2[i8].longitude(), pointArr2[i8].latitude());
                if (lineIntersectsResultLineIntersects != null) {
                    arrayList.add(Point.fromLngLat(lineIntersectsResultLineIntersects.horizontalIntersection().doubleValue(), lineIntersectsResultLineIntersects.verticalIntersection().doubleValue()));
                }
            }
        }
        return arrayList;
    }

    private static LineIntersectsResult lineIntersects(double d7, double d8, double d9, double d10, double d11, double d12, double d13, double d14) {
        LineIntersectsResult lineIntersectsResultBuild = LineIntersectsResult.builder().onLine1(false).onLine2(false).build();
        double d15 = d14 - d12;
        double d16 = d9 - d7;
        double d17 = d13 - d11;
        double d18 = d10 - d8;
        double d19 = (d15 * d16) - (d17 * d18);
        if (d19 == 0.0d) {
            if (lineIntersectsResultBuild.horizontalIntersection() == null || lineIntersectsResultBuild.verticalIntersection() == null) {
                return null;
            }
            return lineIntersectsResultBuild;
        }
        double d20 = d8 - d12;
        double d21 = d7 - d11;
        double d22 = ((d17 * d20) - (d15 * d21)) / d19;
        double d23 = ((d20 * d16) - (d21 * d18)) / d19;
        LineIntersectsResult lineIntersectsResultBuild2 = lineIntersectsResultBuild.toBuilder().horizontalIntersection(Double.valueOf(d7 + (d16 * d22))).build().toBuilder().verticalIntersection(Double.valueOf(d8 + (d18 * d22))).build();
        if (d22 >= 0.0d && d22 <= 1.0d) {
            lineIntersectsResultBuild2 = lineIntersectsResultBuild2.toBuilder().onLine1(true).build();
        }
        if (d23 >= 0.0d && d23 <= 1.0d) {
            lineIntersectsResultBuild2 = lineIntersectsResultBuild2.toBuilder().onLine2(true).build();
        }
        if (lineIntersectsResultBuild2.onLine1() && lineIntersectsResultBuild2.onLine2()) {
            return lineIntersectsResultBuild2;
        }
        return null;
    }

    @NonNull
    public static LineString lineSlice(@NonNull Point point, @NonNull Point point2, @NonNull Feature feature) {
        if (feature.geometry() == null) {
            throw new NullPointerException("Feature.geometry() == null");
        }
        if (feature.geometry().type().equals("LineString")) {
            return lineSlice(point, point2, (LineString) feature.geometry());
        }
        throw new TurfException("input must be a LineString Feature or Geometry");
    }

    @NonNull
    public static LineString lineSliceAlong(@NonNull Feature feature, @FloatRange(from = 0.0d) double d7, @FloatRange(from = 0.0d) double d8, @NonNull @TurfConstants.TurfUnitCriteria String str) {
        if (feature.geometry() == null) {
            throw new NullPointerException("Feature.geometry() == null");
        }
        if (feature.geometry().type().equals("LineString")) {
            return lineSliceAlong((LineString) feature.geometry(), d7, d8, str);
        }
        throw new TurfException("input must be a LineString Feature or Geometry");
    }

    @NonNull
    public static Feature nearestPointOnLine(@NonNull Point point, @NonNull List<Point> list) {
        return nearestPointOnLine(point, list, null);
    }

    @NonNull
    public static Feature nearestPointOnLine(@NonNull Point point, @NonNull List<Point> list, @Nullable @TurfConstants.TurfUnitCriteria String str) {
        Feature featureFromGeometry;
        if (list.size() < 2) {
            throw new TurfException("Turf nearestPointOnLine requires a List of Points made up of at least 2 coordinates.");
        }
        String str2 = str == null ? "kilometers" : str;
        Feature featureFromGeometry2 = Feature.fromGeometry(Point.fromLngLat(Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY));
        featureFromGeometry2.addNumberProperty("dist", Double.valueOf(Double.POSITIVE_INFINITY));
        int i7 = 0;
        Feature feature = featureFromGeometry2;
        while (i7 < list.size() - 1) {
            Feature featureFromGeometry3 = Feature.fromGeometry(list.get(i7));
            int i8 = i7 + 1;
            Feature featureFromGeometry4 = Feature.fromGeometry(list.get(i8));
            featureFromGeometry3.addNumberProperty("dist", Double.valueOf(TurfMeasurement.distance(point, (Point) featureFromGeometry3.geometry(), str2)));
            featureFromGeometry4.addNumberProperty("dist", Double.valueOf(TurfMeasurement.distance(point, (Point) featureFromGeometry4.geometry(), str2)));
            double dMax = Math.max(featureFromGeometry3.properties().get("dist").getAsDouble(), featureFromGeometry4.properties().get("dist").getAsDouble());
            double dBearing = TurfMeasurement.bearing((Point) featureFromGeometry3.geometry(), (Point) featureFromGeometry4.geometry());
            String str3 = str2;
            Feature featureFromGeometry5 = Feature.fromGeometry(TurfMeasurement.destination(point, dMax, dBearing + 90.0d, str3));
            Feature featureFromGeometry6 = Feature.fromGeometry(TurfMeasurement.destination(point, dMax, dBearing - 90.0d, str3));
            LineIntersectsResult lineIntersectsResultLineIntersects = lineIntersects(((Point) featureFromGeometry5.geometry()).longitude(), ((Point) featureFromGeometry5.geometry()).latitude(), ((Point) featureFromGeometry6.geometry()).longitude(), ((Point) featureFromGeometry6.geometry()).latitude(), ((Point) featureFromGeometry3.geometry()).longitude(), ((Point) featureFromGeometry3.geometry()).latitude(), ((Point) featureFromGeometry4.geometry()).longitude(), ((Point) featureFromGeometry4.geometry()).latitude());
            if (lineIntersectsResultLineIntersects != null) {
                featureFromGeometry = Feature.fromGeometry(Point.fromLngLat(lineIntersectsResultLineIntersects.horizontalIntersection().doubleValue(), lineIntersectsResultLineIntersects.verticalIntersection().doubleValue()));
                featureFromGeometry.addNumberProperty("dist", Double.valueOf(TurfMeasurement.distance(point, (Point) featureFromGeometry.geometry(), str2)));
            } else {
                featureFromGeometry = null;
            }
            if (((Double) featureFromGeometry3.getNumberProperty("dist")).doubleValue() < ((Double) feature.getNumberProperty("dist")).doubleValue()) {
                featureFromGeometry3.addNumberProperty(INDEX_KEY, Integer.valueOf(i7));
                feature = featureFromGeometry3;
            }
            if (((Double) featureFromGeometry4.getNumberProperty("dist")).doubleValue() < ((Double) feature.getNumberProperty("dist")).doubleValue()) {
                featureFromGeometry4.addNumberProperty(INDEX_KEY, Integer.valueOf(i7));
            } else {
                featureFromGeometry4 = feature;
            }
            if (featureFromGeometry == null || ((Double) featureFromGeometry.getNumberProperty("dist")).doubleValue() >= ((Double) featureFromGeometry4.getNumberProperty("dist")).doubleValue()) {
                feature = featureFromGeometry4;
            } else {
                featureFromGeometry.addNumberProperty(INDEX_KEY, Integer.valueOf(i7));
                feature = featureFromGeometry;
            }
            i7 = i8;
        }
        return feature;
    }

    @NonNull
    public static LineString lineSlice(@NonNull Point point, @NonNull Point point2, @NonNull LineString lineString) {
        List<Point> listCoordinates = lineString.coordinates();
        if (listCoordinates.size() >= 2) {
            if (!point.equals(point2)) {
                Feature featureNearestPointOnLine = nearestPointOnLine(point, listCoordinates);
                Feature featureNearestPointOnLine2 = nearestPointOnLine(point2, listCoordinates);
                ArrayList arrayList = new ArrayList();
                if (((Integer) featureNearestPointOnLine.getNumberProperty(INDEX_KEY)).intValue() <= ((Integer) featureNearestPointOnLine2.getNumberProperty(INDEX_KEY)).intValue()) {
                    arrayList.add(featureNearestPointOnLine);
                    arrayList.add(featureNearestPointOnLine2);
                } else {
                    arrayList.add(featureNearestPointOnLine2);
                    arrayList.add(featureNearestPointOnLine);
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add((Point) ((Feature) arrayList.get(0)).geometry());
                for (int iIntValue = ((Integer) ((Feature) arrayList.get(0)).getNumberProperty(INDEX_KEY)).intValue() + 1; iIntValue < ((Integer) ((Feature) arrayList.get(1)).getNumberProperty(INDEX_KEY)).intValue() + 1; iIntValue++) {
                    arrayList2.add(listCoordinates.get(iIntValue));
                }
                arrayList2.add((Point) ((Feature) arrayList.get(1)).geometry());
                return LineString.fromLngLats(arrayList2);
            }
            throw new TurfException("Start and stop points in Turf lineSlice cannot equal each other.");
        }
        throw new TurfException("Turf lineSlice requires a LineString made up of at least 2 coordinates.");
    }

    @NonNull
    public static LineString lineSliceAlong(@NonNull LineString lineString, @FloatRange(from = 0.0d) double d7, @FloatRange(from = 0.0d) double d8, @NonNull @TurfConstants.TurfUnitCriteria String str) {
        List<Point> listCoordinates = lineString.coordinates();
        if (listCoordinates.size() < 2) {
            throw new TurfException("Turf lineSlice requires a LineString Geometry made up of at least 2 coordinates. The LineString passed in only contains " + listCoordinates.size() + FileUtils.FILE_EXTENSION_SEPARATOR);
        }
        if (d7 != d8) {
            ArrayList arrayList = new ArrayList(2);
            int i7 = 0;
            double dDistance = 0.0d;
            while (i7 < listCoordinates.size() && (d7 < dDistance || i7 != listCoordinates.size() - 1)) {
                if (dDistance > d7 && arrayList.size() == 0) {
                    double d9 = d7 - dDistance;
                    if (d9 == 0.0d) {
                        arrayList.add(listCoordinates.get(i7));
                        return LineString.fromLngLats(arrayList);
                    }
                    arrayList.add(TurfMeasurement.destination(listCoordinates.get(i7), d9, TurfMeasurement.bearing(listCoordinates.get(i7), listCoordinates.get(i7 - 1)) - 180.0d, str));
                }
                if (dDistance >= d8) {
                    double d10 = d8 - dDistance;
                    if (d10 == 0.0d) {
                        arrayList.add(listCoordinates.get(i7));
                        return LineString.fromLngLats(arrayList);
                    }
                    arrayList.add(TurfMeasurement.destination(listCoordinates.get(i7), d10, TurfMeasurement.bearing(listCoordinates.get(i7), listCoordinates.get(i7 - 1)) - 180.0d, str));
                    return LineString.fromLngLats(arrayList);
                }
                if (dDistance >= d7) {
                    arrayList.add(listCoordinates.get(i7));
                }
                if (i7 == listCoordinates.size() - 1) {
                    return LineString.fromLngLats(arrayList);
                }
                Point point = listCoordinates.get(i7);
                i7++;
                dDistance += TurfMeasurement.distance(point, listCoordinates.get(i7), str);
            }
            if (dDistance >= d7) {
                return LineString.fromLngLats(arrayList);
            }
            throw new TurfException("Start position is beyond line");
        }
        throw new TurfException("Start and stop distance in Turf lineSliceAlong cannot equal each other.");
    }
}
