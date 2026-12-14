package com.mapbox.navigator.match.openlr;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.navigator.MapboxNavigationNativeInitializerImpl;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class PointAlongLineLocationReference implements Serializable {

    @NonNull
    private final Orientation orientation;

    @NonNull
    private final List<LocationReferencePoint> points;
    private final double positiveOffset;

    @NonNull
    private final SideOfRoad sideOfRoad;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public PointAlongLineLocationReference(@NonNull List<LocationReferencePoint> list, double d7, @NonNull Orientation orientation, @NonNull SideOfRoad sideOfRoad) {
        this.points = list;
        this.positiveOffset = d7;
        this.orientation = orientation;
        this.sideOfRoad = sideOfRoad;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PointAlongLineLocationReference pointAlongLineLocationReference = (PointAlongLineLocationReference) obj;
        return Objects.equals(this.points, pointAlongLineLocationReference.points) && Double.compare(this.positiveOffset, pointAlongLineLocationReference.positiveOffset) == 0 && Objects.equals(this.orientation, pointAlongLineLocationReference.orientation) && Objects.equals(this.sideOfRoad, pointAlongLineLocationReference.sideOfRoad);
    }

    @NonNull
    public Orientation getOrientation() {
        return this.orientation;
    }

    @NonNull
    public List<LocationReferencePoint> getPoints() {
        return this.points;
    }

    public double getPositiveOffset() {
        return this.positiveOffset;
    }

    @NonNull
    public SideOfRoad getSideOfRoad() {
        return this.sideOfRoad;
    }

    public int hashCode() {
        return Objects.hash(this.points, Double.valueOf(this.positiveOffset), this.orientation, this.sideOfRoad);
    }

    public String toString() {
        return "[points: " + RecordUtils.fieldToString(this.points) + ", positiveOffset: " + RecordUtils.fieldToString(Double.valueOf(this.positiveOffset)) + ", orientation: " + RecordUtils.fieldToString(this.orientation) + ", sideOfRoad: " + RecordUtils.fieldToString(this.sideOfRoad) + "]";
    }
}
