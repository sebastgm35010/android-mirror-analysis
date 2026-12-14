package com.mapbox.geojson.shifter;

import com.mapbox.geojson.Point;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface CoordinateShifter {
    List<Double> shiftLonLat(double d7, double d8);

    List<Double> shiftLonLatAlt(double d7, double d8, double d9);

    List<Double> unshiftPoint(Point point);

    List<Double> unshiftPoint(List<Double> list);
}
