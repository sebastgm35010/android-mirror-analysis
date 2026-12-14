package com.google.android.gms.maps.model;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.libraries.navigation.internal.kz.ay;
import com.google.android.libraries.navigation.internal.kz.ba;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class LatLngBounds extends com.google.android.libraries.navigation.internal.la.a implements Parcelable {
    public static final Parcelable.Creator<LatLngBounds> CREATOR = new l();
    public final LatLng northeast;
    public final LatLng southwest;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private double f3507a = Double.POSITIVE_INFINITY;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private double f3508b = Double.NEGATIVE_INFINITY;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private double f3509c = Double.NaN;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private double f3510d = Double.NaN;

        public LatLngBounds build() {
            ba.g(!Double.isNaN(this.f3509c), "no included points");
            return new LatLngBounds(new LatLng(this.f3507a, this.f3509c), new LatLng(this.f3508b, this.f3510d));
        }

        public Builder include(LatLng latLng) {
            double d7 = this.f3507a;
            double d8 = latLng.latitude;
            this.f3507a = Math.min(d7, d8);
            this.f3508b = Math.max(this.f3508b, d8);
            double d9 = latLng.longitude;
            double d10 = this.f3509c;
            if (!Double.isNaN(d10)) {
                double d11 = this.f3510d;
                if (d10 > d11 ? !(d10 <= d9 || d9 <= d11) : !(d10 <= d9 && d9 <= d11)) {
                    if (LatLngBounds.b(d10, d9) < LatLngBounds.a(d11, d9)) {
                        this.f3509c = d9;
                    }
                }
                return this;
            }
            this.f3509c = d9;
            this.f3510d = d9;
            return this;
        }
    }

    public LatLngBounds(LatLng latLng, LatLng latLng2) {
        ba.k(latLng, "null southwest");
        ba.k(latLng2, "null northeast");
        double d7 = latLng2.latitude;
        double d8 = latLng.latitude;
        ba.c(d7 >= d8, "southern latitude exceeds northern latitude (%s > %s)", Double.valueOf(d8), Double.valueOf(d7));
        this.southwest = latLng;
        this.northeast = latLng2;
    }

    public static double a(double d7, double d8) {
        return ((d8 - d7) + 360.0d) % 360.0d;
    }

    public static double b(double d7, double d8) {
        return ((d7 - d8) + 360.0d) % 360.0d;
    }

    public static Builder builder() {
        return new Builder();
    }

    private final boolean c(double d7) {
        LatLng latLng = this.northeast;
        double d8 = this.southwest.longitude;
        double d9 = latLng.longitude;
        if (d8 <= d9) {
            return d8 <= d7 && d7 <= d9;
        }
        return d8 <= d7 || d7 <= d9;
    }

    public static LatLngBounds createFromAttributes(Context context, AttributeSet attributeSet) {
        return GoogleMapOptions.b(context, attributeSet);
    }

    public boolean contains(LatLng latLng) {
        LatLng latLng2 = this.southwest;
        double d7 = latLng.latitude;
        return latLng2.latitude <= d7 && d7 <= this.northeast.latitude && c(latLng.longitude);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LatLngBounds)) {
            return false;
        }
        LatLngBounds latLngBounds = (LatLngBounds) obj;
        return this.southwest.equals(latLngBounds.southwest) && this.northeast.equals(latLngBounds.northeast);
    }

    public LatLng getCenter() {
        LatLng latLng = this.northeast;
        LatLng latLng2 = this.southwest;
        double d7 = latLng2.latitude + latLng.latitude;
        double d8 = latLng.longitude;
        double d9 = latLng2.longitude;
        if (d9 > d8) {
            d8 += 360.0d;
        }
        return new LatLng(d7 / 2.0d, (d8 + d9) / 2.0d);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.southwest, this.northeast});
    }

    public LatLngBounds including(LatLng latLng) {
        LatLng latLng2 = this.southwest;
        double d7 = latLng2.latitude;
        double d8 = latLng.latitude;
        double dMin = Math.min(d7, d8);
        LatLng latLng3 = this.northeast;
        double dMax = Math.max(latLng3.latitude, d8);
        double d9 = latLng3.longitude;
        double d10 = latLng2.longitude;
        double d11 = latLng.longitude;
        if (!c(d11)) {
            if (b(d10, d11) < a(d9, d11)) {
                d10 = d11;
            } else {
                d9 = d11;
            }
        }
        return new LatLngBounds(new LatLng(dMin, d10), new LatLng(dMax, d9));
    }

    public String toString() {
        ay ayVar = new ay(this);
        ayVar.a("southwest", this.southwest);
        ayVar.a("northeast", this.northeast);
        return ayVar.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.q(parcel, 2, this.southwest, i7);
        com.google.android.libraries.navigation.internal.la.d.q(parcel, 3, this.northeast, i7);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }

    public LatLngBounds(LatLngBounds latLngBounds) {
        this(latLngBounds.southwest, latLngBounds.northeast);
    }
}
