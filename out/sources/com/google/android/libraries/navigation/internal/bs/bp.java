package com.google.android.libraries.navigation.internal.bs;

import com.google.android.libraries.navigation.internal.aco.ht;
import com.google.android.libraries.navigation.internal.aco.hy;
import com.google.android.libraries.navigation.internal.aco.hz;
import com.google.android.libraries.navigation.internal.aco.id;
import com.google.android.libraries.navigation.internal.aco.jm;

/* JADX INFO: loaded from: classes4.dex */
public final class bp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final hz f21061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21062b;

    public bp(hz hzVar, int i7) {
        this.f21061a = hzVar;
        this.f21062b = i7;
    }

    public final int a() {
        return this.f21061a.f14122d.size();
    }

    public final bn b(int i7, int i8, int i9) {
        com.google.android.libraries.navigation.internal.ya.ar.a(i7 >= 0);
        com.google.android.libraries.navigation.internal.ya.ar.a(i7 < a());
        bm bmVarA = bw.a((ht) this.f21061a.f14122d.get(i7), i8, null, null);
        bmVarA.f21013g = i9;
        bmVarA.f21030x = this;
        return new bn(bmVarA);
    }

    public final com.google.android.libraries.navigation.internal.aco.bq c() {
        id idVar = this.f21061a.f14121c;
        if (idVar == null) {
            idVar = id.f14135a;
        }
        com.google.android.libraries.navigation.internal.aco.p pVar = idVar.f14146k;
        if (pVar == null) {
            pVar = com.google.android.libraries.navigation.internal.aco.p.f14517a;
        }
        com.google.android.libraries.navigation.internal.aco.bq bqVar = pVar.f14521d;
        return bqVar == null ? com.google.android.libraries.navigation.internal.aco.bq.f13482a : bqVar;
    }

    public final com.google.android.libraries.navigation.internal.aco.bs d() {
        id idVar = this.f21061a.f14121c;
        if (idVar == null) {
            idVar = id.f14135a;
        }
        com.google.android.libraries.navigation.internal.aco.p pVar = idVar.f14146k;
        if (pVar == null) {
            pVar = com.google.android.libraries.navigation.internal.aco.p.f14517a;
        }
        com.google.android.libraries.navigation.internal.aco.bs bsVar = pVar.f14520c;
        return bsVar == null ? com.google.android.libraries.navigation.internal.aco.bs.f13489a : bsVar;
    }

    public final ht e(int i7) {
        return (ht) this.f21061a.f14122d.get(i7);
    }

    public final hy f() {
        hy hyVar = this.f21061a.f14124f;
        return hyVar == null ? hy.f14114a : hyVar;
    }

    public final id g() {
        id idVar = this.f21061a.f14121c;
        return idVar == null ? id.f14135a : idVar;
    }

    public final jm h() {
        jm jmVar = this.f21061a.f14123e;
        return jmVar == null ? jm.f14271a : jmVar;
    }

    public final boolean i() {
        id idVar = this.f21061a.f14121c;
        if (idVar == null) {
            idVar = id.f14135a;
        }
        com.google.android.libraries.navigation.internal.aco.p pVar = idVar.f14146k;
        if (pVar == null) {
            pVar = com.google.android.libraries.navigation.internal.aco.p.f14517a;
        }
        return (pVar.f14519b & 2) != 0;
    }

    public final boolean j() {
        return (this.f21061a.f14120b & 8) != 0;
    }
}
