package com.google.android.gms.maps;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.MapColorScheme;

/* JADX INFO: loaded from: classes3.dex */
public final class GoogleMapOptions extends com.google.android.libraries.navigation.internal.la.a implements Parcelable {
    public static final Parcelable.Creator<GoogleMapOptions> CREATOR = new ab();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Integer f3264a = Integer.valueOf(Color.argb(255, 236, 233, 225));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f3265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Boolean f3266c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3267d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CameraPosition f3268e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Boolean f3269f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Boolean f3270g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Boolean f3271h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Boolean f3272i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Boolean f3273j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Boolean f3274k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Boolean f3275l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Boolean f3276m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Boolean f3277n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Float f3278o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Float f3279p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private LatLngBounds f3280q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Boolean f3281r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    @ColorInt
    private Integer f3282s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f3283t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Boolean f3284u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @MapColorScheme
    private int f3285v;

    public GoogleMapOptions() {
        this.f3267d = -1;
        this.f3278o = null;
        this.f3279p = null;
        this.f3280q = null;
        this.f3282s = null;
        this.f3283t = null;
    }

    @Nullable
    public static CameraPosition a(Context context, AttributeSet attributeSet) {
        if (context == null || attributeSet == null) {
            return null;
        }
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, an.f3382a);
        int i7 = an.f3388g;
        float f7 = typedArrayObtainAttributes.hasValue(i7) ? typedArrayObtainAttributes.getFloat(i7, 0.0f) : 0.0f;
        int i8 = an.f3389h;
        LatLng latLng = new LatLng(f7, typedArrayObtainAttributes.hasValue(i8) ? typedArrayObtainAttributes.getFloat(i8, 0.0f) : 0.0f);
        CameraPosition.Builder builder = CameraPosition.builder();
        builder.target(latLng);
        int i9 = an.f3391j;
        if (typedArrayObtainAttributes.hasValue(i9)) {
            builder.zoom(typedArrayObtainAttributes.getFloat(i9, 0.0f));
        }
        int i10 = an.f3385d;
        if (typedArrayObtainAttributes.hasValue(i10)) {
            builder.bearing(typedArrayObtainAttributes.getFloat(i10, 0.0f));
        }
        int i11 = an.f3390i;
        if (typedArrayObtainAttributes.hasValue(i11)) {
            builder.tilt(typedArrayObtainAttributes.getFloat(i11, 0.0f));
        }
        typedArrayObtainAttributes.recycle();
        return builder.build();
    }

    @Nullable
    public static LatLngBounds b(Context context, AttributeSet attributeSet) {
        if (context == null || attributeSet == null) {
            return null;
        }
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, an.f3382a);
        int i7 = an.f3394m;
        Float fValueOf = typedArrayObtainAttributes.hasValue(i7) ? Float.valueOf(typedArrayObtainAttributes.getFloat(i7, 0.0f)) : null;
        int i8 = an.f3395n;
        Float fValueOf2 = typedArrayObtainAttributes.hasValue(i8) ? Float.valueOf(typedArrayObtainAttributes.getFloat(i8, 0.0f)) : null;
        int i9 = an.f3392k;
        Float fValueOf3 = typedArrayObtainAttributes.hasValue(i9) ? Float.valueOf(typedArrayObtainAttributes.getFloat(i9, 0.0f)) : null;
        int i10 = an.f3393l;
        Float fValueOf4 = typedArrayObtainAttributes.hasValue(i10) ? Float.valueOf(typedArrayObtainAttributes.getFloat(i10, 0.0f)) : null;
        typedArrayObtainAttributes.recycle();
        if (fValueOf == null || fValueOf2 == null || fValueOf3 == null || fValueOf4 == null) {
            return null;
        }
        return new LatLngBounds(new LatLng(fValueOf.floatValue(), fValueOf2.floatValue()), new LatLng(fValueOf3.floatValue(), fValueOf4.floatValue()));
    }

    @Nullable
    public static GoogleMapOptions createFromAttributes(Context context, AttributeSet attributeSet) {
        String string;
        if (context == null || attributeSet == null) {
            return null;
        }
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, an.f3382a);
        GoogleMapOptions googleMapOptions = new GoogleMapOptions();
        int i7 = an.f3399r;
        if (typedArrayObtainAttributes.hasValue(i7)) {
            googleMapOptions.mapType(typedArrayObtainAttributes.getInt(i7, -1));
        }
        int i8 = an.B;
        if (typedArrayObtainAttributes.hasValue(i8)) {
            googleMapOptions.zOrderOnTop(typedArrayObtainAttributes.getBoolean(i8, false));
        }
        int i9 = an.A;
        if (typedArrayObtainAttributes.hasValue(i9)) {
            googleMapOptions.useViewLifecycleInFragment(typedArrayObtainAttributes.getBoolean(i9, false));
        }
        int i10 = an.f3400s;
        if (typedArrayObtainAttributes.hasValue(i10)) {
            googleMapOptions.compassEnabled(typedArrayObtainAttributes.getBoolean(i10, true));
        }
        int i11 = an.f3402u;
        if (typedArrayObtainAttributes.hasValue(i11)) {
            googleMapOptions.rotateGesturesEnabled(typedArrayObtainAttributes.getBoolean(i11, true));
        }
        int i12 = an.f3404w;
        if (typedArrayObtainAttributes.hasValue(i12)) {
            googleMapOptions.scrollGesturesEnabledDuringRotateOrZoom(typedArrayObtainAttributes.getBoolean(i12, true));
        }
        int i13 = an.f3403v;
        if (typedArrayObtainAttributes.hasValue(i13)) {
            googleMapOptions.scrollGesturesEnabled(typedArrayObtainAttributes.getBoolean(i13, true));
        }
        int i14 = an.f3405x;
        if (typedArrayObtainAttributes.hasValue(i14)) {
            googleMapOptions.tiltGesturesEnabled(typedArrayObtainAttributes.getBoolean(i14, true));
        }
        int i15 = an.f3407z;
        if (typedArrayObtainAttributes.hasValue(i15)) {
            googleMapOptions.zoomGesturesEnabled(typedArrayObtainAttributes.getBoolean(i15, true));
        }
        int i16 = an.f3406y;
        if (typedArrayObtainAttributes.hasValue(i16)) {
            googleMapOptions.zoomControlsEnabled(typedArrayObtainAttributes.getBoolean(i16, true));
        }
        int i17 = an.f3396o;
        if (typedArrayObtainAttributes.hasValue(i17)) {
            googleMapOptions.liteMode(typedArrayObtainAttributes.getBoolean(i17, false));
        }
        int i18 = an.f3401t;
        if (typedArrayObtainAttributes.hasValue(i18)) {
            googleMapOptions.mapToolbarEnabled(typedArrayObtainAttributes.getBoolean(i18, true));
        }
        int i19 = an.f3383b;
        if (typedArrayObtainAttributes.hasValue(i19)) {
            typedArrayObtainAttributes.getBoolean(i19, false);
        }
        int i20 = an.f3387f;
        if (typedArrayObtainAttributes.hasValue(i20)) {
            googleMapOptions.minZoomPreference(typedArrayObtainAttributes.getFloat(i20, Float.NEGATIVE_INFINITY));
        }
        if (typedArrayObtainAttributes.hasValue(i20)) {
            googleMapOptions.maxZoomPreference(typedArrayObtainAttributes.getFloat(an.f3386e, Float.POSITIVE_INFINITY));
        }
        int i21 = an.f3398q;
        if (typedArrayObtainAttributes.hasValue(i21) && (string = typedArrayObtainAttributes.getString(i21)) != null && !string.isEmpty()) {
            googleMapOptions.mapId(string);
        }
        int i22 = an.f3384c;
        if (typedArrayObtainAttributes.hasValue(i22)) {
            googleMapOptions.backgroundColor(Integer.valueOf(typedArrayObtainAttributes.getColor(i22, f3264a.intValue())));
        }
        int i23 = an.f3397p;
        if (typedArrayObtainAttributes.hasValue(i23)) {
            googleMapOptions.mapColorScheme(typedArrayObtainAttributes.getInt(i23, 0));
        }
        googleMapOptions.latLngBoundsForCameraTarget(b(context, attributeSet));
        googleMapOptions.camera(a(context, attributeSet));
        typedArrayObtainAttributes.recycle();
        return googleMapOptions;
    }

    public GoogleMapOptions ambientEnabled(boolean z6) {
        return this;
    }

    public GoogleMapOptions backgroundColor(@Nullable @ColorInt Integer num) {
        this.f3282s = num;
        return this;
    }

    public GoogleMapOptions camera(CameraPosition cameraPosition) {
        this.f3268e = cameraPosition;
        return this;
    }

    public GoogleMapOptions compassEnabled(boolean z6) {
        this.f3270g = Boolean.valueOf(z6);
        return this;
    }

    public Boolean getAmbientEnabled() {
        return this.f3277n;
    }

    @Nullable
    @ColorInt
    public Integer getBackgroundColor() {
        return this.f3282s;
    }

    public CameraPosition getCamera() {
        return this.f3268e;
    }

    public Boolean getCompassEnabled() {
        return this.f3270g;
    }

    public LatLngBounds getLatLngBoundsForCameraTarget() {
        LatLngBounds latLngBounds = this.f3280q;
        if (latLngBounds != null) {
            return new LatLngBounds(latLngBounds);
        }
        return null;
    }

    public Boolean getLiteMode() {
        return this.f3275l;
    }

    @MapColorScheme
    public int getMapColorScheme() {
        return this.f3285v;
    }

    public String getMapId() {
        return this.f3283t;
    }

    public Boolean getMapToolbarEnabled() {
        return this.f3276m;
    }

    public int getMapType() {
        return this.f3267d;
    }

    public Float getMaxZoomPreference() {
        return this.f3279p;
    }

    public Float getMinZoomPreference() {
        return this.f3278o;
    }

    public Boolean getRotateGesturesEnabled() {
        return this.f3274k;
    }

    public Boolean getScrollGesturesEnabled() {
        return this.f3271h;
    }

    public Boolean getScrollGesturesEnabledDuringRotateOrZoom() {
        return this.f3281r;
    }

    public Boolean getTiltGesturesEnabled() {
        return this.f3273j;
    }

    public Boolean getUseViewLifecycleInFragment() {
        return this.f3266c;
    }

    public Boolean getZOrderOnTop() {
        return this.f3265b;
    }

    public Boolean getZoomControlsEnabled() {
        return this.f3269f;
    }

    public Boolean getZoomGesturesEnabled() {
        return this.f3272i;
    }

    public GoogleMapOptions latLngBoundsForCameraTarget(LatLngBounds latLngBounds) {
        this.f3280q = latLngBounds;
        return this;
    }

    public GoogleMapOptions liteMode(boolean z6) {
        if (z6) {
            throw new UnsupportedOperationException("Lite mode does not apply to the Navigation SDK. It exists for compile time compatibility with com.google.android.gms:play-services-maps only");
        }
        this.f3275l = Boolean.FALSE;
        return this;
    }

    public GoogleMapOptions mapColorScheme(@MapColorScheme int i7) {
        this.f3285v = i7;
        return this;
    }

    public GoogleMapOptions mapId(String str) {
        this.f3283t = str;
        return this;
    }

    public GoogleMapOptions mapToolbarEnabled(boolean z6) {
        this.f3276m = Boolean.valueOf(z6);
        return this;
    }

    public GoogleMapOptions mapType(int i7) {
        this.f3267d = i7;
        return this;
    }

    public GoogleMapOptions maxZoomPreference(float f7) {
        this.f3279p = Float.valueOf(f7);
        return this;
    }

    public GoogleMapOptions minZoomPreference(float f7) {
        this.f3278o = Float.valueOf(f7);
        return this;
    }

    public GoogleMapOptions rotateGesturesEnabled(boolean z6) {
        this.f3274k = Boolean.valueOf(z6);
        return this;
    }

    public GoogleMapOptions scrollGesturesEnabled(boolean z6) {
        this.f3271h = Boolean.valueOf(z6);
        return this;
    }

    public GoogleMapOptions scrollGesturesEnabledDuringRotateOrZoom(boolean z6) {
        this.f3281r = Boolean.valueOf(z6);
        return this;
    }

    public GoogleMapOptions tiltGesturesEnabled(boolean z6) {
        this.f3273j = Boolean.valueOf(z6);
        return this;
    }

    public String toString() {
        com.google.android.libraries.navigation.internal.kz.ay ayVar = new com.google.android.libraries.navigation.internal.kz.ay(this);
        ayVar.a("MapType", Integer.valueOf(this.f3267d));
        ayVar.a("LiteMode", this.f3275l);
        ayVar.a("Camera", this.f3268e);
        ayVar.a("CompassEnabled", this.f3270g);
        ayVar.a("ZoomControlsEnabled", this.f3269f);
        ayVar.a("ScrollGesturesEnabled", this.f3271h);
        ayVar.a("ZoomGesturesEnabled", this.f3272i);
        ayVar.a("TiltGesturesEnabled", this.f3273j);
        ayVar.a("RotateGesturesEnabled", this.f3274k);
        ayVar.a("ScrollGesturesEnabledDuringRotateOrZoom", this.f3281r);
        ayVar.a("MapToolbarEnabled", this.f3276m);
        ayVar.a("AmbientEnabled", this.f3277n);
        ayVar.a("MinZoomPreference", this.f3278o);
        ayVar.a("MaxZoomPreference", this.f3279p);
        ayVar.a("BackgroundColor", this.f3282s);
        ayVar.a("LatLngBoundsForCameraTarget", this.f3280q);
        ayVar.a("ZOrderOnTop", this.f3265b);
        ayVar.a("UseViewLifecycleInFragment", this.f3266c);
        ayVar.a("isInstrumentClusterMap", this.f3284u);
        ayVar.a("mapColorScheme", Integer.valueOf(this.f3285v));
        return ayVar.toString();
    }

    public GoogleMapOptions useViewLifecycleInFragment(boolean z6) {
        this.f3266c = Boolean.valueOf(z6);
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.e(parcel, 2, com.google.android.libraries.navigation.internal.lq.a.a(this.f3265b));
        com.google.android.libraries.navigation.internal.la.d.e(parcel, 3, com.google.android.libraries.navigation.internal.lq.a.a(this.f3266c));
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 4, getMapType());
        com.google.android.libraries.navigation.internal.la.d.q(parcel, 5, getCamera(), i7);
        com.google.android.libraries.navigation.internal.la.d.e(parcel, 6, com.google.android.libraries.navigation.internal.lq.a.a(this.f3269f));
        com.google.android.libraries.navigation.internal.la.d.e(parcel, 7, com.google.android.libraries.navigation.internal.lq.a.a(this.f3270g));
        com.google.android.libraries.navigation.internal.la.d.e(parcel, 8, com.google.android.libraries.navigation.internal.lq.a.a(this.f3271h));
        com.google.android.libraries.navigation.internal.la.d.e(parcel, 9, com.google.android.libraries.navigation.internal.lq.a.a(this.f3272i));
        com.google.android.libraries.navigation.internal.la.d.e(parcel, 10, com.google.android.libraries.navigation.internal.lq.a.a(this.f3273j));
        com.google.android.libraries.navigation.internal.la.d.e(parcel, 11, com.google.android.libraries.navigation.internal.lq.a.a(this.f3274k));
        com.google.android.libraries.navigation.internal.la.d.e(parcel, 12, com.google.android.libraries.navigation.internal.lq.a.a(this.f3275l));
        com.google.android.libraries.navigation.internal.la.d.e(parcel, 14, com.google.android.libraries.navigation.internal.lq.a.a(this.f3276m));
        com.google.android.libraries.navigation.internal.la.d.e(parcel, 15, com.google.android.libraries.navigation.internal.lq.a.a(this.f3277n));
        com.google.android.libraries.navigation.internal.la.d.m(parcel, 16, getMinZoomPreference());
        com.google.android.libraries.navigation.internal.la.d.m(parcel, 17, getMaxZoomPreference());
        com.google.android.libraries.navigation.internal.la.d.q(parcel, 18, getLatLngBoundsForCameraTarget(), i7);
        com.google.android.libraries.navigation.internal.la.d.e(parcel, 19, com.google.android.libraries.navigation.internal.lq.a.a(this.f3281r));
        com.google.android.libraries.navigation.internal.la.d.p(parcel, 20, getBackgroundColor());
        com.google.android.libraries.navigation.internal.la.d.r(parcel, 21, getMapId());
        com.google.android.libraries.navigation.internal.la.d.e(parcel, 22, com.google.android.libraries.navigation.internal.lq.a.a(this.f3284u));
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 23, getMapColorScheme());
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }

    public GoogleMapOptions zOrderOnTop(boolean z6) {
        this.f3265b = Boolean.valueOf(z6);
        return this;
    }

    public GoogleMapOptions zoomControlsEnabled(boolean z6) {
        this.f3269f = Boolean.valueOf(z6);
        return this;
    }

    public GoogleMapOptions zoomGesturesEnabled(boolean z6) {
        this.f3272i = Boolean.valueOf(z6);
        return this;
    }

    public GoogleMapOptions(byte b7, byte b8, int i7, CameraPosition cameraPosition, byte b9, byte b10, byte b11, byte b12, byte b13, byte b14, byte b15, byte b16, byte b17, Float f7, Float f8, LatLngBounds latLngBounds, byte b18, @Nullable @ColorInt Integer num, String str, byte b19, @MapColorScheme int i8) {
        this.f3267d = -1;
        this.f3278o = null;
        this.f3279p = null;
        this.f3280q = null;
        this.f3282s = null;
        this.f3283t = null;
        this.f3265b = com.google.android.libraries.navigation.internal.lq.a.b(b7);
        this.f3266c = com.google.android.libraries.navigation.internal.lq.a.b(b8);
        this.f3267d = i7;
        this.f3268e = cameraPosition;
        this.f3269f = com.google.android.libraries.navigation.internal.lq.a.b(b9);
        this.f3270g = com.google.android.libraries.navigation.internal.lq.a.b(b10);
        this.f3271h = com.google.android.libraries.navigation.internal.lq.a.b(b11);
        this.f3272i = com.google.android.libraries.navigation.internal.lq.a.b(b12);
        this.f3273j = com.google.android.libraries.navigation.internal.lq.a.b(b13);
        this.f3274k = com.google.android.libraries.navigation.internal.lq.a.b(b14);
        this.f3275l = com.google.android.libraries.navigation.internal.lq.a.b(b15);
        this.f3276m = com.google.android.libraries.navigation.internal.lq.a.b(b16);
        this.f3277n = com.google.android.libraries.navigation.internal.lq.a.b(b17);
        this.f3278o = f7;
        this.f3279p = f8;
        this.f3280q = latLngBounds;
        this.f3281r = com.google.android.libraries.navigation.internal.lq.a.b(b18);
        this.f3282s = num;
        this.f3283t = str;
        this.f3284u = com.google.android.libraries.navigation.internal.lq.a.b(b19);
        this.f3285v = i8;
    }
}
