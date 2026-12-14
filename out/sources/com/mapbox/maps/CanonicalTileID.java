package com.mapbox.maps;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class CanonicalTileID implements Serializable {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int f45024x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final int f45025y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final byte f45026z;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public CanonicalTileID(byte b7, int i7, int i8) {
        this.f45026z = b7;
        this.f45024x = i7;
        this.f45025y = i8;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || CanonicalTileID.class != obj.getClass()) {
            return false;
        }
        CanonicalTileID canonicalTileID = (CanonicalTileID) obj;
        return this.f45026z == canonicalTileID.f45026z && this.f45024x == canonicalTileID.f45024x && this.f45025y == canonicalTileID.f45025y;
    }

    public int getX() {
        return this.f45024x;
    }

    public int getY() {
        return this.f45025y;
    }

    public byte getZ() {
        return this.f45026z;
    }

    public int hashCode() {
        return Objects.hash(Byte.valueOf(this.f45026z), Integer.valueOf(this.f45024x), Integer.valueOf(this.f45025y));
    }

    public String toString() {
        return "[z: " + RecordUtils.fieldToString(Byte.valueOf(this.f45026z)) + ", x: " + RecordUtils.fieldToString(Integer.valueOf(this.f45024x)) + ", y: " + RecordUtils.fieldToString(Integer.valueOf(this.f45025y)) + "]";
    }
}
