package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class MarkerOptions extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<MarkerOptions> CREATOR = new o();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public View f3515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3516c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private LatLng f3517d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f3518e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f3519f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private BitmapDescriptor f3520g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f3521h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f3522i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f3523j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f3524k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f3525l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f3526m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f3527n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f3528o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f3529p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f3530q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private String f3531r;

    public MarkerOptions() {
        this.f3521h = 0.5f;
        this.f3522i = 1.0f;
        this.f3524k = true;
        this.f3525l = false;
        this.f3526m = 0.0f;
        this.f3527n = 0.5f;
        this.f3528o = 0.0f;
        this.f3529p = 1.0f;
        this.f3514a = 0;
    }

    public MarkerOptions alpha(float f7) {
        this.f3529p = f7;
        return this;
    }

    public MarkerOptions anchor(float f7, float f8) {
        this.f3521h = f7;
        this.f3522i = f8;
        return this;
    }

    @Deprecated
    public MarkerOptions collisionBehavior(@Marker.CollisionBehavior int i7) {
        this.f3514a = i7;
        return this;
    }

    public MarkerOptions contentDescription(@Nullable String str) {
        this.f3531r = str;
        return this;
    }

    public MarkerOptions draggable(boolean z6) {
        this.f3523j = z6;
        return this;
    }

    public MarkerOptions flat(boolean z6) {
        this.f3525l = z6;
        return this;
    }

    public float getAlpha() {
        return this.f3529p;
    }

    public float getAnchorU() {
        return this.f3521h;
    }

    public float getAnchorV() {
        return this.f3522i;
    }

    @Deprecated
    public int getCollisionBehavior() {
        return this.f3514a;
    }

    @Nullable
    public String getContentDescription() {
        return this.f3531r;
    }

    public BitmapDescriptor getIcon() {
        return this.f3520g;
    }

    public float getInfoWindowAnchorU() {
        return this.f3527n;
    }

    public float getInfoWindowAnchorV() {
        return this.f3528o;
    }

    public LatLng getPosition() {
        return this.f3517d;
    }

    public float getRotation() {
        return this.f3526m;
    }

    public String getSnippet() {
        return this.f3519f;
    }

    public String getTitle() {
        return this.f3518e;
    }

    public float getZIndex() {
        return this.f3530q;
    }

    public MarkerOptions icon(@Nullable BitmapDescriptor bitmapDescriptor) {
        this.f3520g = bitmapDescriptor;
        return this;
    }

    public MarkerOptions infoWindowAnchor(float f7, float f8) {
        this.f3527n = f7;
        this.f3528o = f8;
        return this;
    }

    public boolean isDraggable() {
        return this.f3523j;
    }

    public boolean isFlat() {
        return this.f3525l;
    }

    public boolean isVisible() {
        return this.f3524k;
    }

    public MarkerOptions position(@NonNull LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("latlng cannot be null - a position is required.");
        }
        this.f3517d = latLng;
        return this;
    }

    public MarkerOptions rotation(float f7) {
        this.f3526m = f7;
        return this;
    }

    public MarkerOptions snippet(@Nullable String str) {
        this.f3519f = str;
        return this;
    }

    public MarkerOptions title(@Nullable String str) {
        this.f3518e = str;
        return this;
    }

    public MarkerOptions visible(boolean z6) {
        this.f3524k = z6;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.q(parcel, 2, getPosition(), i7);
        com.google.android.libraries.navigation.internal.la.d.r(parcel, 3, getTitle());
        com.google.android.libraries.navigation.internal.la.d.r(parcel, 4, getSnippet());
        BitmapDescriptor bitmapDescriptor = this.f3520g;
        com.google.android.libraries.navigation.internal.la.d.n(parcel, 5, bitmapDescriptor == null ? null : bitmapDescriptor.f3454a.asBinder());
        com.google.android.libraries.navigation.internal.la.d.g(parcel, 6, getAnchorU());
        com.google.android.libraries.navigation.internal.la.d.g(parcel, 7, getAnchorV());
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 8, isDraggable());
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 9, isVisible());
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 10, isFlat());
        com.google.android.libraries.navigation.internal.la.d.g(parcel, 11, getRotation());
        com.google.android.libraries.navigation.internal.la.d.g(parcel, 12, getInfoWindowAnchorU());
        com.google.android.libraries.navigation.internal.la.d.g(parcel, 13, getInfoWindowAnchorV());
        com.google.android.libraries.navigation.internal.la.d.g(parcel, 14, getAlpha());
        com.google.android.libraries.navigation.internal.la.d.g(parcel, 15, getZIndex());
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 17, getCollisionBehavior());
        com.google.android.libraries.navigation.internal.la.d.n(parcel, 18, new com.google.android.libraries.navigation.internal.lg.n(this.f3515b));
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 19, this.f3516c);
        com.google.android.libraries.navigation.internal.la.d.r(parcel, 20, getContentDescription());
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }

    public MarkerOptions zIndex(float f7) {
        this.f3530q = f7;
        return this;
    }

    public MarkerOptions(LatLng latLng, String str, String str2, IBinder iBinder, float f7, float f8, boolean z6, boolean z7, boolean z8, float f9, float f10, float f11, float f12, float f13, int i7, IBinder iBinder2, int i8, String str3) {
        com.google.android.libraries.navigation.internal.lg.l jVar;
        this.f3521h = 0.5f;
        this.f3522i = 1.0f;
        this.f3524k = true;
        this.f3525l = false;
        this.f3526m = 0.0f;
        this.f3527n = 0.5f;
        this.f3528o = 0.0f;
        this.f3529p = 1.0f;
        this.f3514a = 0;
        this.f3517d = latLng;
        this.f3518e = str;
        this.f3519f = str2;
        if (iBinder == null) {
            this.f3520g = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
            this.f3520g = new BitmapDescriptor(iInterfaceQueryLocalInterface instanceof com.google.android.libraries.navigation.internal.lg.l ? (com.google.android.libraries.navigation.internal.lg.l) iInterfaceQueryLocalInterface : new com.google.android.libraries.navigation.internal.lg.j(iBinder));
        }
        this.f3521h = f7;
        this.f3522i = f8;
        this.f3523j = z6;
        this.f3524k = z7;
        this.f3525l = z8;
        this.f3526m = f9;
        this.f3527n = f10;
        this.f3528o = f11;
        this.f3529p = f12;
        this.f3530q = f13;
        this.f3514a = i7;
        if (iBinder2 == null) {
            jVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
            jVar = iInterfaceQueryLocalInterface2 instanceof com.google.android.libraries.navigation.internal.lg.l ? (com.google.android.libraries.navigation.internal.lg.l) iInterfaceQueryLocalInterface2 : new com.google.android.libraries.navigation.internal.lg.j(iBinder2);
        }
        this.f3515b = jVar != null ? (View) com.google.android.libraries.navigation.internal.lg.n.a(jVar) : null;
        this.f3516c = i8;
        this.f3531r = str3;
    }
}
