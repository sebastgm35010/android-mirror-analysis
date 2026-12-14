package com.google.android.libraries.navigation.internal.sn;

import com.google.android.libraries.geo.mapcore.api.model.z;
import com.google.android.libraries.navigation.internal.di.ad;
import com.google.android.libraries.navigation.internal.ya.al;

/* JADX INFO: loaded from: classes4.dex */
public class v extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f35919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.acr.y f35920b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.di.o f35921c;

    public v(com.google.android.libraries.navigation.internal.di.o oVar, boolean z6, com.google.android.libraries.navigation.internal.acr.y yVar) {
        this.f35921c = oVar;
        this.f35919a = z6;
    }

    public final float f() {
        return this.f35921c.o().f22602f;
    }

    public final z g() {
        return (z) al.c(this.f35921c.o().f22601e, this.f35921c.q());
    }

    public final String h() {
        ad adVar = this.f35921c.o().f22600d;
        if (adVar != null) {
            return adVar.f22594a;
        }
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.sn.s
    public final r i() {
        return r.REPORT_INCIDENT;
    }

    public final boolean j() {
        return this.f35921c.f22717o;
    }

    @Override // com.google.android.libraries.navigation.internal.sn.s
    public final boolean l() {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.sn.s
    public final boolean m() {
        return true;
    }
}
