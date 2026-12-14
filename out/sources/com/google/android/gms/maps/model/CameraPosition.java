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
public final class CameraPosition extends com.google.android.libraries.navigation.internal.la.a implements Parcelable {
    public static final Parcelable.Creator<CameraPosition> CREATOR = new a();
    public final float bearing;
    public final LatLng target;
    public final float tilt;
    public final float zoom;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private LatLng f3456a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f3457b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f3458c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f3459d;

        public Builder() {
        }

        public Builder bearing(float f7) {
            this.f3459d = f7;
            return this;
        }

        public CameraPosition build() {
            return new CameraPosition(this.f3456a, this.f3457b, this.f3458c, this.f3459d);
        }

        public Builder target(LatLng latLng) {
            this.f3456a = latLng;
            return this;
        }

        public Builder tilt(float f7) {
            this.f3458c = f7;
            return this;
        }

        public Builder zoom(float f7) {
            this.f3457b = f7;
            return this;
        }

        public Builder(CameraPosition cameraPosition) {
            this.f3456a = cameraPosition.target;
            this.f3457b = cameraPosition.zoom;
            this.f3458c = cameraPosition.tilt;
            this.f3459d = cameraPosition.bearing;
        }
    }

    public CameraPosition(LatLng latLng, float f7, float f8, float f9) {
        ba.k(latLng, "null camera target");
        boolean z6 = false;
        if (f8 >= 0.0f && f8 <= 90.0f) {
            z6 = true;
        }
        ba.c(z6, "Tilt needs to be between 0 and 90 inclusive: %s", Float.valueOf(f8));
        this.target = latLng;
        this.zoom = f7;
        this.tilt = f8 + 0.0f;
        this.bearing = (((double) f9) <= 0.0d ? (f9 % 360.0f) + 360.0f : f9) % 360.0f;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CameraPosition createFromAttributes(Context context, AttributeSet attributeSet) {
        return GoogleMapOptions.a(context, attributeSet);
    }

    public static final CameraPosition fromLatLngZoom(LatLng latLng, float f7) {
        return new CameraPosition(latLng, f7, 0.0f, 0.0f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraPosition)) {
            return false;
        }
        CameraPosition cameraPosition = (CameraPosition) obj;
        return this.target.equals(cameraPosition.target) && Float.floatToIntBits(this.zoom) == Float.floatToIntBits(cameraPosition.zoom) && Float.floatToIntBits(this.tilt) == Float.floatToIntBits(cameraPosition.tilt) && Float.floatToIntBits(this.bearing) == Float.floatToIntBits(cameraPosition.bearing);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.target, Float.valueOf(this.zoom), Float.valueOf(this.tilt), Float.valueOf(this.bearing)});
    }

    public String toString() {
        ay ayVar = new ay(this);
        ayVar.a("target", this.target);
        ayVar.a("zoom", Float.valueOf(this.zoom));
        ayVar.a("tilt", Float.valueOf(this.tilt));
        ayVar.a("bearing", Float.valueOf(this.bearing));
        return ayVar.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.q(parcel, 2, this.target, i7);
        com.google.android.libraries.navigation.internal.la.d.g(parcel, 3, this.zoom);
        com.google.android.libraries.navigation.internal.la.d.g(parcel, 4, this.tilt);
        com.google.android.libraries.navigation.internal.la.d.g(parcel, 5, this.bearing);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }

    public static Builder builder(CameraPosition cameraPosition) {
        return new Builder(cameraPosition);
    }
}
