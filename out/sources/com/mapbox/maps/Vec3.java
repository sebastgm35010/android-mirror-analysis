package com.mapbox.maps;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class Vec3 implements Serializable {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final double f45034x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final double f45035y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final double f45036z;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public Vec3(double d7, double d8, double d9) {
        this.f45034x = d7;
        this.f45035y = d8;
        this.f45036z = d9;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Vec3.class != obj.getClass()) {
            return false;
        }
        Vec3 vec3 = (Vec3) obj;
        return Double.compare(this.f45034x, vec3.f45034x) == 0 && Double.compare(this.f45035y, vec3.f45035y) == 0 && Double.compare(this.f45036z, vec3.f45036z) == 0;
    }

    public double getX() {
        return this.f45034x;
    }

    public double getY() {
        return this.f45035y;
    }

    public double getZ() {
        return this.f45036z;
    }

    public int hashCode() {
        return Objects.hash(Double.valueOf(this.f45034x), Double.valueOf(this.f45035y), Double.valueOf(this.f45036z));
    }

    public String toString() {
        return "[x: " + RecordUtils.fieldToString(Double.valueOf(this.f45034x)) + ", y: " + RecordUtils.fieldToString(Double.valueOf(this.f45035y)) + ", z: " + RecordUtils.fieldToString(Double.valueOf(this.f45036z)) + "]";
    }
}
