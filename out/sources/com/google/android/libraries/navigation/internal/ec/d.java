package com.google.android.libraries.navigation.internal.ec;

import com.google.android.libraries.geo.mapcore.api.model.z;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f23674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f23675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f23676c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f23677d;

    public d(d dVar) {
        this.f23675b = Float.NaN;
        this.f23676c = Float.NaN;
        this.f23677d = false;
        this.f23674a = new z(dVar.f23674a);
        this.f23675b = dVar.f23675b;
        this.f23676c = dVar.f23676c;
        this.f23677d = false;
    }

    public final void a(d dVar) {
        this.f23674a.U(dVar.f23674a);
        this.f23675b = dVar.f23675b;
        this.f23676c = dVar.f23676c;
        this.f23677d = false;
    }
}
