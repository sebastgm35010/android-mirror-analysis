package com.mapbox.maps;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class EdgeInsets implements Serializable {
    private final double bottom;
    private final double left;
    private final double right;

    /* JADX INFO: renamed from: top, reason: collision with root package name */
    private final double f45027top;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public EdgeInsets(double d7, double d8, double d9, double d10) {
        this.f45027top = d7;
        this.left = d8;
        this.bottom = d9;
        this.right = d10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || EdgeInsets.class != obj.getClass()) {
            return false;
        }
        EdgeInsets edgeInsets = (EdgeInsets) obj;
        return Double.compare(this.f45027top, edgeInsets.f45027top) == 0 && Double.compare(this.left, edgeInsets.left) == 0 && Double.compare(this.bottom, edgeInsets.bottom) == 0 && Double.compare(this.right, edgeInsets.right) == 0;
    }

    public double getBottom() {
        return this.bottom;
    }

    public double getLeft() {
        return this.left;
    }

    public double getRight() {
        return this.right;
    }

    public double getTop() {
        return this.f45027top;
    }

    public int hashCode() {
        return Objects.hash(Double.valueOf(this.f45027top), Double.valueOf(this.left), Double.valueOf(this.bottom), Double.valueOf(this.right));
    }

    public String toString() {
        return "[top: " + RecordUtils.fieldToString(Double.valueOf(this.f45027top)) + ", left: " + RecordUtils.fieldToString(Double.valueOf(this.left)) + ", bottom: " + RecordUtils.fieldToString(Double.valueOf(this.bottom)) + ", right: " + RecordUtils.fieldToString(Double.valueOf(this.right)) + "]";
    }
}
