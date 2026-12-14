package com.mapbox.navigator;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class RoadObjectEdgeLocation implements Serializable {
    private final double percentAlongBegin;
    private final double percentAlongEnd;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public RoadObjectEdgeLocation(double d7, double d8) {
        this.percentAlongBegin = d7;
        this.percentAlongEnd = d8;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RoadObjectEdgeLocation roadObjectEdgeLocation = (RoadObjectEdgeLocation) obj;
        return Double.compare(this.percentAlongBegin, roadObjectEdgeLocation.percentAlongBegin) == 0 && Double.compare(this.percentAlongEnd, roadObjectEdgeLocation.percentAlongEnd) == 0;
    }

    public double getPercentAlongBegin() {
        return this.percentAlongBegin;
    }

    public double getPercentAlongEnd() {
        return this.percentAlongEnd;
    }

    public int hashCode() {
        return Objects.hash(Double.valueOf(this.percentAlongBegin), Double.valueOf(this.percentAlongEnd));
    }

    public String toString() {
        return "[percentAlongBegin: " + RecordUtils.fieldToString(Double.valueOf(this.percentAlongBegin)) + ", percentAlongEnd: " + RecordUtils.fieldToString(Double.valueOf(this.percentAlongEnd)) + "]";
    }
}
