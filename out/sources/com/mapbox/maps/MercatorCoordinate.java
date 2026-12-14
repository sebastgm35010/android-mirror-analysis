package com.mapbox.maps;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class MercatorCoordinate implements Serializable {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final double f45029x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final double f45030y;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public MercatorCoordinate(double d7, double d8) {
        this.f45029x = d7;
        this.f45030y = d8;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || MercatorCoordinate.class != obj.getClass()) {
            return false;
        }
        MercatorCoordinate mercatorCoordinate = (MercatorCoordinate) obj;
        return Double.compare(this.f45029x, mercatorCoordinate.f45029x) == 0 && Double.compare(this.f45030y, mercatorCoordinate.f45030y) == 0;
    }

    public double getX() {
        return this.f45029x;
    }

    public double getY() {
        return this.f45030y;
    }

    public int hashCode() {
        return Objects.hash(Double.valueOf(this.f45029x), Double.valueOf(this.f45030y));
    }

    public String toString() {
        return "[x: " + RecordUtils.fieldToString(Double.valueOf(this.f45029x)) + ", y: " + RecordUtils.fieldToString(Double.valueOf(this.f45030y)) + "]";
    }
}
