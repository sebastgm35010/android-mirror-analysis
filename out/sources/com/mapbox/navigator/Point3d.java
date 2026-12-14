package com.mapbox.navigator;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class Point3d implements Serializable {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final float f45520x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final float f45521y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final float f45522z;

    static {
        BaseMapboxInitializer.init(MapboxNavigationNativeInitializerImpl.class);
    }

    public Point3d(float f7, float f8, float f9) {
        this.f45520x = f7;
        this.f45521y = f8;
        this.f45522z = f9;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Point3d point3d = (Point3d) obj;
        return Double.compare((double) this.f45520x, (double) point3d.f45520x) == 0 && Double.compare((double) this.f45521y, (double) point3d.f45521y) == 0 && Double.compare((double) this.f45522z, (double) point3d.f45522z) == 0;
    }

    public float getX() {
        return this.f45520x;
    }

    public float getY() {
        return this.f45521y;
    }

    public float getZ() {
        return this.f45522z;
    }

    public int hashCode() {
        return Objects.hash(Float.valueOf(this.f45520x), Float.valueOf(this.f45521y), Float.valueOf(this.f45522z));
    }

    public String toString() {
        return "[x: " + RecordUtils.fieldToString(Float.valueOf(this.f45520x)) + ", y: " + RecordUtils.fieldToString(Float.valueOf(this.f45521y)) + ", z: " + RecordUtils.fieldToString(Float.valueOf(this.f45522z)) + "]";
    }
}
