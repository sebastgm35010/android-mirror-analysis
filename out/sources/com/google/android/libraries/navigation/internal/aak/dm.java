package com.google.android.libraries.navigation.internal.aak;

import android.graphics.Bitmap;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.PatternItem;
import com.google.android.libraries.navigation.internal.aaf.gb;
import com.google.android.libraries.navigation.internal.aaf.gc;
import com.google.android.libraries.navigation.internal.aaf.gz;
import com.google.android.libraries.navigation.internal.aaf.hp;
import com.google.android.libraries.navigation.internal.ace.fb;
import com.google.android.libraries.navigation.internal.ace.fd;
import com.google.android.libraries.navigation.internal.ace.fe;
import com.google.android.libraries.navigation.internal.ace.ff;
import com.google.android.libraries.navigation.internal.ace.fg;
import com.google.android.libraries.navigation.internal.ace.hy;
import com.google.android.libraries.navigation.internal.ace.hz;
import com.google.android.libraries.navigation.internal.ace.jn;
import com.google.android.libraries.navigation.internal.afa.fc;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.go;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class dm extends com.google.android.libraries.navigation.internal.nu.ao implements gb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final com.google.android.libraries.navigation.internal.nu.y f7487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final gc f7488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final cu f7489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @VisibleForTesting
    boolean f7490d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    @VisibleForTesting
    com.google.android.libraries.navigation.internal.nu.r f7491e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @VisibleForTesting
    final List f7492f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    @VisibleForTesting
    final List f7493g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f7494h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f7495i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    private final h f7496j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final h f7497k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NonNull
    private final Executor f7498l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f7499m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NonNull
    private final c f7500n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final f f7501o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final com.google.android.libraries.navigation.internal.nw.h f7502p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final fb f7503q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final List f7504r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final List f7505s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f7506t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NonNull
    private final List f7507u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ow.bg f7508v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ow.bf f7509w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ow.bf f7510x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ow.bf f7511y;

    public dm(float f7, @NonNull com.google.android.libraries.navigation.internal.nu.y yVar, @NonNull gc gcVar, @NonNull com.google.android.libraries.navigation.internal.nw.h hVar, int i7) {
        Executor executorA = com.google.android.libraries.navigation.internal.aad.ah.a();
        c cVarH = c.h();
        f fVar = f.f7530a;
        cu cuVar = cu.f7421b;
        this.f7491e = null;
        this.f7492f = new ArrayList();
        this.f7506t = false;
        this.f7495i = f7;
        com.google.android.libraries.navigation.internal.aad.s.k(yVar, "phoenixGoogleMap");
        this.f7487a = yVar;
        this.f7488b = gcVar;
        this.f7498l = executorA;
        this.f7499m = i7;
        com.google.android.libraries.navigation.internal.aad.s.k(cVarH, "capProviderPhoenix");
        this.f7500n = cVarH;
        this.f7501o = fVar;
        com.google.android.libraries.navigation.internal.aad.s.k(cuVar, "multiZoomStyleFactoryPhoenix");
        this.f7489c = cuVar;
        com.google.android.libraries.navigation.internal.aad.s.k(hVar, "clientRenderOpFactory");
        this.f7502p = hVar;
        com.google.android.libraries.navigation.internal.ow.bg bgVarO = yVar.o();
        this.f7508v = bgVarO;
        this.f7505s = new ArrayList();
        this.f7509w = bgVarO.e();
        this.f7510x = bgVarO.e();
        this.f7511y = bgVarO.e();
        this.f7490d = false;
        this.f7503q = (fb) fe.f12014a.q();
        this.f7504r = new ArrayList();
        this.f7507u = new ArrayList();
        this.f7493g = new ArrayList();
        this.f7494h = new ArrayList();
        this.f7496j = new h(i7, 1, this, yVar, hVar);
        this.f7497k = new h(i7, 2, this, yVar, hVar);
    }

    private final void g() {
        if (this.f7490d) {
            return;
        }
        final ArrayList arrayList = new ArrayList();
        for (int i7 = 0; i7 < this.f7494h.size(); i7++) {
            arrayList.add(i7, Integer.valueOf(((com.google.android.libraries.navigation.internal.nu.an) this.f7494h.get(i7)).a()));
        }
        n();
        f(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aak.dj
            @Override // java.lang.Runnable
            public final void run() {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    dm dmVar = this.f7482a;
                    dmVar.f7489c.d(dmVar.f7487a, ((Integer) it.next()).intValue());
                }
            }
        });
    }

    private final void h() {
        boolean zN = this.f7488b.N();
        if (com.google.android.libraries.navigation.internal.aeo.d.f()) {
            for (com.google.android.libraries.navigation.internal.nu.p pVar : this.f7492f) {
                if (zN) {
                    pVar.o(this);
                } else {
                    pVar.k();
                }
            }
        } else {
            com.google.android.libraries.navigation.internal.nu.r rVar = this.f7491e;
            if (rVar != null) {
                if (zN) {
                    rVar.o(this);
                    zN = true;
                } else {
                    rVar.k();
                    zN = false;
                }
            }
        }
        this.f7496j.e(zN);
        this.f7497k.e(zN);
    }

    private final void i() {
        boolean zE = this.f7488b.J().e();
        this.f7496j.g(zE);
        this.f7497k.g(zE);
    }

    private final void j() {
        this.f7497k.d(this.f7488b.H());
    }

    private final void k() {
        int iF = this.f7488b.F();
        if (iF == 0) {
            fb fbVar = this.f7503q;
            int i7 = com.google.android.libraries.navigation.internal.ace.cz.f11753b;
            if (!fbVar.f15117b.G()) {
                fbVar.x();
            }
            fe feVar = (fe) fbVar.f15117b;
            fe feVar2 = fe.f12014a;
            int i8 = i7 - 1;
            if (i7 == 0) {
                throw null;
            }
            feVar.f12023i = i8;
            feVar.f12016b |= 16;
            return;
        }
        if (iF == 1) {
            fb fbVar2 = this.f7503q;
            int i9 = com.google.android.libraries.navigation.internal.ace.cz.f11752a;
            if (!fbVar2.f15117b.G()) {
                fbVar2.x();
            }
            fe feVar3 = (fe) fbVar2.f15117b;
            fe feVar4 = fe.f12014a;
            int i10 = i9 - 1;
            if (i9 == 0) {
                throw null;
            }
            feVar3.f12023i = i10;
            feVar3.f12016b |= 16;
            return;
        }
        if (iF != 2) {
            fb fbVar3 = this.f7503q;
            int i11 = com.google.android.libraries.navigation.internal.ace.cz.f11753b;
            if (!fbVar3.f15117b.G()) {
                fbVar3.x();
            }
            fe feVar5 = (fe) fbVar3.f15117b;
            fe feVar6 = fe.f12014a;
            int i12 = i11 - 1;
            if (i11 == 0) {
                throw null;
            }
            feVar5.f12023i = i12;
            feVar5.f12016b |= 16;
            return;
        }
        fb fbVar4 = this.f7503q;
        int i13 = com.google.android.libraries.navigation.internal.ace.cz.f11754c;
        if (!fbVar4.f15117b.G()) {
            fbVar4.x();
        }
        fe feVar7 = (fe) fbVar4.f15117b;
        fe feVar8 = fe.f12014a;
        int i14 = i13 - 1;
        if (i13 == 0) {
            throw null;
        }
        feVar7.f12023i = i14;
        feVar7.f12016b |= 16;
    }

    private final void l() {
        dl dlVar;
        this.f7488b.L(this.f7504r, this.f7507u);
        List list = this.f7504r;
        dl dlVar2 = null;
        if (list.size() >= 2) {
            int i7 = 0;
            LatLng latLng = null;
            while (true) {
                if (i7 >= list.size()) {
                    dlVar = null;
                    break;
                }
                LatLng latLng2 = (LatLng) list.get(i7);
                if (latLng != null && latLng2 != null && !com.google.android.libraries.navigation.internal.aad.r.a(latLng, latLng2)) {
                    dlVar = new dl(latLng, latLng2);
                    break;
                } else {
                    i7++;
                    if (latLng == null) {
                        latLng = latLng2;
                    }
                }
            }
        } else {
            dlVar = null;
            break;
        }
        List list2 = this.f7504r;
        if (list2.size() >= 2) {
            int size = list2.size() - 1;
            LatLng latLng3 = null;
            while (size >= 0) {
                LatLng latLng4 = (LatLng) list2.get(size);
                if (latLng3 != null && latLng4 != null && !com.google.android.libraries.navigation.internal.aad.r.a(latLng3, latLng4)) {
                    dlVar2 = new dl(latLng4, latLng3);
                    break;
                } else {
                    size--;
                    if (latLng3 == null) {
                        latLng3 = latLng4;
                    }
                }
            }
        }
        if (dlVar == null || this.f7504r.size() < 2 || ((LatLng) this.f7504r.get(0)).equals(go.d(this.f7504r))) {
            this.f7496j.b();
            this.f7497k.b();
            return;
        }
        h hVar = this.f7496j;
        LatLng latLng5 = dlVar.f7486b;
        LatLng latLng6 = dlVar.f7485a;
        hVar.f(latLng6, com.google.android.libraries.navigation.internal.aaf.bw.c(latLng5, latLng6));
        h hVar2 = this.f7497k;
        LatLng latLng7 = dlVar2.f7486b;
        hVar2.f(latLng7, com.google.android.libraries.navigation.internal.aaf.bw.c(dlVar2.f7485a, latLng7));
    }

    private final void m() {
        this.f7496j.d(this.f7488b.I());
    }

    private final void n() {
        Bitmap bitmapE;
        com.google.android.libraries.navigation.internal.nu.an anVarD;
        this.f7493g.clear();
        this.f7493g.addAll(this.f7488b.K());
        this.f7494h.clear();
        int i7 = 0;
        int i8 = 0;
        while (i8 < this.f7493g.size()) {
            hp hpVar = (hp) this.f7493g.get(i8);
            hy hyVar = (hy) hz.f12260a.q();
            int iA = this.f7501o.a(hpVar.a(), this.f7495i);
            if (!hyVar.f15117b.G()) {
                hyVar.x();
            }
            hz hzVar = (hz) hyVar.f15117b;
            hzVar.f12262b |= 8;
            hzVar.f12265e = iA;
            Pair pairA = hpVar.f6929a.a();
            int iIntValue = ((Integer) pairA.first).intValue();
            if (!hyVar.f15117b.G()) {
                hyVar.x();
            }
            hz hzVar2 = (hz) hyVar.f15117b;
            hzVar2.f12262b |= 1;
            hzVar2.f12263c = iIntValue;
            if (!((Integer) pairA.first).equals(pairA.second)) {
                int iIntValue2 = ((Integer) pairA.second).intValue();
                if (!hyVar.f15117b.G()) {
                    hyVar.x();
                }
                hz hzVar3 = (hz) hyVar.f15117b;
                hzVar3.f12262b |= 4;
                hzVar3.f12264d = iIntValue2;
            }
            if (((hp) this.f7493g.get(i8)).e()) {
                if (i8 == 0) {
                    bitmapE = this.f7500n.e(this.f7488b.I().a());
                    i8 = i7;
                } else {
                    bitmapE = null;
                }
                Bitmap bitmapE2 = i8 == this.f7493g.size() + (-1) ? this.f7500n.e(this.f7488b.H().a()) : null;
                gz gzVar = ((hp) this.f7493g.get(i8)).f6930b;
                List list = this.f7494h;
                gz gzVar2 = ((hp) this.f7493g.get(i8)).f6930b;
                Bitmap bitmap = gzVar2 == null ? null : gzVar2.f6859b;
                if (gzVar != null && gzVar.f6858a.a() && bitmap != null) {
                    cu cuVar = this.f7489c;
                    com.google.android.libraries.navigation.internal.nu.y yVar = this.f7487a;
                    float fE = this.f7488b.E();
                    com.google.android.libraries.navigation.internal.aad.s.k(yVar, "phoenixGoogleMap");
                    hz hzVar4 = (hz) hyVar.v();
                    ArrayList arrayList = new ArrayList();
                    com.google.android.libraries.navigation.internal.adh.bb bbVar = (com.google.android.libraries.navigation.internal.adh.bb) hzVar4.H(5);
                    bbVar.z(hzVar4);
                    hy hyVar2 = (hy) bbVar;
                    if (!hyVar2.f15117b.G()) {
                        hyVar2.x();
                    }
                    com.google.android.libraries.navigation.internal.adh.bi biVar = hyVar2.f15117b;
                    hz hzVar5 = (hz) biVar;
                    hzVar5.f12262b |= 1;
                    hzVar5.f12263c = -1;
                    if (!biVar.G()) {
                        hyVar2.x();
                    }
                    hz hzVar6 = (hz) hyVar2.f15117b;
                    hzVar6.f12262b |= 4;
                    hzVar6.f12264d = -1;
                    arrayList.add(new com.google.android.libraries.navigation.internal.nu.b((hz) hyVar2.v(), bitmap, bitmapE, bitmapE2));
                    anVarD = yVar.e().e(cuVar.f7422c.b(fE), arrayList);
                } else if (this.f7488b.O() == null || !this.f7488b.D()) {
                    cu cuVar2 = this.f7489c;
                    com.google.android.libraries.navigation.internal.nu.y yVar2 = this.f7487a;
                    float fE2 = this.f7488b.E();
                    com.google.android.libraries.navigation.internal.aad.s.k(yVar2, "phoenixGoogleMap");
                    hz hzVar7 = (hz) hyVar.v();
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(new com.google.android.libraries.navigation.internal.nu.b(hzVar7, null, bitmapE, bitmapE2));
                    if (bitmap != null) {
                        com.google.android.libraries.navigation.internal.adh.bb bbVar2 = (com.google.android.libraries.navigation.internal.adh.bb) hzVar7.H(5);
                        bbVar2.z(hzVar7);
                        hy hyVar3 = (hy) bbVar2;
                        if (!hyVar3.f15117b.G()) {
                            hyVar3.x();
                        }
                        com.google.android.libraries.navigation.internal.adh.bi biVar2 = hyVar3.f15117b;
                        hz hzVar8 = (hz) biVar2;
                        hzVar8.f12262b |= 1;
                        hzVar8.f12263c = -1;
                        if (!biVar2.G()) {
                            hyVar3.x();
                        }
                        hz hzVar9 = (hz) hyVar3.f15117b;
                        hzVar9.f12262b |= 4;
                        hzVar9.f12264d = -1;
                        arrayList2.add(new com.google.android.libraries.navigation.internal.nu.b((hz) hyVar3.v(), bitmap, bitmapE, bitmapE2));
                    }
                    anVarD = yVar2.e().d(cuVar2.f7422c.b(fE2), arrayList2);
                } else {
                    cu cuVar3 = this.f7489c;
                    com.google.android.libraries.navigation.internal.nu.y yVar3 = this.f7487a;
                    gc gcVar = this.f7488b;
                    PatternItem[] patternItemArrO = gcVar.O();
                    float fA = gcVar.J().a();
                    float f7 = this.f7495i;
                    float fE3 = this.f7488b.E();
                    com.google.android.libraries.navigation.internal.nw.c cVar = new com.google.android.libraries.navigation.internal.nw.c(fA, f7);
                    com.google.android.libraries.navigation.internal.aad.s.k(yVar3, "phoenixGoogleMap");
                    com.google.android.libraries.navigation.internal.aad.s.k(patternItemArrO, "patternItems");
                    f fVar = cuVar3.f7422c;
                    com.google.android.libraries.navigation.internal.aad.s.k(fVar, "conversionUtilsPhoenix");
                    hz hzVar10 = (hz) hyVar.v();
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(new com.google.android.libraries.navigation.internal.nu.b((hz) hyVar.v(), cu.c(patternItemArrO, cVar), bitmapE, bitmapE2));
                    if (bitmap != null) {
                        com.google.android.libraries.navigation.internal.adh.bb bbVar3 = (com.google.android.libraries.navigation.internal.adh.bb) hzVar10.H(5);
                        bbVar3.z(hzVar10);
                        hy hyVar4 = (hy) bbVar3;
                        if (!hyVar4.f15117b.G()) {
                            hyVar4.x();
                        }
                        com.google.android.libraries.navigation.internal.adh.bi biVar3 = hyVar4.f15117b;
                        hz hzVar11 = (hz) biVar3;
                        hzVar11.f12262b |= 1;
                        hzVar11.f12263c = -1;
                        if (!biVar3.G()) {
                            hyVar4.x();
                        }
                        hz hzVar12 = (hz) hyVar4.f15117b;
                        hzVar12.f12262b |= 4;
                        hzVar12.f12264d = -1;
                        arrayList3.add(new com.google.android.libraries.navigation.internal.nu.b((hz) hyVar4.v(), bitmap, bitmapE, bitmapE2));
                    }
                    anVarD = yVar3.e().d(fVar.b(fE3), arrayList3);
                }
                list.add(anVarD);
            } else {
                List list2 = this.f7494h;
                cu cuVar4 = this.f7489c;
                com.google.android.libraries.navigation.internal.nu.y yVar4 = this.f7487a;
                float fE4 = this.f7488b.E();
                com.google.android.libraries.navigation.internal.aad.s.k(yVar4, "phoenixGoogleMap");
                if (!hyVar.f15117b.G()) {
                    hyVar.x();
                }
                hz hzVar13 = (hz) hyVar.f15117b;
                hzVar13.f12262b |= 1;
                hzVar13.f12263c = i7;
                list2.add(yVar4.e().d(cuVar4.f7422c.b(fE4), er.q(new com.google.android.libraries.navigation.internal.nu.b((hz) hyVar.v(), cu.f7420a, null, null))));
            }
            i8++;
            i7 = 0;
        }
    }

    private final void o() {
        float fA = this.f7488b.J().a();
        this.f7496j.h(fA);
        this.f7497k.h(fA);
    }

    private final void p() {
        this.f7496j.i(this.f7488b.E());
        this.f7497k.i(this.f7488b.E());
    }

    @Override // com.google.android.libraries.navigation.internal.nu.ap
    public final /* bridge */ /* synthetic */ void D(Object obj) {
        this.f7498l.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aak.di
            @Override // java.lang.Runnable
            public final void run() {
                dm dmVar = this.f7481a;
                if (dmVar.f7490d || !dmVar.f7488b.N()) {
                    return;
                }
                dmVar.f7488b.M();
            }
        });
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.gb
    public final void b(int i7) {
        if (this.f7490d) {
            return;
        }
        if (i7 == 0) {
            l();
            if (this.f7488b.l().isEmpty()) {
                f(null);
                return;
            } else {
                g();
                return;
            }
        }
        if (i7 == 3) {
            o();
            g();
            return;
        }
        if (i7 != 4) {
            switch (i7) {
                case 6:
                    break;
                case 7:
                    p();
                    g();
                    return;
                case 8:
                    m();
                    g();
                    return;
                case 9:
                    j();
                    g();
                    return;
                case 10:
                    k();
                    f(null);
                    return;
                case 11:
                    g();
                    return;
                case 12:
                    h();
                    return;
                case 13:
                    l();
                    g();
                    return;
                default:
                    throw new IllegalArgumentException(com.google.android.libraries.navigation.internal.b.b.j(i7, "Invalid notifyPropertyUpdated(", ")"));
            }
        }
        i();
        g();
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.gb
    public final void c() {
        if (this.f7490d) {
            return;
        }
        this.f7496j.c();
        this.f7497k.c();
        this.f7491e = null;
        this.f7509w.c(null);
        this.f7492f.clear();
        Iterator it = this.f7505s.iterator();
        while (it.hasNext()) {
            ((com.google.android.libraries.navigation.internal.ow.bf) it.next()).c(null);
        }
        this.f7510x.c(null);
        this.f7511y.c(null);
        this.f7508v.d(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aak.dk
            @Override // java.lang.Runnable
            public final void run() {
                int i7 = 0;
                while (true) {
                    dm dmVar = this.f7484a;
                    if (i7 >= dmVar.f7494h.size()) {
                        return;
                    }
                    dmVar.f7489c.d(dmVar.f7487a, ((com.google.android.libraries.navigation.internal.nu.an) dmVar.f7494h.get(i7)).a());
                    i7++;
                }
            }
        });
        this.f7490d = true;
    }

    final List d() {
        e();
        int size = this.f7504r.size();
        double[] dArr = new double[size + size];
        for (int i7 = 0; i7 < this.f7504r.size(); i7++) {
            int i8 = i7 + i7;
            dArr[i8] = ((LatLng) this.f7504r.get(i7)).latitude;
            dArr[i8 + 1] = ((LatLng) this.f7504r.get(i7)).longitude;
        }
        if (this.f7507u.isEmpty()) {
            com.google.android.libraries.navigation.internal.nu.an anVar = (com.google.android.libraries.navigation.internal.nu.an) go.e(this.f7494h);
            fe feVar = (fe) this.f7503q.f15117b;
            int i9 = feVar.f12029o;
            int i10 = feVar.f12030p;
            int iA = fd.a(feVar.f12021g);
            if (iA == 0) {
                iA = fd.f12009b;
            }
            int i11 = iA;
            int iA2 = fd.a(((fe) this.f7503q.f15117b).f12022h);
            if (iA2 == 0) {
                iA2 = fd.f12009b;
            }
            int i12 = iA2;
            int iA3 = com.google.android.libraries.navigation.internal.ace.cz.a(((fe) this.f7503q.f15117b).f12023i);
            if (iA3 == 0) {
                iA3 = com.google.android.libraries.navigation.internal.ace.cz.f11752a;
            }
            return er.q(com.google.android.libraries.navigation.internal.nw.h.g(dArr, anVar, i9, i10, i11, i12, iA3));
        }
        int size2 = this.f7507u.size();
        int[] iArr = new int[size2];
        for (int i13 = 0; i13 < size2; i13++) {
            iArr[i13] = ((Integer) this.f7507u.get(i13)).intValue();
        }
        List list = this.f7494h;
        fe feVar2 = (fe) this.f7503q.f15117b;
        int i14 = feVar2.f12029o;
        int i15 = feVar2.f12030p;
        int iA4 = fd.a(feVar2.f12021g);
        if (iA4 == 0) {
            iA4 = fd.f12009b;
        }
        int i16 = iA4;
        int iA5 = fd.a(((fe) this.f7503q.f15117b).f12022h);
        if (iA5 == 0) {
            iA5 = fd.f12009b;
        }
        int i17 = iA5;
        int iA6 = com.google.android.libraries.navigation.internal.ace.cz.a(((fe) this.f7503q.f15117b).f12023i);
        if (iA6 == 0) {
            iA6 = com.google.android.libraries.navigation.internal.ace.cz.f11752a;
        }
        return com.google.android.libraries.navigation.internal.nw.h.h(dArr, iArr, list, new ArrayList(), i14, i15, i16, i17, iA6, 0.0f);
    }

    public final void e() {
        synchronized (this) {
            try {
                if (this.f7506t) {
                    return;
                }
                this.f7506t = true;
                fb fbVar = this.f7503q;
                int i7 = fd.f12012e;
                if (!fbVar.f15117b.G()) {
                    fbVar.x();
                }
                fe feVar = (fe) fbVar.f15117b;
                fe feVar2 = fe.f12014a;
                int i8 = i7 - 1;
                if (i7 == 0) {
                    throw null;
                }
                feVar.f12021g = i8;
                feVar.f12016b |= 4;
                fb fbVar2 = this.f7503q;
                if (!fbVar2.f15117b.G()) {
                    fbVar2.x();
                }
                fe feVar3 = (fe) fbVar2.f15117b;
                int i9 = i7 - 1;
                if (i7 == 0) {
                    throw null;
                }
                feVar3.f12022h = i9;
                feVar3.f12016b |= 8;
                fb fbVar3 = this.f7503q;
                int i10 = this.f7499m;
                if (!fbVar3.f15117b.G()) {
                    fbVar3.x();
                }
                fe feVar4 = (fe) fbVar3.f15117b;
                feVar4.f12016b |= 1024;
                feVar4.f12029o = i10;
                l();
                k();
                i();
                o();
                p();
                n();
                m();
                j();
                h();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r12v0, types: [com.google.android.libraries.navigation.internal.nu.as, com.google.android.libraries.navigation.internal.ox.h] */
    public final void f(@Nullable Runnable runnable) {
        if (this.f7490d) {
            return;
        }
        if (com.google.android.libraries.navigation.internal.aeo.d.f()) {
            this.f7492f.clear();
            for (fe feVar : d()) {
                List list = this.f7492f;
                com.google.android.libraries.navigation.internal.nw.h hVar = this.f7502p;
                com.google.android.libraries.navigation.internal.adh.bb bbVar = (com.google.android.libraries.navigation.internal.adh.bb) feVar.H(5);
                bbVar.z(feVar);
                fb fbVar = (fb) bbVar;
                fbVar.E(com.google.android.libraries.navigation.internal.ps.aw.f32478e, Boolean.TRUE);
                list.add(((com.google.android.libraries.navigation.internal.ow.dp) hVar.f29670c).j((fe) fbVar.v(), jn.WORLD_ENCODING_LAT_LNG_DOUBLE, hVar.f29671d.i(), com.google.android.libraries.geo.mapcore.renderer.cc.CLIENT_INJECTED_DRAW_ORDER, fc.f19260a, true));
            }
        } else {
            com.google.android.libraries.navigation.internal.nw.h hVar2 = this.f7502p;
            List listD = d();
            ff ffVar = (ff) fg.f12033a.q();
            ffVar.c(listD);
            fg fgVar = (fg) ffVar.v();
            com.google.android.libraries.navigation.internal.nu.ai aiVar = hVar2.f29670c;
            com.google.android.libraries.navigation.internal.ow.dp dpVar = (com.google.android.libraries.navigation.internal.ow.dp) aiVar;
            Map map = dpVar.f30619c;
            ?? I = hVar2.f29671d.i();
            com.google.android.libraries.geo.mapcore.api.model.o oVar = (com.google.android.libraries.geo.mapcore.api.model.o) map.get(jn.WORLD_ENCODING_LAT_LNG_DOUBLE);
            this.f7491e = (oVar == null || I == 0) ? com.google.android.libraries.navigation.internal.ow.dp.f30616a : new com.google.android.libraries.navigation.internal.ow.az(aiVar, dpVar.f30618b, dpVar.f30620d, dpVar.f30624h, dpVar.f30622f, dpVar.f30621e, dpVar.f30623g.getResources().getDisplayMetrics().density, fgVar, null, I, oVar);
        }
        h();
        if (com.google.android.libraries.navigation.internal.aeo.d.f()) {
            List list2 = this.f7492f;
            List list3 = this.f7505s;
            int size = list2.size();
            int size2 = list3.size();
            while (size2 < size) {
                this.f7505s.add(this.f7508v.e());
                size2++;
            }
            while (size2 > size) {
                List list4 = this.f7505s;
                ((com.google.android.libraries.navigation.internal.ow.bf) list4.remove(list4.size() - 1)).a();
                size2--;
            }
            for (int i7 = 0; i7 < size; i7++) {
                ((com.google.android.libraries.navigation.internal.ow.bf) this.f7505s.get(i7)).c((com.google.android.libraries.navigation.internal.nu.p) this.f7492f.get(i7));
            }
        } else {
            this.f7509w.c(this.f7491e);
        }
        this.f7510x.c(this.f7496j.a());
        this.f7511y.c(this.f7497k.a());
        this.f7508v.d(runnable);
    }
}
