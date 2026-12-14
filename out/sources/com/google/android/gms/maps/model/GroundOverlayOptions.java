package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.libraries.navigation.internal.kz.ba;

/* JADX INFO: loaded from: classes3.dex */
public final class GroundOverlayOptions extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<GroundOverlayOptions> CREATOR = new j();
    public static final float NO_DIMENSION = -1.0f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private BitmapDescriptor f3492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LatLng f3493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f3494c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f3495d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private LatLngBounds f3496e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f3497f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f3498g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f3499h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f3500i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f3501j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f3502k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f3503l;

    public GroundOverlayOptions() {
        this.f3499h = true;
        this.f3500i = 0.0f;
        this.f3501j = 0.5f;
        this.f3502k = 0.5f;
        this.f3503l = false;
    }

    private final void a(LatLng latLng, float f7, float f8) {
        this.f3493b = latLng;
        this.f3494c = f7;
        this.f3495d = f8;
    }

    public GroundOverlayOptions anchor(float f7, float f8) {
        this.f3501j = f7;
        this.f3502k = f8;
        return this;
    }

    public GroundOverlayOptions bearing(float f7) {
        this.f3497f = ((f7 % 360.0f) + 360.0f) % 360.0f;
        return this;
    }

    public GroundOverlayOptions clickable(boolean z6) {
        this.f3503l = z6;
        return this;
    }

    public float getAnchorU() {
        return this.f3501j;
    }

    public float getAnchorV() {
        return this.f3502k;
    }

    public float getBearing() {
        return this.f3497f;
    }

    public LatLngBounds getBounds() {
        return this.f3496e;
    }

    public float getHeight() {
        return this.f3495d;
    }

    public BitmapDescriptor getImage() {
        return this.f3492a;
    }

    public LatLng getLocation() {
        return this.f3493b;
    }

    public float getTransparency() {
        return this.f3500i;
    }

    public float getWidth() {
        return this.f3494c;
    }

    public float getZIndex() {
        return this.f3498g;
    }

    public GroundOverlayOptions image(@NonNull BitmapDescriptor bitmapDescriptor) {
        ba.k(bitmapDescriptor, "imageDescriptor must not be null");
        this.f3492a = bitmapDescriptor;
        return this;
    }

    public boolean isClickable() {
        return this.f3503l;
    }

    public boolean isVisible() {
        return this.f3499h;
    }

    public GroundOverlayOptions position(LatLng latLng, float f7) {
        ba.g(this.f3496e == null, "Position has already been set using positionFromBounds");
        ba.b(latLng != null, "Location must be specified");
        ba.b(f7 >= 0.0f, "Width must be non-negative");
        a(latLng, f7, -1.0f);
        return this;
    }

    public GroundOverlayOptions positionFromBounds(LatLngBounds latLngBounds) {
        LatLng latLng = this.f3493b;
        ba.g(latLng == null, "Position has already been set using position: ".concat(String.valueOf(latLng)));
        this.f3496e = latLngBounds;
        return this;
    }

    public GroundOverlayOptions transparency(float f7) {
        boolean z6 = false;
        if (f7 >= 0.0f && f7 <= 1.0f) {
            z6 = true;
        }
        ba.b(z6, "Transparency must be in the range [0..1]");
        this.f3500i = f7;
        return this;
    }

    public GroundOverlayOptions visible(boolean z6) {
        this.f3499h = z6;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.n(parcel, 2, this.f3492a.f3454a.asBinder());
        com.google.android.libraries.navigation.internal.la.d.q(parcel, 3, getLocation(), i7);
        com.google.android.libraries.navigation.internal.la.d.g(parcel, 4, getWidth());
        com.google.android.libraries.navigation.internal.la.d.g(parcel, 5, getHeight());
        com.google.android.libraries.navigation.internal.la.d.q(parcel, 6, getBounds(), i7);
        com.google.android.libraries.navigation.internal.la.d.g(parcel, 7, getBearing());
        com.google.android.libraries.navigation.internal.la.d.g(parcel, 8, getZIndex());
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 9, isVisible());
        com.google.android.libraries.navigation.internal.la.d.g(parcel, 10, getTransparency());
        com.google.android.libraries.navigation.internal.la.d.g(parcel, 11, getAnchorU());
        com.google.android.libraries.navigation.internal.la.d.g(parcel, 12, getAnchorV());
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 13, isClickable());
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }

    public GroundOverlayOptions zIndex(float f7) {
        this.f3498g = f7;
        return this;
    }

    public GroundOverlayOptions(IBinder iBinder, LatLng latLng, float f7, float f8, LatLngBounds latLngBounds, float f9, float f10, boolean z6, float f11, float f12, float f13, boolean z7) {
        com.google.android.libraries.navigation.internal.lg.l jVar;
        this.f3499h = true;
        this.f3500i = 0.0f;
        this.f3501j = 0.5f;
        this.f3502k = 0.5f;
        this.f3503l = false;
        if (iBinder == null) {
            jVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
            jVar = iInterfaceQueryLocalInterface instanceof com.google.android.libraries.navigation.internal.lg.l ? (com.google.android.libraries.navigation.internal.lg.l) iInterfaceQueryLocalInterface : new com.google.android.libraries.navigation.internal.lg.j(iBinder);
        }
        this.f3492a = new BitmapDescriptor(jVar);
        this.f3493b = latLng;
        this.f3494c = f7;
        this.f3495d = f8;
        this.f3496e = latLngBounds;
        this.f3497f = f9;
        this.f3498g = f10;
        this.f3499h = z6;
        this.f3500i = f11;
        this.f3501j = f12;
        this.f3502k = f13;
        this.f3503l = z7;
    }

    public GroundOverlayOptions position(LatLng latLng, float f7, float f8) {
        ba.g(this.f3496e == null, "Position has already been set using positionFromBounds");
        ba.b(latLng != null, "Location must be specified");
        ba.b(f7 >= 0.0f, "Width must be non-negative");
        ba.b(f8 >= 0.0f, "Height must be non-negative");
        a(latLng, f7, f8);
        return this;
    }
}
