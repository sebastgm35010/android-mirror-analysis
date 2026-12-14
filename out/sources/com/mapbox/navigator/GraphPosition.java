package com.mapbox.navigator;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class GraphPosition implements Serializable {
    private final long edgeId;
    private final double percentAlong;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public GraphPosition(long j7, double d7) {
        this.edgeId = j7;
        this.percentAlong = d7;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        GraphPosition graphPosition = (GraphPosition) obj;
        return this.edgeId == graphPosition.edgeId && Double.compare(this.percentAlong, graphPosition.percentAlong) == 0;
    }

    public long getEdgeId() {
        return this.edgeId;
    }

    public double getPercentAlong() {
        return this.percentAlong;
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.edgeId), Double.valueOf(this.percentAlong));
    }

    public String toString() {
        return "[edgeId: " + RecordUtils.fieldToString(Long.valueOf(this.edgeId)) + ", percentAlong: " + RecordUtils.fieldToString(Double.valueOf(this.percentAlong)) + "]";
    }
}
