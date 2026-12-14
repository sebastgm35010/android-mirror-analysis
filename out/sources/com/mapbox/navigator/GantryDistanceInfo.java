package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class GantryDistanceInfo implements Serializable {
    private final double distance;

    @NonNull
    private final Position position;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public GantryDistanceInfo(double d7, @NonNull Position position) {
        this.distance = d7;
        this.position = position;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        GantryDistanceInfo gantryDistanceInfo = (GantryDistanceInfo) obj;
        return Double.compare(this.distance, gantryDistanceInfo.distance) == 0 && Objects.equals(this.position, gantryDistanceInfo.position);
    }

    public double getDistance() {
        return this.distance;
    }

    @NonNull
    public Position getPosition() {
        return this.position;
    }

    public int hashCode() {
        return Objects.hash(Double.valueOf(this.distance), this.position);
    }

    public String toString() {
        return "[distance: " + RecordUtils.fieldToString(Double.valueOf(this.distance)) + ", position: " + RecordUtils.fieldToString(this.position) + "]";
    }
}
