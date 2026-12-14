package com.mapbox.turf;

import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.JsonObject;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.FeatureCollection;
import com.mapbox.geojson.Geometry;
import com.mapbox.geojson.LineString;
import com.mapbox.geojson.MultiLineString;
import com.mapbox.geojson.MultiPoint;
import com.mapbox.geojson.MultiPolygon;
import com.mapbox.geojson.Point;
import com.mapbox.geojson.Polygon;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class TurfConversion {
    private static final Map<String, Double> FACTORS;

    static {
        HashMap map = new HashMap();
        FACTORS = map;
        map.put(TurfConstants.UNIT_MILES, Double.valueOf(3960.0d));
        map.put(TurfConstants.UNIT_NAUTICAL_MILES, Double.valueOf(3441.145d));
        map.put(TurfConstants.UNIT_DEGREES, Double.valueOf(57.2957795d));
        map.put(TurfConstants.UNIT_RADIANS, Double.valueOf(1.0d));
        map.put(TurfConstants.UNIT_INCHES, Double.valueOf(2.509056E8d));
        map.put(TurfConstants.UNIT_YARDS, Double.valueOf(6969600.0d));
        Double dValueOf = Double.valueOf(6373000.0d);
        map.put(TurfConstants.UNIT_METERS, dValueOf);
        Double dValueOf2 = Double.valueOf(6.373E8d);
        map.put(TurfConstants.UNIT_CENTIMETERS, dValueOf2);
        Double dValueOf3 = Double.valueOf(6373.0d);
        map.put("kilometers", dValueOf3);
        map.put(TurfConstants.UNIT_FEET, Double.valueOf(2.090879265E7d));
        map.put(TurfConstants.UNIT_CENTIMETRES, dValueOf2);
        map.put(TurfConstants.UNIT_METRES, dValueOf);
        map.put(TurfConstants.UNIT_KILOMETRES, dValueOf3);
    }

    private TurfConversion() {
    }

    public static FeatureCollection combine(@NonNull FeatureCollection featureCollection) {
        if (featureCollection.features() == null) {
            throw new TurfException("Your FeatureCollection is null.");
        }
        if (featureCollection.features().size() == 0) {
            throw new TurfException("Your FeatureCollection doesn't have any Feature objects in it.");
        }
        ArrayList arrayList = new ArrayList(0);
        ArrayList arrayList2 = new ArrayList(0);
        ArrayList arrayList3 = new ArrayList(0);
        Iterator<Feature> it = featureCollection.features().iterator();
        while (it.hasNext()) {
            Geometry geometry = it.next().geometry();
            boolean z6 = geometry instanceof Point;
            if (!z6 && !(geometry instanceof MultiPoint)) {
                boolean z7 = geometry instanceof LineString;
                if (!z7 && !(geometry instanceof MultiLineString)) {
                    boolean z8 = geometry instanceof Polygon;
                    if (z8 || (geometry instanceof MultiPolygon)) {
                        if (z8) {
                            arrayList3.add((Polygon) geometry);
                        } else {
                            arrayList3.addAll(((MultiPolygon) geometry).polygons());
                        }
                    }
                } else if (z7) {
                    arrayList2.add((LineString) geometry);
                } else {
                    arrayList2.addAll(((MultiLineString) geometry).lineStrings());
                }
            } else if (z6) {
                arrayList.add((Point) geometry);
            } else {
                arrayList.addAll(((MultiPoint) geometry).coordinates());
            }
        }
        ArrayList arrayList4 = new ArrayList(0);
        if (!arrayList.isEmpty()) {
            arrayList4.add(Feature.fromGeometry(MultiPoint.fromLngLats(arrayList)));
        }
        if (!arrayList2.isEmpty()) {
            arrayList4.add(Feature.fromGeometry(MultiLineString.fromLineStrings(arrayList2)));
        }
        if (!arrayList3.isEmpty()) {
            arrayList4.add(Feature.fromGeometry(MultiPolygon.fromPolygons(arrayList3)));
        }
        return arrayList4.isEmpty() ? featureCollection : FeatureCollection.fromFeatures(arrayList4);
    }

    public static double convertLength(@FloatRange(from = 0.0d) double d7, @NonNull @TurfConstants.TurfUnitCriteria String str) {
        return convertLength(d7, str, "kilometers");
    }

    @Nullable
    private static Feature coordsToLine(@NonNull List<List<Point>> list, @Nullable JsonObject jsonObject) {
        if (list.size() > 1) {
            return Feature.fromGeometry(MultiLineString.fromLngLats(list), jsonObject);
        }
        if (list.size() == 1) {
            return Feature.fromGeometry(LineString.fromLngLats(list.get(0)), jsonObject);
        }
        return null;
    }

    public static double degreesToRadians(double d7) {
        return ((d7 % 360.0d) * 3.141592653589793d) / 180.0d;
    }

    public static FeatureCollection explode(@NonNull FeatureCollection featureCollection) {
        ArrayList arrayList = new ArrayList();
        Iterator<Point> it = TurfMeta.coordAll(featureCollection, true).iterator();
        while (it.hasNext()) {
            arrayList.add(Feature.fromGeometry(it.next()));
        }
        return FeatureCollection.fromFeatures(arrayList);
    }

    public static double lengthToDegrees(double d7, @TurfConstants.TurfUnitCriteria String str) {
        return radiansToDegrees(lengthToRadians(d7, str));
    }

    public static double lengthToRadians(double d7) {
        return lengthToRadians(d7, "kilometers");
    }

    public static FeatureCollection multiPolygonToLine(@NonNull Feature feature) {
        return multiPolygonToLine(feature, null);
    }

    public static Feature polygonToLine(@NonNull Feature feature) {
        return polygonToLine(feature, (JsonObject) null);
    }

    public static double radiansToDegrees(double d7) {
        return ((d7 % 6.283185307179586d) * 180.0d) / 3.141592653589793d;
    }

    public static double radiansToLength(double d7) {
        return radiansToLength(d7, "kilometers");
    }

    public static double convertLength(@FloatRange(from = 0.0d) double d7, @NonNull @TurfConstants.TurfUnitCriteria String str, @Nullable @TurfConstants.TurfUnitCriteria String str2) {
        if (str2 == null) {
            str2 = "kilometers";
        }
        return radiansToLength(lengthToRadians(d7, str), str2);
    }

    public static double lengthToRadians(double d7, @NonNull @TurfConstants.TurfUnitCriteria String str) {
        return d7 / FACTORS.get(str).doubleValue();
    }

    public static FeatureCollection multiPolygonToLine(@NonNull Feature feature, @Nullable JsonObject jsonObject) {
        Geometry geometry = feature.geometry();
        if (!(geometry instanceof MultiPolygon)) {
            throw new TurfException("Feature's geometry must be MultiPolygon");
        }
        MultiPolygon multiPolygon = (MultiPolygon) geometry;
        if (jsonObject == null) {
            jsonObject = feature.type().equals("Feature") ? feature.properties() : new JsonObject();
        }
        return polygonToLine(multiPolygon, jsonObject);
    }

    public static Feature polygonToLine(@NonNull Feature feature, @Nullable JsonObject jsonObject) {
        Geometry geometry = feature.geometry();
        if (!(geometry instanceof Polygon)) {
            throw new TurfException("Feature's geometry must be Polygon");
        }
        Polygon polygon = (Polygon) geometry;
        if (jsonObject == null) {
            jsonObject = feature.type().equals("Feature") ? feature.properties() : new JsonObject();
        }
        return polygonToLine(polygon, jsonObject);
    }

    public static double radiansToLength(double d7, @NonNull @TurfConstants.TurfUnitCriteria String str) {
        return d7 * FACTORS.get(str).doubleValue();
    }

    public static FeatureCollection explode(@NonNull Feature feature) {
        ArrayList arrayList = new ArrayList();
        Iterator<Point> it = TurfMeta.coordAll(feature, true).iterator();
        while (it.hasNext()) {
            arrayList.add(Feature.fromGeometry(it.next()));
        }
        return FeatureCollection.fromFeatures(arrayList);
    }

    public static Feature polygonToLine(@NonNull Polygon polygon) {
        return polygonToLine(polygon, (JsonObject) null);
    }

    public static FeatureCollection polygonToLine(@NonNull MultiPolygon multiPolygon) {
        return polygonToLine(multiPolygon, (JsonObject) null);
    }

    public static Feature polygonToLine(@NonNull Polygon polygon, @Nullable JsonObject jsonObject) {
        return coordsToLine(polygon.coordinates(), jsonObject);
    }

    public static FeatureCollection polygonToLine(@NonNull MultiPolygon multiPolygon, @Nullable JsonObject jsonObject) {
        List<List<List<Point>>> listCoordinates = multiPolygon.coordinates();
        ArrayList arrayList = new ArrayList();
        Iterator<List<List<Point>>> it = listCoordinates.iterator();
        while (it.hasNext()) {
            arrayList.add(coordsToLine(it.next(), jsonObject));
        }
        return FeatureCollection.fromFeatures(arrayList);
    }
}
