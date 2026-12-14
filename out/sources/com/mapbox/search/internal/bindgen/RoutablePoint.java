package com.mapbox.search.internal.bindgen;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.geojson.Point;
import com.mapbox.search.core.MapboxSearchCoreInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
public class RoutablePoint implements Serializable {

    @NonNull
    private final String name;

    @NonNull
    private final Point point;

    static {
        BaseMapboxInitializer.init(MapboxSearchCoreInitializerImpl.class);
    }

    public RoutablePoint(@NonNull Point point, @NonNull String str) {
        this.point = point;
        this.name = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RoutablePoint routablePoint = (RoutablePoint) obj;
        return Objects.equals(this.point, routablePoint.point) && Objects.equals(this.name, routablePoint.name);
    }

    @NonNull
    public String getName() {
        return this.name;
    }

    @NonNull
    public Point getPoint() {
        return this.point;
    }

    public int hashCode() {
        return Objects.hash(this.point, this.name);
    }

    public String toString() {
        return "[point: " + RecordUtils.fieldToString(this.point) + ", name: " + RecordUtils.fieldToString(this.name) + "]";
    }
}
