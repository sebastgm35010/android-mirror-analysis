package com.google.android.libraries.navigation.internal.ow;

/* JADX INFO: loaded from: classes4.dex */
final class cl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.pf.ej f30508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f30509b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ cn f30510c;

    public cl(cn cnVar) {
        this.f30510c = cnVar;
    }

    final com.google.android.libraries.navigation.internal.ace.em a(com.google.android.libraries.navigation.internal.ace.dp dpVar) {
        com.google.android.libraries.navigation.internal.ya.ar.q(this.f30508a);
        com.google.android.libraries.navigation.internal.ps.ai aiVarA = this.f30510c.f30518e.a(dpVar, this.f30508a, this.f30509b);
        if (!aiVarA.q()) {
            return com.google.android.libraries.navigation.internal.ace.em.f11905a;
        }
        com.google.android.libraries.navigation.internal.ps.bv bvVar = aiVarA.f32390r;
        com.google.android.libraries.navigation.internal.ace.eh ehVar = (com.google.android.libraries.navigation.internal.ace.eh) com.google.android.libraries.navigation.internal.ace.em.f11905a.q();
        int iE = bvVar.e();
        if (!ehVar.f15117b.G()) {
            ehVar.x();
        }
        com.google.android.libraries.navigation.internal.ace.em emVar = (com.google.android.libraries.navigation.internal.ace.em) ehVar.f15117b;
        emVar.f11907b |= 1;
        emVar.f11908c = iE;
        int iF = bvVar.f();
        if (!ehVar.f15117b.G()) {
            ehVar.x();
        }
        com.google.android.libraries.navigation.internal.ace.em emVar2 = (com.google.android.libraries.navigation.internal.ace.em) ehVar.f15117b;
        emVar2.f11907b |= 2;
        emVar2.f11909d = iF;
        com.google.android.libraries.navigation.internal.ace.cf cfVar = (com.google.android.libraries.navigation.internal.ace.cf) com.google.android.libraries.navigation.internal.ace.ch.f11671a.q();
        int iG = bvVar.g();
        if (!cfVar.f15117b.G()) {
            cfVar.x();
        }
        com.google.android.libraries.navigation.internal.ace.ch chVar = (com.google.android.libraries.navigation.internal.ace.ch) cfVar.f15117b;
        chVar.f11673b |= 1;
        chVar.f11674c = iG;
        float fA = bvVar.a() * 100.0f;
        if (!cfVar.f15117b.G()) {
            cfVar.x();
        }
        com.google.android.libraries.navigation.internal.ace.ch chVar2 = (com.google.android.libraries.navigation.internal.ace.ch) cfVar.f15117b;
        chVar2.f11673b |= 4;
        chVar2.f11676e = (int) (fA + 0.5f);
        float fC = bvVar.c() * 1000.0f;
        if (!cfVar.f15117b.G()) {
            cfVar.x();
        }
        com.google.android.libraries.navigation.internal.ace.ch chVar3 = (com.google.android.libraries.navigation.internal.ace.ch) cfVar.f15117b;
        chVar3.f11673b |= 8;
        chVar3.f11677f = (int) (fC + 0.5f);
        float fB = bvVar.b() * 8.0f;
        if (!cfVar.f15117b.G()) {
            cfVar.x();
        }
        com.google.android.libraries.navigation.internal.ace.ch chVar4 = (com.google.android.libraries.navigation.internal.ace.ch) cfVar.f15117b;
        chVar4.f11673b |= 32;
        chVar4.f11678g = (int) (fB + 0.5f);
        int iD = bvVar.d();
        if (!cfVar.f15117b.G()) {
            cfVar.x();
        }
        com.google.android.libraries.navigation.internal.ace.ch chVar5 = (com.google.android.libraries.navigation.internal.ace.ch) cfVar.f15117b;
        chVar5.f11673b |= 2;
        chVar5.f11675d = iD;
        if (!ehVar.f15117b.G()) {
            ehVar.x();
        }
        com.google.android.libraries.navigation.internal.ace.em emVar3 = (com.google.android.libraries.navigation.internal.ace.em) ehVar.f15117b;
        com.google.android.libraries.navigation.internal.ace.ch chVar6 = (com.google.android.libraries.navigation.internal.ace.ch) cfVar.v();
        chVar6.getClass();
        emVar3.f11912g = chVar6;
        emVar3.f11907b |= 16;
        boolean zH = bvVar.h();
        if (!ehVar.f15117b.G()) {
            ehVar.x();
        }
        com.google.android.libraries.navigation.internal.ace.em emVar4 = (com.google.android.libraries.navigation.internal.ace.em) ehVar.f15117b;
        emVar4.f11907b |= 512;
        emVar4.f11917l = zH;
        return (com.google.android.libraries.navigation.internal.ace.em) ehVar.v();
    }
}
