package com.mapbox.navigator;

import androidx.annotation.NonNull;
import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class GraphPath implements Serializable {

    @NonNull
    private final List<Long> edges;
    private final double length;
    private final double percentAlongBegin;
    private final double percentAlongEnd;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public GraphPath(@NonNull List<Long> list, double d7, double d8, double d9) {
        this.edges = list;
        this.percentAlongBegin = d7;
        this.percentAlongEnd = d8;
        this.length = d9;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        GraphPath graphPath = (GraphPath) obj;
        return Objects.equals(this.edges, graphPath.edges) && Double.compare(this.percentAlongBegin, graphPath.percentAlongBegin) == 0 && Double.compare(this.percentAlongEnd, graphPath.percentAlongEnd) == 0 && Double.compare(this.length, graphPath.length) == 0;
    }

    @NonNull
    public List<Long> getEdges() {
        return this.edges;
    }

    public double getLength() {
        return this.length;
    }

    public double getPercentAlongBegin() {
        return this.percentAlongBegin;
    }

    public double getPercentAlongEnd() {
        return this.percentAlongEnd;
    }

    public int hashCode() {
        return Objects.hash(this.edges, Double.valueOf(this.percentAlongBegin), Double.valueOf(this.percentAlongEnd), Double.valueOf(this.length));
    }

    public String toString() {
        return "[edges: " + RecordUtils.fieldToString(this.edges) + ", percentAlongBegin: " + RecordUtils.fieldToString(Double.valueOf(this.percentAlongBegin)) + ", percentAlongEnd: " + RecordUtils.fieldToString(Double.valueOf(this.percentAlongEnd)) + ", length: " + RecordUtils.fieldToString(Double.valueOf(this.length)) + "]";
    }
}
