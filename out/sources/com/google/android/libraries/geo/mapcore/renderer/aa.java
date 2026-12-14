package com.google.android.libraries.geo.mapcore.renderer;

import androidx.collection.ArrayMap;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class aa {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f4489c = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.geo.mapcore.renderer.aa");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ArrayDeque f4490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ag f4491b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ax f4492d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f4493e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f4494f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f4495g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ya.aa f4496h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final br f4497i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final eb f4498j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f4499k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f4500l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private bs f4501m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private bs f4502n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Map f4503o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private em f4504p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float[] f4505q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f4506r;

    public aa(int i7, int i8, com.google.android.libraries.navigation.internal.ya.aa aaVar, br brVar, eb ebVar, ax axVar, String str) {
        bs bsVar = bs.f4679a;
        this.f4501m = bsVar;
        this.f4502n = bsVar;
        this.f4490a = new ArrayDeque();
        this.f4504p = null;
        this.f4491b = null;
        this.f4506r = 1;
        this.f4503o = new ArrayMap();
        this.f4494f = i7;
        this.f4495g = i8;
        this.f4496h = aaVar;
        this.f4497i = brVar;
        this.f4498j = ebVar;
        this.f4492d = axVar;
        this.f4493e = str;
        this.f4505q = new float[i7 * i8];
    }

    private final void g() {
        if (this.f4499k == this.f4500l) {
            return;
        }
        ag agVar = this.f4491b;
        com.google.android.libraries.navigation.internal.ya.ar.q(agVar);
        Map map = this.f4503o;
        Integer numValueOf = Integer.valueOf(agVar.b());
        ab abVar = (ab) map.get(numValueOf);
        if (abVar == null) {
            abVar = (ab) this.f4496h.a(agVar);
            abVar.B(true);
            this.f4492d.c(abVar);
            this.f4503o.put(numValueOf, abVar);
        }
        int i7 = this.f4499k;
        int i8 = this.f4495g;
        int i9 = (i7 / i8) / 4;
        int i10 = ((this.f4500l - i7) / i8) / 4;
        z zVar = this.f4490a.isEmpty() ? new z() : (z) this.f4490a.pop();
        zVar.f5202a = this.f4504p;
        zVar.f5203b = i10 * 6;
        zVar.f5204c = i9 * 12;
        abVar.q().add(zVar);
        this.f4499k = this.f4500l;
    }

    public final com.google.android.libraries.navigation.internal.ya.an a(em emVar, ag agVar) {
        return b(emVar, agVar, 1);
    }

    public final com.google.android.libraries.navigation.internal.ya.an b(em emVar, ag agVar, int i7) {
        com.google.android.libraries.navigation.internal.ya.ar.k(this.f4506r == 1);
        int i8 = this.f4494f;
        int i9 = this.f4495g;
        int i10 = this.f4500l;
        if ((i8 * i9) - i10 < i9 * 4 * i7) {
            int i11 = (i10 / i9) + (i7 * 4);
            if (i11 > 65536) {
                ((com.google.android.libraries.navigation.internal.ye.h) f4489c.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 1270)).p("Too many labels, can't make label buffer any larger!");
                return com.google.android.libraries.navigation.internal.ya.a.f39427a;
            }
            int iMin = Math.min(Math.max(i8 + i8, i11), 65536);
            float[] fArrCopyOf = Arrays.copyOf(this.f4505q, i9 * iMin);
            this.f4494f = iMin;
            this.f4505q = fArrCopyOf;
            if (this.f4501m.b()) {
                this.f4497i.l(this.f4501m);
                this.f4501m = bs.f4679a;
            }
            if (this.f4502n.b()) {
                this.f4497i.l(this.f4502n);
                this.f4502n = bs.f4679a;
            }
        }
        this.f4506r = 2;
        if (this.f4504p != emVar || this.f4491b != agVar) {
            g();
        }
        this.f4504p = emVar;
        this.f4491b = agVar;
        return com.google.android.libraries.navigation.internal.ya.an.i(new y(this.f4505q, this.f4500l));
    }

    public final void c() {
        for (ab abVar : this.f4503o.values()) {
            if (abVar != null) {
                this.f4490a.addAll(abVar.q());
                abVar.q().clear();
            }
        }
        this.f4504p = null;
        this.f4491b = null;
        this.f4499k = 0;
        this.f4500l = 0;
    }

    public final void d() {
        g();
        if (!this.f4501m.b()) {
            com.google.android.libraries.navigation.internal.ya.ar.k(!this.f4501m.b());
            com.google.android.libraries.navigation.internal.ya.ar.k(!this.f4502n.b());
            int i7 = this.f4494f / 4;
            int i8 = i7 * 6;
            short[] sArr = new short[i8];
            for (int i9 = 0; i9 < i7; i9++) {
                int i10 = i9 * 6;
                int i11 = i9 * 4;
                sArr[i10] = (short) i11;
                short s6 = (short) (i11 + 3);
                sArr[i10 + 1] = s6;
                short s7 = (short) (i11 + 1);
                sArr[i10 + 2] = s7;
                sArr[i10 + 3] = s7;
                sArr[i10 + 4] = s6;
                sArr[i10 + 5] = (short) (i11 + 2);
            }
            bs bsVarD = this.f4497i.d(this.f4493e);
            this.f4502n = bsVarD;
            this.f4497i.i(bsVarD);
            this.f4497i.N(sArr, i8, 35048);
            int i12 = this.f4494f * this.f4495g * 4;
            bs bsVarF = this.f4497i.f(this.f4493e);
            this.f4501m = bsVarF;
            this.f4497i.k(bsVarF);
            this.f4497i.s(34962, i12, null, 35048);
        }
        this.f4497i.k(this.f4501m);
        this.f4497i.O(34962, 0, this.f4505q, this.f4500l);
        for (ab abVar : this.f4503o.values()) {
            if (abVar != null) {
                abVar.r(this.f4501m, this.f4502n, this.f4498j);
            }
        }
    }

    public final void e() {
        for (ak akVar : this.f4503o.values()) {
            if (akVar != null) {
                this.f4492d.m(akVar);
            }
        }
    }

    public final void f(y yVar) {
        com.google.android.libraries.navigation.internal.ya.ar.k(this.f4506r == 2);
        this.f4506r = 1;
        com.google.android.libraries.navigation.internal.ya.ar.b(yVar.f5201b >= this.f4500l, "Attempted to move ChunkBufferManager cursor backwards");
        com.google.android.libraries.navigation.internal.ya.ar.b(yVar.f5201b <= this.f4505q.length, "Attempted to move ChunkBufferManager cursor out of bounds");
        this.f4500l = yVar.f5201b;
    }
}
