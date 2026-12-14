package com.google.android.libraries.navigation.internal.ti;

import com.google.android.libraries.navigation.internal.ya.ak;
import com.google.android.libraries.navigation.internal.ya.al;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f36630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Float f36631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Float f36632c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f36633d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.tl.c f36634e;

    protected k(j jVar) {
        g gVar = jVar.f36625a;
        ar.q(gVar);
        this.f36630a = gVar;
        this.f36631b = jVar.f36626b;
        this.f36632c = jVar.f36627c;
        this.f36633d = jVar.f36628d;
        this.f36634e = jVar.f36629e;
    }

    public j a() {
        return new j(this);
    }

    protected ak b() {
        ak akVarB = al.b(this);
        akVarB.g("cameraMode", this.f36630a);
        akVarB.g("zoomOverride", this.f36631b);
        akVarB.g("tiltOverride", this.f36632c);
        ak akVarE = akVarB.e("skipCameraAnimations", this.f36633d);
        akVarE.g("compassModeOverride", this.f36634e);
        return akVarE;
    }

    public final Float c() {
        if (this.f36630a.a()) {
            return this.f36632c;
        }
        return null;
    }

    public final Float d() {
        if (this.f36630a.b()) {
            return this.f36631b;
        }
        return null;
    }

    public final String toString() {
        return b().toString();
    }
}
