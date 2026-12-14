package com.google.android.libraries.navigation.internal.aae;

import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes4.dex */
public abstract class h implements n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f6140b = "h";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6142c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aad.a f6143d = com.google.android.libraries.navigation.internal.aad.a.f6067a;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @VisibleForTesting
    volatile long f6141a = 0;

    public h() {
        synchronized (this) {
            this.f6142c = 0;
        }
    }

    private final String k() {
        int iH = h();
        if (iH == 15) {
            return "COOKIE_REQUEST";
        }
        if (iH == 36) {
            return "LAYER_TILE_REQUEST";
        }
        if (iH == 45) {
            return "STREET_VIEW_REPORT";
        }
        if (iH == 50) {
            return "REVERSE_GEOCODE_REQUEST";
        }
        if (iH == 62) {
            return "CLIENT_PROPERTIES_2_REQUEST";
        }
        if (iH == 75) {
            return "CLIENT_PARAMETERS_REQUEST";
        }
        if (iH == 108) {
            return "MAP_TILE_4_REQUEST";
        }
        if (iH == 118) {
            return "INDOOR_BUILDING_REQUEST";
        }
        if (iH == 132) {
            return "API_TOKEN_REQUEST";
        }
        if (iH == 147) {
            return "API_QUOTA_EVENT_REQUEST";
        }
        if (iH != 39) {
            return iH != 40 ? com.google.android.libraries.navigation.internal.b.b.b(iH, "UNKNOWN_TYPE ") : "STREETVIEW_REQUEST";
        }
        return "RESOURCE_REQUEST";
    }

    @Override // com.google.android.libraries.navigation.internal.aae.n
    public void a() {
        g();
    }

    @Override // com.google.android.libraries.navigation.internal.aae.n
    public void b() {
        g();
    }

    @Override // com.google.android.libraries.navigation.internal.aae.n
    public final synchronized void c() {
        this.f6142c++;
    }

    @Override // com.google.android.libraries.navigation.internal.aae.n
    public final void d() {
        if (com.google.android.libraries.navigation.internal.aad.p.f(f6140b, 3)) {
            k();
        }
        this.f6141a = System.currentTimeMillis();
    }

    @Override // com.google.android.libraries.navigation.internal.aae.n
    public boolean e() {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.aae.n
    public boolean f() {
        boolean z6;
        g();
        synchronized (this) {
            z6 = this.f6142c < 3;
        }
        return z6;
    }

    public final void g() {
        if (this.f6141a > 0) {
            if (com.google.android.libraries.navigation.internal.aad.p.f(f6140b, 3)) {
                k();
            }
        } else if (com.google.android.libraries.navigation.internal.aad.p.f(f6140b, 3)) {
            k();
        }
    }

    public String toString() {
        return k();
    }
}
