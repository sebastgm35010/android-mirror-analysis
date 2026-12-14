package com.google.android.libraries.navigation.internal.bs;

import com.google.android.libraries.navigation.internal.aco.ej;
import com.google.android.libraries.navigation.internal.aco.kg;
import com.google.android.libraries.navigation.internal.aco.ly;
import com.google.android.libraries.navigation.internal.aef.he;
import com.google.android.libraries.navigation.internal.aef.hi;
import com.google.android.libraries.navigation.internal.aef.hl;
import com.google.android.libraries.navigation.internal.aef.hp;
import com.google.android.libraries.navigation.internal.aef.ii;
import com.google.android.libraries.navigation.internal.aef.ij;
import com.google.android.libraries.navigation.internal.yc.em;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public final class ac {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ij f20879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hl f20880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f20881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final cb[] f20882d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.api.model.ak[] f20883e;

    public ac(ij ijVar) {
        this(ijVar, UUID.randomUUID().toString());
    }

    public static void n(ij ijVar) {
        com.google.android.libraries.navigation.internal.ya.ar.q(ijVar);
        com.google.android.libraries.navigation.internal.ya.ar.k(1 == (ijVar.f17218b & 1));
        hp hpVar = ijVar.f17219c;
        if (hpVar == null) {
            hpVar = hp.f17126a;
        }
        com.google.android.libraries.navigation.internal.ya.ar.k(1 == (hpVar.f17128b & 1));
    }

    private static boolean o(ij ijVar) {
        int iA = ii.a(ijVar.f17221e);
        if (iA == 0) {
            iA = ii.f17212a;
        }
        return iA == ii.f17214c;
    }

    public final int a() {
        for (int i7 = 0; i7 < this.f20880b.f17094d.size(); i7++) {
            if (((kg) this.f20880b.f17094d.get(i7)).f14355p) {
                return i7;
            }
        }
        return -1;
    }

    public final int b() {
        return this.f20880b.f17096f;
    }

    public final int c() {
        return this.f20880b.f17094d.size();
    }

    public final int d() {
        return this.f20880b.f17093c.size();
    }

    public final cb e(int i7) {
        if (i7 < 0) {
            return null;
        }
        cb[] cbVarArr = this.f20882d;
        if (cbVarArr.length <= i7) {
            return null;
        }
        return cbVarArr[i7];
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ac) && this.f20879a == ((ac) obj).f20879a;
    }

    public final com.google.android.libraries.geo.mapcore.api.model.ak f(cb cbVar) {
        if (!cbVar.j()) {
            return null;
        }
        int iA = cbVar.a();
        com.google.android.libraries.geo.mapcore.api.model.ak[] akVarArr = this.f20883e;
        if (iA >= akVarArr.length) {
            return null;
        }
        if (akVarArr[iA] == null) {
            he heVar = (he) this.f20880b.f17099i.get(iA);
            int iMin = Math.min(heVar.f17079c.size(), heVar.f17080d.size());
            int[] iArr = new int[iMin + iMin];
            com.google.android.libraries.geo.mapcore.api.model.z zVar = new com.google.android.libraries.geo.mapcore.api.model.z();
            int iD = 0;
            int iA2 = 0;
            for (int i7 = 0; i7 < iMin; i7++) {
                iD += heVar.f17079c.d(i7);
                iA2 = com.google.android.libraries.geo.mapcore.api.model.g.a(iA2, heVar.f17080d.d(i7));
                zVar.M(iD, iA2);
                int i8 = i7 + i7;
                iArr[i8] = zVar.f3783a;
                iArr[i8 + 1] = zVar.f3784b;
            }
            akVarArr[iA] = new com.google.android.libraries.geo.mapcore.api.model.ak(iArr, 0, 0, 0);
        }
        return this.f20883e[iA];
    }

    public final com.google.android.libraries.navigation.internal.aco.at g() {
        com.google.android.libraries.navigation.internal.aco.at atVarB = com.google.android.libraries.navigation.internal.aco.at.b(this.f20880b.f17097g);
        return atVarB == null ? com.google.android.libraries.navigation.internal.aco.at.SUCCESS : atVarB;
    }

    public final ly h(int i7) {
        return (ly) this.f20880b.f17093c.get(i7);
    }

    public final int hashCode() {
        return System.identityHashCode(this.f20879a);
    }

    public final hi i() {
        hi hiVar = this.f20880b.f17103m;
        return hiVar == null ? hi.f17083a : hiVar;
    }

    public final hp j() {
        hp hpVar = this.f20879a.f17219c;
        return hpVar == null ? hp.f17126a : hpVar;
    }

    public final String k() {
        hp hpVar = this.f20879a.f17219c;
        if (hpVar == null) {
            hpVar = hp.f17126a;
        }
        return hpVar.f17131e;
    }

    public final boolean l() {
        return (this.f20880b.f17092b & 2) != 0;
    }

    public final boolean m() {
        com.google.android.libraries.navigation.internal.aco.at atVarB = com.google.android.libraries.navigation.internal.aco.at.b(this.f20880b.f17097g);
        if (atVarB == null) {
            atVarB = com.google.android.libraries.navigation.internal.aco.at.SUCCESS;
        }
        return atVarB == com.google.android.libraries.navigation.internal.aco.at.SUCCESS;
    }

    public ac(ij ijVar, String str) {
        n(ijVar);
        this.f20879a = ijVar;
        hp hpVar = ijVar.f17219c;
        hl hlVar = (hpVar == null ? hp.f17126a : hpVar).f17129c;
        hlVar = hlVar == null ? hl.f17090a : hlVar;
        this.f20880b = hlVar;
        this.f20883e = new com.google.android.libraries.geo.mapcore.api.model.ak[hlVar.f17099i.size()];
        int size = hlVar.f17094d.size();
        cb[] cbVarArr = new cb[size];
        for (int i7 = 0; i7 < size; i7++) {
            cbVarArr[i7] = new cb((kg) hlVar.f17094d.get(i7), o(ijVar));
        }
        this.f20882d = cbVarArr;
        this.f20881c = str == null ? UUID.randomUUID().toString() : str;
        em emVar = new em();
        for (int i8 = 0; i8 < hlVar.f17098h.size(); i8++) {
            emVar.h(com.google.android.libraries.navigation.internal.bc.h.b((ej) hlVar.f17098h.get(i8)));
        }
        emVar.g();
    }
}
