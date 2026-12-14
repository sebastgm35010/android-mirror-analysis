package com.mapbox.turf;

import androidx.annotation.NonNull;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.FeatureCollection;
import com.mapbox.geojson.Geometry;
import com.mapbox.geojson.GeometryCollection;
import com.mapbox.geojson.LineString;
import com.mapbox.geojson.MultiLineString;
import com.mapbox.geojson.MultiPoint;
import com.mapbox.geojson.MultiPolygon;
import com.mapbox.geojson.Point;
import com.mapbox.geojson.Polygon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class TurfMeta {
    private TurfMeta() {
    }

    @NonNull
    private static List<Point> addCoordAll(@NonNull List<Point> list, @NonNull Feature feature, @NonNull boolean z6) {
        return coordAllFromSingleGeometry(list, feature.geometry(), z6);
    }

    @NonNull
    public static List<Point> coordAll(@NonNull Point point) {
        return coordAll(new ArrayList(), point);
    }

    @NonNull
    private static List<Point> coordAllFromSingleGeometry(@NonNull List<Point> list, @NonNull Geometry geometry, @NonNull boolean z6) {
        if (geometry instanceof Point) {
            list.add((Point) geometry);
        } else if (geometry instanceof MultiPoint) {
            list.addAll(((MultiPoint) geometry).coordinates());
        } else if (geometry instanceof LineString) {
            list.addAll(((LineString) geometry).coordinates());
        } else if (geometry instanceof MultiLineString) {
            coordAll(list, (MultiLineString) geometry);
        } else if (geometry instanceof Polygon) {
            coordAll(list, (Polygon) geometry, z6);
        } else if (geometry instanceof MultiPolygon) {
            coordAll(list, (MultiPolygon) geometry, z6);
        } else if (geometry instanceof GeometryCollection) {
            Iterator<Geometry> it = ((GeometryCollection) geometry).geometries().iterator();
            while (it.hasNext()) {
                coordAllFromSingleGeometry(list, it.next(), z6);
            }
        }
        return list;
    }

    public static Point getCoord(Feature feature) {
        if (feature.geometry() instanceof Point) {
            return (Point) feature.geometry();
        }
        throw new TurfException("A Feature with a Point geometry is required.");
    }

    @NonNull
    private static List<Point> coordAll(@NonNull List<Point> list, @NonNull Point point) {
        list.add(point);
        return list;
    }

    @NonNull
    public static List<Point> coordAll(@NonNull MultiPoint multiPoint) {
        return coordAll(new ArrayList(), multiPoint);
    }

    @NonNull
    private static List<Point> coordAll(@NonNull List<Point> list, @NonNull MultiPoint multiPoint) {
        list.addAll(multiPoint.coordinates());
        return list;
    }

    @NonNull
    public static List<Point> coordAll(@NonNull LineString lineString) {
        return coordAll(new ArrayList(), lineString);
    }

    @NonNull
    private static List<Point> coordAll(@NonNull List<Point> list, @NonNull LineString lineString) {
        list.addAll(lineString.coordinates());
        return list;
    }

    @NonNull
    public static List<Point> coordAll(@NonNull Polygon polygon, @NonNull boolean z6) {
        return coordAll(new ArrayList(), polygon, z6);
    }

    @NonNull
    private static List<Point> coordAll(@NonNull List<Point> list, @NonNull Polygon polygon, @NonNull boolean z6) {
        for (int i7 = 0; i7 < polygon.coordinates().size(); i7++) {
            for (int i8 = 0; i8 < polygon.coordinates().get(i7).size() - (z6 ? 1 : 0); i8++) {
                list.add(polygon.coordinates().get(i7).get(i8));
            }
        }
        return list;
    }

    @NonNull
    public static List<Point> coordAll(@NonNull MultiLineString multiLineString) {
        return coordAll(new ArrayList(), multiLineString);
    }

    @NonNull
    private static List<Point> coordAll(@NonNull List<Point> list, @NonNull MultiLineString multiLineString) {
        for (int i7 = 0; i7 < multiLineString.coordinates().size(); i7++) {
            list.addAll(multiLineString.coordinates().get(i7));
        }
        return list;
    }

    @NonNull
    public static List<Point> coordAll(@NonNull MultiPolygon multiPolygon, @NonNull boolean z6) {
        return coordAll(new ArrayList(), multiPolygon, z6);
    }

    @NonNull
    private static List<Point> coordAll(@NonNull List<Point> list, @NonNull MultiPolygon multiPolygon, @NonNull boolean z6) {
        for (int i7 = 0; i7 < multiPolygon.coordinates().size(); i7++) {
            for (int i8 = 0; i8 < multiPolygon.coordinates().get(i7).size(); i8++) {
                for (int i9 = 0; i9 < multiPolygon.coordinates().get(i7).get(i8).size() - (z6 ? 1 : 0); i9++) {
                    list.add(multiPolygon.coordinates().get(i7).get(i8).get(i9));
                }
            }
        }
        return list;
    }

    @NonNull
    public static List<Point> coordAll(@NonNull Feature feature, @NonNull boolean z6) {
        return addCoordAll(new ArrayList(), feature, z6);
    }

    @NonNull
    public static List<Point> coordAll(@NonNull FeatureCollection featureCollection, @NonNull boolean z6) {
        ArrayList arrayList = new ArrayList();
        Iterator<Feature> it = featureCollection.features().iterator();
        while (it.hasNext()) {
            addCoordAll(arrayList, it.next(), z6);
        }
        return arrayList;
    }
}
