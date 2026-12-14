package com.carbit.group.geohash;

import androidx.annotation.NonNull;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class BoundingBox implements Serializable {
    private static final long serialVersionUID = -7145192134410261076L;
    private double maxLat;
    private double maxLon;
    private double minLat;
    private double minLon;

    public BoundingBox(@NonNull WGS84Point wGS84Point, @NonNull WGS84Point wGS84Point2) {
        this(wGS84Point.getLatitude(), wGS84Point2.getLatitude(), wGS84Point.getLongitude(), wGS84Point2.getLongitude());
    }

    public boolean contains(@NonNull WGS84Point wGS84Point) {
        return wGS84Point.getLatitude() >= this.minLat && wGS84Point.getLongitude() >= this.minLon && wGS84Point.getLatitude() <= this.maxLat && wGS84Point.getLongitude() <= this.maxLon;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BoundingBox)) {
            return false;
        }
        BoundingBox boundingBox = (BoundingBox) obj;
        return this.minLat == boundingBox.minLat && this.minLon == boundingBox.minLon && this.maxLat == boundingBox.maxLat && this.maxLon == boundingBox.maxLon;
    }

    public void expandToInclude(@NonNull BoundingBox boundingBox) {
        double d7 = boundingBox.minLon;
        if (d7 < this.minLon) {
            this.minLon = d7;
        }
        double d8 = boundingBox.maxLon;
        if (d8 > this.maxLon) {
            this.maxLon = d8;
        }
        double d9 = boundingBox.minLat;
        if (d9 < this.minLat) {
            this.minLat = d9;
        }
        double d10 = boundingBox.maxLat;
        if (d10 > this.maxLat) {
            this.maxLat = d10;
        }
    }

    @NonNull
    public WGS84Point getCenterPoint() {
        return new WGS84Point((this.minLat + this.maxLat) / 2.0d, (this.minLon + this.maxLon) / 2.0d);
    }

    public double getLatitudeSize() {
        return this.maxLat - this.minLat;
    }

    public double getLongitudeSize() {
        return this.maxLon - this.minLon;
    }

    @NonNull
    public WGS84Point getLowerRight() {
        return new WGS84Point(this.minLat, this.maxLon);
    }

    public double getMaxLat() {
        return this.maxLat;
    }

    public double getMaxLon() {
        return this.maxLon;
    }

    public double getMinLat() {
        return this.minLat;
    }

    public double getMinLon() {
        return this.minLon;
    }

    @NonNull
    public WGS84Point getUpperLeft() {
        return new WGS84Point(this.maxLat, this.minLon);
    }

    public int hashCode() {
        return ((((((629 + hashCode(this.minLat)) * 37) + hashCode(this.maxLat)) * 37) + hashCode(this.minLon)) * 37) + hashCode(this.maxLon);
    }

    public boolean intersects(@NonNull BoundingBox boundingBox) {
        return boundingBox.minLon <= this.maxLon && boundingBox.maxLon >= this.minLon && boundingBox.minLat <= this.maxLat && boundingBox.maxLat >= this.minLat;
    }

    @NonNull
    public String toString() {
        return getUpperLeft() + " -> " + getLowerRight();
    }

    public BoundingBox(double d7, double d8, double d9, double d10) {
        this.minLon = Math.min(d9, d10);
        this.maxLon = Math.max(d9, d10);
        this.minLat = Math.min(d7, d8);
        this.maxLat = Math.max(d7, d8);
    }

    private static int hashCode(double d7) {
        long jDoubleToLongBits = Double.doubleToLongBits(d7);
        return (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
    }

    public BoundingBox(@NonNull BoundingBox boundingBox) {
        this(boundingBox.minLat, boundingBox.maxLat, boundingBox.minLon, boundingBox.maxLon);
    }
}
