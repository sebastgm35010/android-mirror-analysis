package com.mapbox.turf;

import com.mapbox.geojson.Feature;
import com.mapbox.geojson.FeatureCollection;
import com.mapbox.geojson.MultiPolygon;
import com.mapbox.geojson.Point;
import com.mapbox.geojson.Polygon;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class TurfJoins {
    private TurfJoins() {
    }

    private static boolean inRing(Point point, List<Point> list) {
        int size = list.size() - 1;
        boolean z6 = false;
        for (int i7 = 0; i7 < list.size(); i7++) {
            double dLongitude = list.get(i7).longitude();
            double dLatitude = list.get(i7).latitude();
            double dLongitude2 = list.get(size).longitude();
            double dLatitude2 = list.get(size).latitude();
            if ((dLatitude > point.latitude()) != (dLatitude2 > point.latitude()) && point.longitude() < (((dLongitude2 - dLongitude) * (point.latitude() - dLatitude)) / (dLatitude2 - dLatitude)) + dLongitude) {
                z6 = !z6;
            }
            size = i7;
        }
        return z6;
    }

    public static boolean inside(Point point, Polygon polygon) {
        List<List<Point>> listCoordinates = polygon.coordinates();
        ArrayList arrayList = new ArrayList();
        arrayList.add(listCoordinates);
        return inside(point, MultiPolygon.fromLngLats(arrayList));
    }

    public static FeatureCollection pointsWithinPolygon(FeatureCollection featureCollection, FeatureCollection featureCollection2) {
        ArrayList arrayList = new ArrayList();
        for (int i7 = 0; i7 < featureCollection2.features().size(); i7++) {
            for (int i8 = 0; i8 < featureCollection.features().size(); i8++) {
                Point point = (Point) featureCollection.features().get(i8).geometry();
                if (inside(point, (Polygon) featureCollection2.features().get(i7).geometry())) {
                    arrayList.add(Feature.fromGeometry(point));
                }
            }
        }
        return FeatureCollection.fromFeatures(arrayList);
    }

    public static boolean inside(Point point, MultiPolygon multiPolygon) {
        List<List<List<Point>>> listCoordinates = multiPolygon.coordinates();
        boolean z6 = false;
        for (int i7 = 0; i7 < listCoordinates.size() && !z6; i7++) {
            if (inRing(point, listCoordinates.get(i7).get(0))) {
                boolean z7 = false;
                for (int i8 = 1; i8 < listCoordinates.get(i7).size() && !z7; i8++) {
                    if (inRing(point, listCoordinates.get(i7).get(i8))) {
                        z7 = true;
                    }
                }
                if (!z7) {
                    z6 = true;
                }
            }
        }
        return z6;
    }
}
