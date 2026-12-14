package com.mapbox.maps;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class ProjectedMeters implements Serializable {
    private final double easting;
    private final double northing;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public ProjectedMeters(double d7, double d8) {
        this.northing = d7;
        this.easting = d8;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ProjectedMeters.class != obj.getClass()) {
            return false;
        }
        ProjectedMeters projectedMeters = (ProjectedMeters) obj;
        return Double.compare(this.northing, projectedMeters.northing) == 0 && Double.compare(this.easting, projectedMeters.easting) == 0;
    }

    public double getEasting() {
        return this.easting;
    }

    public double getNorthing() {
        return this.northing;
    }

    public int hashCode() {
        return Objects.hash(Double.valueOf(this.northing), Double.valueOf(this.easting));
    }

    public String toString() {
        return "[northing: " + RecordUtils.fieldToString(Double.valueOf(this.northing)) + ", easting: " + RecordUtils.fieldToString(Double.valueOf(this.easting)) + "]";
    }
}
