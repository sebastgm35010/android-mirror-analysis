package com.mapbox.maps;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.geojson.Point;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public class CoordinateBounds implements Serializable {
    private final boolean infiniteBounds;

    @NonNull
    private final Point northeast;

    @NonNull
    private final Point southwest;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public CoordinateBounds(@NonNull Point point, @NonNull Point point2, boolean z6) {
        this.southwest = point;
        this.northeast = point2;
        this.infiniteBounds = z6;
    }

    @NonNull
    public static native CoordinateBounds hull(@NonNull Point point, @NonNull Point point2);

    @NonNull
    public static native CoordinateBounds singleton(@NonNull Point point);

    @NonNull
    public static native CoordinateBounds world();

    @NonNull
    public native Point center();

    @NonNull
    public native Point constrain(@NonNull Point point);

    public native boolean contains(@NonNull Point point, boolean z6);

    public native boolean contains(@NonNull CoordinateBounds coordinateBounds, boolean z6);

    public native boolean containsLatitude(double d7);

    public native boolean containsLongitude(double d7);

    public native boolean crossesAntimeridian();

    public native double east();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CoordinateBounds coordinateBounds = (CoordinateBounds) obj;
        return Objects.equals(this.southwest, coordinateBounds.southwest) && Objects.equals(this.northeast, coordinateBounds.northeast) && this.infiniteBounds == coordinateBounds.infiniteBounds;
    }

    @NonNull
    public native CoordinateBounds extend(@NonNull Point point);

    @NonNull
    public native CoordinateBounds extend(@NonNull CoordinateBounds coordinateBounds);

    public boolean getInfiniteBounds() {
        return this.infiniteBounds;
    }

    @NonNull
    public Point getNortheast() {
        return this.northeast;
    }

    @NonNull
    public Point getSouthwest() {
        return this.southwest;
    }

    public int hashCode() {
        return Objects.hash(this.southwest, this.northeast, Boolean.valueOf(this.infiniteBounds));
    }

    public native boolean intersects(@NonNull CoordinateBounds coordinateBounds, boolean z6);

    public native boolean isBounded();

    public native boolean isEmpty();

    public native boolean isValid();

    public native double latitudeSpan();

    public native double longitudeSpan();

    public native double north();

    @NonNull
    public native Point northwest();

    public native double south();

    @NonNull
    public native Point southeast();

    public String toString() {
        return "[southwest: " + RecordUtils.fieldToString(this.southwest) + ", northeast: " + RecordUtils.fieldToString(this.northeast) + ", infiniteBounds: " + RecordUtils.fieldToString(Boolean.valueOf(this.infiniteBounds)) + "]";
    }

    public native double west();

    public CoordinateBounds(@NonNull Point point, @NonNull Point point2) {
        this.southwest = point;
        this.northeast = point2;
        this.infiniteBounds = false;
    }
}
