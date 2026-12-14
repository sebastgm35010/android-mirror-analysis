package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.navigation.internal.kz.ay;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class StreetViewPanoramaLocation extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<StreetViewPanoramaLocation> CREATOR = new x();
    public final StreetViewPanoramaLink[] links;
    public final String panoId;
    public final LatLng position;

    public StreetViewPanoramaLocation(StreetViewPanoramaLink[] streetViewPanoramaLinkArr, LatLng latLng, String str) {
        this.links = streetViewPanoramaLinkArr;
        this.position = latLng;
        this.panoId = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StreetViewPanoramaLocation)) {
            return false;
        }
        StreetViewPanoramaLocation streetViewPanoramaLocation = (StreetViewPanoramaLocation) obj;
        return this.panoId.equals(streetViewPanoramaLocation.panoId) && this.position.equals(streetViewPanoramaLocation.position);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.position, this.panoId});
    }

    public String toString() {
        ay ayVar = new ay(this);
        ayVar.a("panoId", this.panoId);
        ayVar.a("position", this.position.toString());
        return ayVar.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.u(parcel, 2, this.links, i7);
        com.google.android.libraries.navigation.internal.la.d.q(parcel, 3, this.position, i7);
        com.google.android.libraries.navigation.internal.la.d.r(parcel, 4, this.panoId);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
