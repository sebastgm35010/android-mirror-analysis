package com.mapbox.maps;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class Vec4 implements Serializable {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final double f45037w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final double f45038x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final double f45039y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final double f45040z;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public Vec4(double d7, double d8, double d9, double d10) {
        this.f45038x = d7;
        this.f45039y = d8;
        this.f45040z = d9;
        this.f45037w = d10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Vec4.class != obj.getClass()) {
            return false;
        }
        Vec4 vec4 = (Vec4) obj;
        return Double.compare(this.f45038x, vec4.f45038x) == 0 && Double.compare(this.f45039y, vec4.f45039y) == 0 && Double.compare(this.f45040z, vec4.f45040z) == 0 && Double.compare(this.f45037w, vec4.f45037w) == 0;
    }

    public double getW() {
        return this.f45037w;
    }

    public double getX() {
        return this.f45038x;
    }

    public double getY() {
        return this.f45039y;
    }

    public double getZ() {
        return this.f45040z;
    }

    public int hashCode() {
        return Objects.hash(Double.valueOf(this.f45038x), Double.valueOf(this.f45039y), Double.valueOf(this.f45040z), Double.valueOf(this.f45037w));
    }

    public String toString() {
        return "[x: " + RecordUtils.fieldToString(Double.valueOf(this.f45038x)) + ", y: " + RecordUtils.fieldToString(Double.valueOf(this.f45039y)) + ", z: " + RecordUtils.fieldToString(Double.valueOf(this.f45040z)) + ", w: " + RecordUtils.fieldToString(Double.valueOf(this.f45037w)) + "]";
    }
}
