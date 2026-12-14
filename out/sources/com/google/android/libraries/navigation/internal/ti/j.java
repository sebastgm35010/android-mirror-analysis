package com.google.android.libraries.navigation.internal.ti;

import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f36625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Float f36626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Float f36627c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f36628d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.tl.c f36629e;

    public j() {
        this.f36625a = g.FOLLOWING;
    }

    public k a() {
        b();
        return new k(this);
    }

    protected void b() {
    }

    public final void c() {
        this.f36627c = null;
    }

    public final void d() {
        this.f36626b = null;
    }

    public j(k kVar) {
        this.f36625a = g.FOLLOWING;
        ar.q(kVar);
        this.f36625a = kVar.f36630a;
        this.f36626b = kVar.f36631b;
        this.f36627c = kVar.f36632c;
        this.f36628d = kVar.f36633d;
        this.f36629e = kVar.f36634e;
    }
}
