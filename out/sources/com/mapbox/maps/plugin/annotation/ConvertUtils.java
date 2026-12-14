package com.mapbox.maps.plugin.annotation;

import com.google.gson.JsonArray;
import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.geojson.Point;
import com.mapbox.maps.MercatorCoordinate;
import com.mapbox.maps.Projection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.easyconn.carman.common.stats.EasyDriveProp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\u00020\u000b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\rJ\u0016\u0010\u000e\u001a\u00020\u000b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\rJ\u001e\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000bJ\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b¨\u0006\u0016"}, d2 = {"Lcom/mapbox/maps/plugin/annotation/ConvertUtils;", "", "()V", "calculateMercatorCoordinateShift", "Lcom/mapbox/maps/MercatorCoordinate;", "startPoint", "Lcom/mapbox/geojson/Point;", "endPoint", "zoomLevel", "", "convertDoubleArray", "Lcom/google/gson/JsonArray;", EasyDriveProp.VALUE, "", "convertStringArray", "shiftPointWithMercatorCoordinate", TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, "shiftMercatorCoordinate", "toDoubleArray", "jsonArray", "toStringArray", "", "plugin-annotation_publicRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ConvertUtils {

    @NotNull
    public static final ConvertUtils INSTANCE = new ConvertUtils();

    private ConvertUtils() {
    }

    @NotNull
    public final MercatorCoordinate calculateMercatorCoordinateShift(@NotNull Point startPoint, @NotNull Point endPoint, double zoomLevel) {
        Intrinsics.j(startPoint, "startPoint");
        Intrinsics.j(endPoint, "endPoint");
        MercatorCoordinate mercatorCoordinateProject = Projection.project(startPoint, zoomLevel);
        MercatorCoordinate mercatorCoordinateProject2 = Projection.project(endPoint, zoomLevel);
        return new MercatorCoordinate(mercatorCoordinateProject2.getX() - mercatorCoordinateProject.getX(), mercatorCoordinateProject2.getY() - mercatorCoordinateProject.getY());
    }

    @NotNull
    public final JsonArray convertDoubleArray(@Nullable List<? extends Object> value) {
        JsonArray jsonArray = new JsonArray();
        if (value != null) {
            Iterator<? extends Object> it = value.iterator();
            while (it.hasNext()) {
                jsonArray.add(Double.valueOf(Double.parseDouble(it.next().toString())));
            }
        }
        return jsonArray;
    }

    @NotNull
    public final JsonArray convertStringArray(@Nullable List<? extends Object> value) {
        JsonArray jsonArray = new JsonArray();
        if (value != null) {
            Iterator<? extends Object> it = value.iterator();
            while (it.hasNext()) {
                jsonArray.add(it.next().toString());
            }
        }
        return jsonArray;
    }

    @NotNull
    public final Point shiftPointWithMercatorCoordinate(@NotNull Point point, @NotNull MercatorCoordinate shiftMercatorCoordinate, double zoomLevel) {
        Intrinsics.j(point, "point");
        Intrinsics.j(shiftMercatorCoordinate, "shiftMercatorCoordinate");
        MercatorCoordinate mercatorCoordinateProject = Projection.project(point, zoomLevel);
        Point pointUnproject = Projection.unproject(new MercatorCoordinate(mercatorCoordinateProject.getX() + shiftMercatorCoordinate.getX(), mercatorCoordinateProject.getY() + shiftMercatorCoordinate.getY()), zoomLevel);
        Intrinsics.i(pointUnproject, "unproject(shiftedMercatorCoordinate, zoomLevel)");
        return pointUnproject;
    }

    @NotNull
    public final List<Double> toDoubleArray(@Nullable JsonArray jsonArray) {
        int size;
        ArrayList arrayList = new ArrayList();
        if (jsonArray != null && (size = jsonArray.size()) > 0) {
            int i7 = 0;
            while (true) {
                int i8 = i7 + 1;
                arrayList.set(i7, Double.valueOf(jsonArray.get(i7).getAsDouble()));
                if (i8 >= size) {
                    break;
                }
                i7 = i8;
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<String> toStringArray(@Nullable JsonArray jsonArray) {
        int size;
        ArrayList arrayList = new ArrayList();
        if (jsonArray != null && (size = jsonArray.size()) > 0) {
            int i7 = 0;
            while (true) {
                int i8 = i7 + 1;
                String asString = jsonArray.get(i7).getAsString();
                Intrinsics.i(asString, "jsonArray[i].asString");
                arrayList.set(i7, asString);
                if (i8 >= size) {
                    break;
                }
                i7 = i8;
            }
        }
        return arrayList;
    }
}
