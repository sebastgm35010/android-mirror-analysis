package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.libraries.navigation.internal.kz.ay;
import com.google.android.libraries.navigation.internal.kz.ba;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class StreetViewPanoramaCamera extends com.google.android.libraries.navigation.internal.la.a implements Parcelable {
    public static final Parcelable.Creator<StreetViewPanoramaCamera> CREATOR = new v();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final StreetViewPanoramaOrientation f3571a;
    public final float bearing;
    public final float tilt;
    public final float zoom;

    public static final class Builder {
        public float bearing;
        public float tilt;
        public float zoom;

        public Builder() {
        }

        public Builder bearing(float f7) {
            this.bearing = f7;
            return this;
        }

        public StreetViewPanoramaCamera build() {
            return new StreetViewPanoramaCamera(this.zoom, this.tilt, this.bearing);
        }

        public Builder orientation(StreetViewPanoramaOrientation streetViewPanoramaOrientation) {
            ba.k(streetViewPanoramaOrientation, "StreetViewPanoramaOrientation");
            this.tilt = streetViewPanoramaOrientation.tilt;
            this.bearing = streetViewPanoramaOrientation.bearing;
            return this;
        }

        public Builder tilt(float f7) {
            this.tilt = f7;
            return this;
        }

        public Builder zoom(float f7) {
            this.zoom = f7;
            return this;
        }

        public Builder(@NonNull StreetViewPanoramaCamera streetViewPanoramaCamera) {
            ba.k(streetViewPanoramaCamera, "StreetViewPanoramaCamera");
            this.zoom = streetViewPanoramaCamera.zoom;
            this.bearing = streetViewPanoramaCamera.bearing;
            this.tilt = streetViewPanoramaCamera.tilt;
        }
    }

    public StreetViewPanoramaCamera(float f7, float f8, float f9) {
        boolean z6 = false;
        if (f8 >= -90.0f && f8 <= 90.0f) {
            z6 = true;
        }
        ba.b(z6, "Tilt needs to be between -90 and 90 inclusive: " + f8);
        this.zoom = ((double) f7) <= 0.0d ? 0.0f : f7;
        this.tilt = 0.0f + f8;
        this.bearing = (((double) f9) <= 0.0d ? (f9 % 360.0f) + 360.0f : f9) % 360.0f;
        StreetViewPanoramaOrientation.Builder builder = new StreetViewPanoramaOrientation.Builder();
        builder.tilt(f8);
        builder.bearing(f9);
        this.f3571a = builder.build();
    }

    public static Builder builder() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StreetViewPanoramaCamera)) {
            return false;
        }
        StreetViewPanoramaCamera streetViewPanoramaCamera = (StreetViewPanoramaCamera) obj;
        return Float.floatToIntBits(this.zoom) == Float.floatToIntBits(streetViewPanoramaCamera.zoom) && Float.floatToIntBits(this.tilt) == Float.floatToIntBits(streetViewPanoramaCamera.tilt) && Float.floatToIntBits(this.bearing) == Float.floatToIntBits(streetViewPanoramaCamera.bearing);
    }

    @NonNull
    public StreetViewPanoramaOrientation getOrientation() {
        return this.f3571a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.zoom), Float.valueOf(this.tilt), Float.valueOf(this.bearing)});
    }

    public String toString() {
        ay ayVar = new ay(this);
        ayVar.a("zoom", Float.valueOf(this.zoom));
        ayVar.a("tilt", Float.valueOf(this.tilt));
        ayVar.a("bearing", Float.valueOf(this.bearing));
        return ayVar.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.g(parcel, 2, this.zoom);
        com.google.android.libraries.navigation.internal.la.d.g(parcel, 3, this.tilt);
        com.google.android.libraries.navigation.internal.la.d.g(parcel, 4, this.bearing);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }

    public static Builder builder(@NonNull StreetViewPanoramaCamera streetViewPanoramaCamera) {
        return new Builder(streetViewPanoramaCamera);
    }
}
