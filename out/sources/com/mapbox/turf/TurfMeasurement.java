package com.mapbox.turf;

import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.JsonObject;
import com.mapbox.geojson.BoundingBox;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.FeatureCollection;
import com.mapbox.geojson.GeoJson;
import com.mapbox.geojson.Geometry;
import com.mapbox.geojson.GeometryCollection;
import com.mapbox.geojson.LineString;
import com.mapbox.geojson.MultiLineString;
import com.mapbox.geojson.MultiPoint;
import com.mapbox.geojson.MultiPolygon;
import com.mapbox.geojson.Point;
import com.mapbox.geojson.Polygon;
import com.mapbox.geojson.constants.GeoJsonConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class TurfMeasurement {
    public static double EARTH_RADIUS = 6378137.0d;

    private TurfMeasurement() {
        throw new AssertionError("No Instances.");
    }

    public static Point along(@NonNull LineString lineString, @FloatRange(from = 0.0d) double d7, @NonNull @TurfConstants.TurfUnitCriteria String str) {
        return along(lineString.coordinates(), d7, str);
    }

    public static double area(@NonNull Feature feature) {
        if (feature.geometry() != null) {
            return area(feature.geometry());
        }
        return 0.0d;
    }

    public static double[] bbox(@NonNull Point point) {
        return bboxCalculator(TurfMeta.coordAll(point));
    }

    private static double[] bboxCalculator(List<Point> list) {
        double[] dArr = {Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY};
        for (Point point : list) {
            if (dArr[0] > point.longitude()) {
                dArr[0] = point.longitude();
            }
            if (dArr[1] > point.latitude()) {
                dArr[1] = point.latitude();
            }
            if (dArr[2] < point.longitude()) {
                dArr[2] = point.longitude();
            }
            if (dArr[3] < point.latitude()) {
                dArr[3] = point.latitude();
            }
        }
        return dArr;
    }

    public static Feature bboxPolygon(@NonNull BoundingBox boundingBox) {
        return bboxPolygon(boundingBox, (JsonObject) null, (String) null);
    }

    public static double bearing(@NonNull Point point, @NonNull Point point2) {
        double dDegreesToRadians = TurfConversion.degreesToRadians(point.longitude());
        double dDegreesToRadians2 = TurfConversion.degreesToRadians(point2.longitude());
        double dDegreesToRadians3 = TurfConversion.degreesToRadians(point.latitude());
        double dDegreesToRadians4 = TurfConversion.degreesToRadians(point2.latitude());
        double d7 = dDegreesToRadians2 - dDegreesToRadians;
        return TurfConversion.radiansToDegrees(Math.atan2(Math.sin(d7) * Math.cos(dDegreesToRadians4), (Math.cos(dDegreesToRadians3) * Math.sin(dDegreesToRadians4)) - ((Math.sin(dDegreesToRadians3) * Math.cos(dDegreesToRadians4)) * Math.cos(d7))));
    }

    private static double calculateArea(@NonNull Geometry geometry) {
        if (geometry instanceof Polygon) {
            return polygonArea(((Polygon) geometry).coordinates());
        }
        double dPolygonArea = 0.0d;
        if (geometry instanceof MultiPolygon) {
            List<List<List<Point>>> listCoordinates = ((MultiPolygon) geometry).coordinates();
            for (int i7 = 0; i7 < listCoordinates.size(); i7++) {
                dPolygonArea += polygonArea(listCoordinates.get(i7));
            }
        }
        return dPolygonArea;
    }

    public static Feature center(Feature feature, @Nullable JsonObject jsonObject, @Nullable String str) {
        return center(FeatureCollection.fromFeature(feature), jsonObject, str);
    }

    @NonNull
    public static Point destination(@NonNull Point point, @FloatRange(from = 0.0d) double d7, @FloatRange(from = GeoJsonConstants.MIN_LONGITUDE, to = GeoJsonConstants.MAX_LONGITUDE) double d8, @NonNull @TurfConstants.TurfUnitCriteria String str) {
        double dDegreesToRadians = TurfConversion.degreesToRadians(point.longitude());
        double dDegreesToRadians2 = TurfConversion.degreesToRadians(point.latitude());
        double dDegreesToRadians3 = TurfConversion.degreesToRadians(d8);
        double dLengthToRadians = TurfConversion.lengthToRadians(d7, str);
        double dAsin = Math.asin((Math.sin(dDegreesToRadians2) * Math.cos(dLengthToRadians)) + (Math.cos(dDegreesToRadians2) * Math.sin(dLengthToRadians) * Math.cos(dDegreesToRadians3)));
        return Point.fromLngLat(TurfConversion.radiansToDegrees(dDegreesToRadians + Math.atan2(Math.sin(dDegreesToRadians3) * Math.sin(dLengthToRadians) * Math.cos(dDegreesToRadians2), Math.cos(dLengthToRadians) - (Math.sin(dDegreesToRadians2) * Math.sin(dAsin)))), TurfConversion.radiansToDegrees(dAsin));
    }

    public static double distance(@NonNull Point point, @NonNull Point point2) {
        return distance(point, point2, "kilometers");
    }

    public static Polygon envelope(GeoJson geoJson) {
        return (Polygon) bboxPolygon(bbox(geoJson)).geometry();
    }

    public static double length(@NonNull LineString lineString, @NonNull @TurfConstants.TurfUnitCriteria String str) {
        return length(lineString.coordinates(), str);
    }

    public static Point midpoint(@NonNull Point point, @NonNull Point point2) {
        return destination(point, distance(point, point2, TurfConstants.UNIT_MILES) / 2.0d, bearing(point, point2), TurfConstants.UNIT_MILES);
    }

    private static double polygonArea(@NonNull List<List<Point>> list) {
        double dAbs = 0.0d;
        if (list.size() > 0) {
            dAbs = Math.abs(ringArea(list.get(0))) + 0.0d;
            for (int i7 = 1; i7 < list.size(); i7++) {
                dAbs -= Math.abs(ringArea(list.get(i7)));
            }
        }
        return dAbs;
    }

    private static double rad(double d7) {
        return (d7 * 3.141592653589793d) / 180.0d;
    }

    private static double ringArea(@NonNull List<Point> list) {
        int i7;
        int i8;
        int size = list.size();
        double dRad = 0.0d;
        if (size <= 2) {
            return 0.0d;
        }
        for (int i9 = 0; i9 < size; i9++) {
            int i10 = size - 2;
            if (i9 == i10) {
                i7 = size - 1;
                i8 = 0;
            } else {
                i10 = size - 1;
                if (i9 == i10) {
                    i8 = 1;
                    i7 = 0;
                } else {
                    i7 = i9 + 1;
                    i8 = i9 + 2;
                    i10 = i9;
                }
            }
            dRad += (rad(list.get(i8).longitude()) - rad(list.get(i10).longitude())) * Math.sin(rad(list.get(i7).latitude()));
        }
        double d7 = EARTH_RADIUS;
        return ((dRad * d7) * d7) / 2.0d;
    }

    public static BoundingBox square(@NonNull BoundingBox boundingBox) {
        if (distance(boundingBox.southwest(), Point.fromLngLat(boundingBox.east(), boundingBox.south())) >= distance(Point.fromLngLat(boundingBox.west(), boundingBox.south()), Point.fromLngLat(boundingBox.west(), boundingBox.north()))) {
            double dSouth = (boundingBox.south() + boundingBox.north()) / 2.0d;
            return BoundingBox.fromLngLats(boundingBox.west(), dSouth - ((boundingBox.east() - boundingBox.west()) / 2.0d), boundingBox.east(), ((boundingBox.east() - boundingBox.west()) / 2.0d) + dSouth);
        }
        double dWest = (boundingBox.west() + boundingBox.east()) / 2.0d;
        return BoundingBox.fromLngLats(dWest - ((boundingBox.north() - boundingBox.south()) / 2.0d), boundingBox.south(), dWest + ((boundingBox.north() - boundingBox.south()) / 2.0d), boundingBox.north());
    }

    public static Point along(@NonNull List<Point> list, @FloatRange(from = 0.0d) double d7, @NonNull @TurfConstants.TurfUnitCriteria String str) {
        int i7 = 0;
        double dDistance = 0.0d;
        while (i7 < list.size() && (d7 < dDistance || i7 != list.size() - 1)) {
            if (dDistance >= d7) {
                double d8 = d7 - dDistance;
                if (d8 == 0.0d) {
                    return list.get(i7);
                }
                return destination(list.get(i7), d8, bearing(list.get(i7), list.get(i7 - 1)) - 180.0d, str);
            }
            Point point = list.get(i7);
            i7++;
            dDistance += distance(point, list.get(i7), str);
        }
        return list.get(list.size() - 1);
    }

    public static double area(@NonNull FeatureCollection featureCollection) {
        List<Feature> listFeatures = featureCollection.features();
        double dArea = 0.0d;
        if (listFeatures != null) {
            Iterator<Feature> it = listFeatures.iterator();
            while (it.hasNext()) {
                dArea += area(it.next());
            }
        }
        return dArea;
    }

    public static Feature bboxPolygon(@NonNull BoundingBox boundingBox, @Nullable JsonObject jsonObject, @Nullable String str) {
        return Feature.fromGeometry(Polygon.fromLngLats((List<List<Point>>) Collections.singletonList(Arrays.asList(Point.fromLngLat(boundingBox.west(), boundingBox.south()), Point.fromLngLat(boundingBox.east(), boundingBox.south()), Point.fromLngLat(boundingBox.east(), boundingBox.north()), Point.fromLngLat(boundingBox.west(), boundingBox.north()), Point.fromLngLat(boundingBox.west(), boundingBox.south())))), jsonObject, str);
    }

    public static Feature center(Feature feature) {
        return center(FeatureCollection.fromFeature(feature), (JsonObject) null, (String) null);
    }

    public static double distance(@NonNull Point point, @NonNull Point point2, @NonNull @TurfConstants.TurfUnitCriteria String str) {
        double dPow = Math.pow(Math.sin(TurfConversion.degreesToRadians(point2.latitude() - point.latitude()) / 2.0d), 2.0d) + (Math.pow(Math.sin(TurfConversion.degreesToRadians(point2.longitude() - point.longitude()) / 2.0d), 2.0d) * Math.cos(TurfConversion.degreesToRadians(point.latitude())) * Math.cos(TurfConversion.degreesToRadians(point2.latitude())));
        return TurfConversion.radiansToLength(Math.atan2(Math.sqrt(dPow), Math.sqrt(1.0d - dPow)) * 2.0d, str);
    }

    public static double[] bbox(@NonNull LineString lineString) {
        return bboxCalculator(TurfMeta.coordAll(lineString));
    }

    public static Feature center(FeatureCollection featureCollection, @Nullable JsonObject jsonObject, @Nullable String str) {
        double[] dArrBbox = bbox(featureCollection);
        return Feature.fromGeometry(Point.fromLngLat((dArrBbox[0] + dArrBbox[2]) / 2.0d, (dArrBbox[1] + dArrBbox[3]) / 2.0d), jsonObject, str);
    }

    public static double length(@NonNull MultiLineString multiLineString, @NonNull @TurfConstants.TurfUnitCriteria String str) {
        Iterator<List<Point>> it = multiLineString.coordinates().iterator();
        double length = 0.0d;
        while (it.hasNext()) {
            length += length(it.next(), str);
        }
        return length;
    }

    public static double area(@NonNull Geometry geometry) {
        return calculateArea(geometry);
    }

    public static double[] bbox(@NonNull MultiPoint multiPoint) {
        return bboxCalculator(TurfMeta.coordAll(multiPoint));
    }

    public static double length(@NonNull Polygon polygon, @NonNull @TurfConstants.TurfUnitCriteria String str) {
        Iterator<List<Point>> it = polygon.coordinates().iterator();
        double length = 0.0d;
        while (it.hasNext()) {
            length += length(it.next(), str);
        }
        return length;
    }

    public static double[] bbox(@NonNull Polygon polygon) {
        return bboxCalculator(TurfMeta.coordAll(polygon, false));
    }

    public static Feature center(FeatureCollection featureCollection) {
        return center(featureCollection, (JsonObject) null, (String) null);
    }

    public static double length(@NonNull MultiPolygon multiPolygon, @NonNull @TurfConstants.TurfUnitCriteria String str) {
        Iterator<List<List<Point>>> it = multiPolygon.coordinates().iterator();
        double length = 0.0d;
        while (it.hasNext()) {
            Iterator<List<Point>> it2 = it.next().iterator();
            while (it2.hasNext()) {
                length += length(it2.next(), str);
            }
        }
        return length;
    }

    public static double[] bbox(@NonNull MultiLineString multiLineString) {
        return bboxCalculator(TurfMeta.coordAll(multiLineString));
    }

    public static Feature bboxPolygon(@NonNull double[] dArr) {
        return bboxPolygon(dArr, (JsonObject) null, (String) null);
    }

    public static double[] bbox(MultiPolygon multiPolygon) {
        return bboxCalculator(TurfMeta.coordAll(multiPolygon, false));
    }

    public static Feature bboxPolygon(@NonNull double[] dArr, @Nullable JsonObject jsonObject, @Nullable String str) {
        return Feature.fromGeometry(Polygon.fromLngLats((List<List<Point>>) Collections.singletonList(Arrays.asList(Point.fromLngLat(dArr[0], dArr[1]), Point.fromLngLat(dArr[2], dArr[1]), Point.fromLngLat(dArr[2], dArr[3]), Point.fromLngLat(dArr[0], dArr[3]), Point.fromLngLat(dArr[0], dArr[1])))), jsonObject, str);
    }

    public static double length(List<Point> list, String str) {
        Point point = list.get(0);
        double dDistance = 0.0d;
        int i7 = 1;
        while (i7 < list.size()) {
            Point point2 = list.get(i7);
            dDistance += distance(point, point2, str);
            i7++;
            point = point2;
        }
        return dDistance;
    }

    public static double[] bbox(GeoJson geoJson) {
        BoundingBox boundingBoxBbox = geoJson.bbox();
        if (boundingBoxBbox != null) {
            return new double[]{boundingBoxBbox.west(), boundingBoxBbox.south(), boundingBoxBbox.east(), boundingBoxBbox.north()};
        }
        if (geoJson instanceof Geometry) {
            return bbox((Geometry) geoJson);
        }
        if (geoJson instanceof FeatureCollection) {
            return bbox((FeatureCollection) geoJson);
        }
        if (geoJson instanceof Feature) {
            return bbox((Feature) geoJson);
        }
        throw new UnsupportedOperationException("bbox type not supported for GeoJson instance");
    }

    public static double[] bbox(FeatureCollection featureCollection) {
        return bboxCalculator(TurfMeta.coordAll(featureCollection, false));
    }

    public static double[] bbox(Feature feature) {
        return bboxCalculator(TurfMeta.coordAll(feature, false));
    }

    public static double[] bbox(Geometry geometry) {
        if (geometry instanceof Point) {
            return bbox((Point) geometry);
        }
        if (geometry instanceof MultiPoint) {
            return bbox((MultiPoint) geometry);
        }
        if (geometry instanceof LineString) {
            return bbox((LineString) geometry);
        }
        if (geometry instanceof MultiLineString) {
            return bbox((MultiLineString) geometry);
        }
        if (geometry instanceof Polygon) {
            return bbox((Polygon) geometry);
        }
        if (geometry instanceof MultiPolygon) {
            return bbox((MultiPolygon) geometry);
        }
        if (geometry instanceof GeometryCollection) {
            ArrayList arrayList = new ArrayList();
            Iterator<Geometry> it = ((GeometryCollection) geometry).geometries().iterator();
            while (it.hasNext()) {
                double[] dArrBbox = bbox(it.next());
                arrayList.add(Point.fromLngLat(dArrBbox[0], dArrBbox[1]));
                arrayList.add(Point.fromLngLat(dArrBbox[2], dArrBbox[1]));
                arrayList.add(Point.fromLngLat(dArrBbox[2], dArrBbox[3]));
                arrayList.add(Point.fromLngLat(dArrBbox[0], dArrBbox[3]));
            }
            return bbox(MultiPoint.fromLngLats(arrayList));
        }
        throw new RuntimeException("Unknown geometry class: " + geometry.getClass());
    }
}
