package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.navigation.internal.kz.ba;

/* JADX INFO: loaded from: classes3.dex */
public final class TileOverlayOptions extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<TileOverlayOptions> CREATOR = new af();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.lr.ab f3586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TileProvider f3587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f3588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f3589d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f3590e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f3591f;

    public TileOverlayOptions() {
        this.f3588c = true;
        this.f3590e = true;
        this.f3591f = 0.0f;
    }

    public TileOverlayOptions fadeIn(boolean z6) {
        this.f3590e = z6;
        return this;
    }

    public boolean getFadeIn() {
        return this.f3590e;
    }

    public TileProvider getTileProvider() {
        return this.f3587b;
    }

    public float getTransparency() {
        return this.f3591f;
    }

    public float getZIndex() {
        return this.f3589d;
    }

    public boolean isVisible() {
        return this.f3588c;
    }

    public TileOverlayOptions tileProvider(TileProvider tileProvider) {
        this.f3587b = tileProvider;
        this.f3586a = tileProvider == null ? null : new ae(tileProvider);
        return this;
    }

    public TileOverlayOptions transparency(float f7) {
        boolean z6 = false;
        if (f7 >= 0.0f && f7 <= 1.0f) {
            z6 = true;
        }
        ba.b(z6, "Transparency must be in the range [0..1]");
        this.f3591f = f7;
        return this;
    }

    public TileOverlayOptions visible(boolean z6) {
        this.f3588c = z6;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 3, isVisible());
        com.google.android.libraries.navigation.internal.la.d.g(parcel, 4, getZIndex());
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 5, getFadeIn());
        com.google.android.libraries.navigation.internal.la.d.g(parcel, 6, getTransparency());
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }

    public TileOverlayOptions zIndex(float f7) {
        this.f3589d = f7;
        return this;
    }

    public TileOverlayOptions(boolean z6, float f7, boolean z7, float f8) {
        this.f3588c = true;
        this.f3590e = true;
        this.f3591f = 0.0f;
        this.f3586a = null;
        this.f3587b = null;
        this.f3588c = z6;
        this.f3589d = f7;
        this.f3590e = z7;
        this.f3591f = f8;
    }
}
