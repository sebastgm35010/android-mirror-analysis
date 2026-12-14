package com.google.android.libraries.navigation.internal.po;

import com.google.android.libraries.geo.mapcore.api.model.z;
import com.google.android.libraries.navigation.internal.ps.bx;

/* JADX INFO: loaded from: classes4.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bx f32222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f32223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f32225d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    z f32226e;

    public d(bx bxVar, boolean z6, int i7, boolean z7, z zVar) {
        this.f32222a = bxVar;
        this.f32223b = z6;
        this.f32224c = i7;
        this.f32225d = z7;
        this.f32226e = zVar;
    }

    public final String toString() {
        return String.valueOf(this.f32222a) + ", isLocalRequest=" + this.f32223b + ", minZoomForAncestorTileFetch=" + this.f32224c + ", ancestorsAreLocalRequests=" + this.f32225d + ", viewportCenter=" + String.valueOf(this.f32226e);
    }

    public d(bx bxVar, boolean z6) {
        this(bxVar, z6, bxVar.f32585a, z6, new z());
    }
}
