package com.google.android.libraries.navigation.internal.cr;

import com.google.android.libraries.navigation.internal.ace.ev;

/* JADX INFO: loaded from: classes4.dex */
public final class bp implements bl {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f21712b = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.cr.bp");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.cx.r f21713a;

    public bp(com.google.android.libraries.navigation.internal.cx.r rVar) {
        this.f21713a = rVar;
    }

    @Override // com.google.android.libraries.navigation.internal.cr.am
    public final void a(com.google.android.libraries.navigation.internal.nu.au auVar) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.cr.am
    public final cc b(ak akVar) {
        return new bk(this, akVar.f21638a, akVar.f21639b);
    }

    @Override // com.google.android.libraries.navigation.internal.cr.bl
    public final com.google.android.libraries.navigation.internal.nu.an c(com.google.android.libraries.navigation.internal.cy.ac acVar) {
        int iOrdinal = acVar.c().ordinal();
        com.google.android.libraries.navigation.internal.cx.r rVar = this.f21713a;
        switch (iOrdinal) {
            case 15:
                return rVar.f22271l;
            case 16:
                return rVar.f22272m;
            case 17:
                acVar.e();
                return rVar.a(null, rVar.f22260a, true);
            default:
                return rVar.f22260a;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.cr.bl
    public final com.google.android.libraries.navigation.internal.nu.an d(com.google.android.libraries.navigation.internal.cy.ac acVar) {
        int iOrdinal = acVar.c().ordinal();
        com.google.android.libraries.navigation.internal.cx.r rVar = this.f21713a;
        if (iOrdinal == 1) {
            return rVar.f22264e;
        }
        if (iOrdinal == 2) {
            return rVar.f22265f;
        }
        if (iOrdinal == 4) {
            return rVar.f22266g;
        }
        if (iOrdinal == 5) {
            return rVar.f22267h;
        }
        switch (iOrdinal) {
            case 15:
                return rVar.f22273n;
            case 16:
                return rVar.f22274o;
            case 17:
                acVar.e();
                return rVar.a(null, rVar.f22263d, false);
            default:
                return rVar.f22263d;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.cr.bl
    public final com.google.android.libraries.navigation.internal.nu.an e(com.google.android.libraries.navigation.internal.cy.ac acVar) {
        com.google.android.libraries.navigation.internal.cy.h hVar = (com.google.android.libraries.navigation.internal.cy.h) acVar;
        int iOrdinal = hVar.f22348a.ordinal();
        com.google.android.libraries.navigation.internal.cx.r rVar = this.f21713a;
        switch (iOrdinal) {
            case 15:
                return rVar.f22275p;
            case 16:
                return rVar.f22276q;
            case 17:
                ev evVar = hVar.f22349b;
                return rVar.a(null, rVar.f22262c, false);
            default:
                return rVar.f22262c;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.cr.bl
    public final com.google.android.libraries.navigation.internal.nu.an f(com.google.android.libraries.navigation.internal.cy.ac acVar) {
        int iOrdinal = acVar.c().ordinal();
        com.google.android.libraries.navigation.internal.cx.r rVar = this.f21713a;
        if (iOrdinal == 1 || iOrdinal == 2) {
            return rVar.f22268i;
        }
        if (iOrdinal == 4) {
            return rVar.f22269j;
        }
        if (iOrdinal == 5) {
            return rVar.f22270k;
        }
        switch (iOrdinal) {
            case 15:
                return rVar.f22277r;
            case 16:
                return rVar.f22278s;
            case 17:
                acVar.e();
                return rVar.a(null, rVar.f22261b, false);
            default:
                return rVar.f22261b;
        }
    }
}
