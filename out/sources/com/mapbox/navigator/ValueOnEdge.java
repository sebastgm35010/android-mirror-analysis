package com.mapbox.navigator;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class ValueOnEdge implements Serializable {
    private final double percentAlong;
    private final float shapeIndex;
    private final double value;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public ValueOnEdge(float f7, double d7, double d8) {
        this.shapeIndex = f7;
        this.percentAlong = d7;
        this.value = d8;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ValueOnEdge valueOnEdge = (ValueOnEdge) obj;
        return Double.compare((double) this.shapeIndex, (double) valueOnEdge.shapeIndex) == 0 && Double.compare(this.percentAlong, valueOnEdge.percentAlong) == 0 && Double.compare(this.value, valueOnEdge.value) == 0;
    }

    public double getPercentAlong() {
        return this.percentAlong;
    }

    public float getShapeIndex() {
        return this.shapeIndex;
    }

    public double getValue() {
        return this.value;
    }

    public int hashCode() {
        return Objects.hash(Float.valueOf(this.shapeIndex), Double.valueOf(this.percentAlong), Double.valueOf(this.value));
    }

    public String toString() {
        return "[shapeIndex: " + RecordUtils.fieldToString(Float.valueOf(this.shapeIndex)) + ", percentAlong: " + RecordUtils.fieldToString(Double.valueOf(this.percentAlong)) + ", value: " + RecordUtils.fieldToString(Double.valueOf(this.value)) + "]";
    }
}
