package com.google.android.gms.maps;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.StreetViewPanoramaCamera;
import com.google.android.gms.maps.model.StreetViewSource;

/* JADX INFO: loaded from: classes3.dex */
public final class StreetViewPanoramaOptions extends com.google.android.libraries.navigation.internal.la.a implements Parcelable {
    public static final Parcelable.Creator<StreetViewPanoramaOptions> CREATOR = new av();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private StreetViewPanoramaCamera f3293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f3294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LatLng f3295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Integer f3296d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Boolean f3297e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Boolean f3298f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Boolean f3299g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Boolean f3300h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Boolean f3301i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private StreetViewSource f3302j;

    public StreetViewPanoramaOptions() {
        Boolean bool = Boolean.TRUE;
        this.f3297e = bool;
        this.f3298f = bool;
        this.f3299g = bool;
        this.f3300h = bool;
        this.f3302j = StreetViewSource.DEFAULT;
    }

    public Boolean getPanningGesturesEnabled() {
        return this.f3299g;
    }

    public String getPanoramaId() {
        return this.f3294b;
    }

    public LatLng getPosition() {
        return this.f3295c;
    }

    public Integer getRadius() {
        return this.f3296d;
    }

    public StreetViewSource getSource() {
        return this.f3302j;
    }

    public Boolean getStreetNamesEnabled() {
        return this.f3300h;
    }

    public StreetViewPanoramaCamera getStreetViewPanoramaCamera() {
        return this.f3293a;
    }

    public Boolean getUseViewLifecycleInFragment() {
        return this.f3301i;
    }

    public Boolean getUserNavigationEnabled() {
        return this.f3297e;
    }

    public Boolean getZoomGesturesEnabled() {
        return this.f3298f;
    }

    public StreetViewPanoramaOptions panningGesturesEnabled(boolean z6) {
        this.f3299g = Boolean.valueOf(z6);
        return this;
    }

    public StreetViewPanoramaOptions panoramaCamera(StreetViewPanoramaCamera streetViewPanoramaCamera) {
        this.f3293a = streetViewPanoramaCamera;
        return this;
    }

    public StreetViewPanoramaOptions panoramaId(String str) {
        this.f3294b = str;
        return this;
    }

    public StreetViewPanoramaOptions position(LatLng latLng) {
        this.f3295c = latLng;
        return this;
    }

    public StreetViewPanoramaOptions streetNamesEnabled(boolean z6) {
        this.f3300h = Boolean.valueOf(z6);
        return this;
    }

    public String toString() {
        com.google.android.libraries.navigation.internal.kz.ay ayVar = new com.google.android.libraries.navigation.internal.kz.ay(this);
        ayVar.a("PanoramaId", this.f3294b);
        ayVar.a("Position", this.f3295c);
        ayVar.a("Radius", this.f3296d);
        ayVar.a("Source", this.f3302j);
        ayVar.a("StreetViewPanoramaCamera", this.f3293a);
        ayVar.a("UserNavigationEnabled", this.f3297e);
        ayVar.a("ZoomGesturesEnabled", this.f3298f);
        ayVar.a("PanningGesturesEnabled", this.f3299g);
        ayVar.a("StreetNamesEnabled", this.f3300h);
        ayVar.a("UseViewLifecycleInFragment", this.f3301i);
        return ayVar.toString();
    }

    public StreetViewPanoramaOptions useViewLifecycleInFragment(boolean z6) {
        this.f3301i = Boolean.valueOf(z6);
        return this;
    }

    public StreetViewPanoramaOptions userNavigationEnabled(boolean z6) {
        this.f3297e = Boolean.valueOf(z6);
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.q(parcel, 2, getStreetViewPanoramaCamera(), i7);
        com.google.android.libraries.navigation.internal.la.d.r(parcel, 3, getPanoramaId());
        com.google.android.libraries.navigation.internal.la.d.q(parcel, 4, getPosition(), i7);
        com.google.android.libraries.navigation.internal.la.d.p(parcel, 5, getRadius());
        com.google.android.libraries.navigation.internal.la.d.e(parcel, 6, com.google.android.libraries.navigation.internal.lq.a.a(this.f3297e));
        com.google.android.libraries.navigation.internal.la.d.e(parcel, 7, com.google.android.libraries.navigation.internal.lq.a.a(this.f3298f));
        com.google.android.libraries.navigation.internal.la.d.e(parcel, 8, com.google.android.libraries.navigation.internal.lq.a.a(this.f3299g));
        com.google.android.libraries.navigation.internal.la.d.e(parcel, 9, com.google.android.libraries.navigation.internal.lq.a.a(this.f3300h));
        com.google.android.libraries.navigation.internal.la.d.e(parcel, 10, com.google.android.libraries.navigation.internal.lq.a.a(this.f3301i));
        com.google.android.libraries.navigation.internal.la.d.q(parcel, 11, getSource(), i7);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }

    public StreetViewPanoramaOptions zoomGesturesEnabled(boolean z6) {
        this.f3298f = Boolean.valueOf(z6);
        return this;
    }

    public StreetViewPanoramaOptions(StreetViewPanoramaCamera streetViewPanoramaCamera, String str, LatLng latLng, Integer num, byte b7, byte b8, byte b9, byte b10, byte b11, StreetViewSource streetViewSource) {
        Boolean bool = Boolean.TRUE;
        this.f3297e = bool;
        this.f3298f = bool;
        this.f3299g = bool;
        this.f3300h = bool;
        this.f3302j = StreetViewSource.DEFAULT;
        this.f3293a = streetViewPanoramaCamera;
        this.f3295c = latLng;
        this.f3296d = num;
        this.f3294b = str;
        this.f3297e = com.google.android.libraries.navigation.internal.lq.a.b(b7);
        this.f3298f = com.google.android.libraries.navigation.internal.lq.a.b(b8);
        this.f3299g = com.google.android.libraries.navigation.internal.lq.a.b(b9);
        this.f3300h = com.google.android.libraries.navigation.internal.lq.a.b(b10);
        this.f3301i = com.google.android.libraries.navigation.internal.lq.a.b(b11);
        this.f3302j = streetViewSource;
    }

    public StreetViewPanoramaOptions position(LatLng latLng, StreetViewSource streetViewSource) {
        this.f3295c = latLng;
        this.f3302j = streetViewSource;
        return this;
    }

    public StreetViewPanoramaOptions position(LatLng latLng, Integer num) {
        this.f3295c = latLng;
        this.f3296d = num;
        return this;
    }

    public StreetViewPanoramaOptions position(LatLng latLng, Integer num, StreetViewSource streetViewSource) {
        this.f3295c = latLng;
        this.f3296d = num;
        this.f3302j = streetViewSource;
        return this;
    }
}
