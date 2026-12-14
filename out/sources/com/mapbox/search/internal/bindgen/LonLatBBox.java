package com.mapbox.search.internal.bindgen;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.geojson.Point;
import com.mapbox.search.core.MapboxSearchCoreInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
public class LonLatBBox implements Serializable {

    @NonNull
    private final Point max;

    @NonNull
    private final Point min;

    static {
        BaseMapboxInitializer.init(MapboxSearchCoreInitializerImpl.class);
    }

    public LonLatBBox(@NonNull Point point, @NonNull Point point2) {
        this.min = point;
        this.max = point2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        LonLatBBox lonLatBBox = (LonLatBBox) obj;
        return Objects.equals(this.min, lonLatBBox.min) && Objects.equals(this.max, lonLatBBox.max);
    }

    @NonNull
    public Point getMax() {
        return this.max;
    }

    @NonNull
    public Point getMin() {
        return this.min;
    }

    public int hashCode() {
        return Objects.hash(this.min, this.max);
    }

    public String toString() {
        return "[min: " + RecordUtils.fieldToString(this.min) + ", max: " + RecordUtils.fieldToString(this.max) + "]";
    }
}
