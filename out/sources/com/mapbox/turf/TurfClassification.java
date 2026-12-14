package com.mapbox.turf;

import androidx.annotation.NonNull;
import com.mapbox.geojson.Point;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class TurfClassification {
    private TurfClassification() {
    }

    @NonNull
    public static Point nearestPoint(@NonNull Point point, @NonNull List<Point> list) {
        if (list.isEmpty()) {
            return point;
        }
        Point point2 = list.get(0);
        double d7 = Double.POSITIVE_INFINITY;
        for (Point point3 : list) {
            double dDistance = TurfMeasurement.distance(point, point3);
            if (dDistance < d7) {
                point2 = point3;
                d7 = dDistance;
            }
        }
        return point2;
    }
}
