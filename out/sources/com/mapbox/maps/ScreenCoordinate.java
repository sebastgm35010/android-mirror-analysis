package com.mapbox.maps;

import com.mapbox.bindgen.RecordUtils;
import com.mapbox.common.BaseMapboxInitializer;
import com.mapbox.maps.loader.MapboxMapsInitializerImpl;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class ScreenCoordinate implements Serializable {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final double f45032x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final double f45033y;

    static {
        BaseMapboxInitializer.init(MapboxMapsInitializerImpl.class);
    }

    public ScreenCoordinate(double d7, double d8) {
        this.f45032x = d7;
        this.f45033y = d8;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ScreenCoordinate.class != obj.getClass()) {
            return false;
        }
        ScreenCoordinate screenCoordinate = (ScreenCoordinate) obj;
        return Double.compare(this.f45032x, screenCoordinate.f45032x) == 0 && Double.compare(this.f45033y, screenCoordinate.f45033y) == 0;
    }

    public double getX() {
        return this.f45032x;
    }

    public double getY() {
        return this.f45033y;
    }

    public int hashCode() {
        return Objects.hash(Double.valueOf(this.f45032x), Double.valueOf(this.f45033y));
    }

    public String toString() {
        return "[x: " + RecordUtils.fieldToString(Double.valueOf(this.f45032x)) + ", y: " + RecordUtils.fieldToString(Double.valueOf(this.f45033y)) + "]";
    }
}
