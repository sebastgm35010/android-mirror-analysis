package com.google.android.libraries.navigation.internal.aak;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.PatternItem;
import com.google.android.libraries.navigation.internal.aaf.fq;
import com.google.android.libraries.navigation.internal.aaf.fz;
import com.google.android.libraries.navigation.internal.ace.gh;
import com.google.android.libraries.navigation.internal.ace.gi;
import com.google.android.libraries.navigation.internal.ace.hy;
import com.google.android.libraries.navigation.internal.ace.hz;
import com.google.android.libraries.navigation.internal.ace.jn;
import com.google.android.libraries.navigation.internal.yc.er;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class dh extends com.google.android.libraries.navigation.internal.nu.ao implements fq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @VisibleForTesting
    static final jn f7463a = jn.WORLD_ENCODING_LAT_LNG_DOUBLE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final fz f7464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final com.google.android.libraries.navigation.internal.nu.y f7465c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final cu f7466d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final com.google.android.libraries.navigation.internal.aad.z f7467e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    @VisibleForTesting
    final com.google.android.libraries.navigation.internal.ace.an f7468f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @VisibleForTesting
    boolean f7469g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @VisibleForTesting
    boolean f7470h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f7471i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    private final f f7472j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final Executor f7473k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NonNull
    private final dg f7474l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f7475m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NonNull
    private final gh f7476n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final hy f7477o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final v f7478p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final List f7479q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final List f7480r;

    public dh(float f7, @NonNull com.google.android.libraries.navigation.internal.nu.y yVar, @NonNull fz fzVar, int i7) {
        v vVar = new v(yVar);
        Executor executorA = com.google.android.libraries.navigation.internal.aad.ah.a();
        f fVar = f.f7530a;
        cu cuVar = cu.f7421b;
        com.google.android.libraries.navigation.internal.aad.z zVar = com.google.android.libraries.navigation.internal.aad.z.f6127a;
        dg dgVar = dg.f7462a;
        this.f7471i = f7;
        com.google.android.libraries.navigation.internal.aad.s.k(yVar, "phoenixGoogleMap");
        this.f7465c = yVar;
        this.f7464b = fzVar;
        this.f7475m = i7;
        this.f7478p = vVar;
        this.f7473k = executorA;
        this.f7472j = fVar;
        com.google.android.libraries.navigation.internal.aad.s.k(cuVar, "multiZoomStyleFactoryPhoenix");
        this.f7466d = cuVar;
        com.google.android.libraries.navigation.internal.aad.s.k(zVar, "uiThreadChecker");
        this.f7467e = zVar;
        this.f7474l = dgVar;
        this.f7469g = false;
        this.f7470h = false;
        this.f7468f = (com.google.android.libraries.navigation.internal.ace.an) com.google.android.libraries.navigation.internal.ace.ao.f11484a.q();
        this.f7476n = (gh) gi.f12135a.q();
        this.f7477o = (hy) hz.f12260a.q();
        this.f7479q = new ArrayList();
        this.f7480r = new ArrayList();
    }

    @Nullable
    private final com.google.android.libraries.navigation.internal.nu.ap e() {
        if (this.f7464b.H()) {
            return this;
        }
        return null;
    }

    private final void f() {
        int iB;
        final int i7 = ((com.google.android.libraries.navigation.internal.ace.ao) this.f7468f.f15117b).f11493i;
        int iA = this.f7464b.J() ? this.f7464b.A() : 0;
        if (this.f7464b.K() != null) {
            cu cuVar = this.f7466d;
            com.google.android.libraries.navigation.internal.nu.y yVar = this.f7465c;
            fz fzVar = this.f7464b;
            hy hyVar = this.f7477o;
            float f7 = this.f7471i;
            PatternItem[] patternItemArrK = fzVar.K();
            float fY = fzVar.y();
            float fZ = fzVar.z();
            com.google.android.libraries.navigation.internal.aad.s.k(yVar, "phoenixGoogleMap");
            com.google.android.libraries.navigation.internal.aad.s.k(patternItemArrK, "patternItems");
            com.google.android.libraries.navigation.internal.aad.s.k(hyVar, "strokeStyleBuilder");
            com.google.android.libraries.navigation.internal.nw.c cVar = new com.google.android.libraries.navigation.internal.nw.c(fY, f7);
            com.google.android.libraries.navigation.internal.aad.s.k(yVar, "phoenixGoogleMap");
            com.google.android.libraries.navigation.internal.aad.s.k(patternItemArrK, "patternItems");
            com.google.android.libraries.navigation.internal.aad.s.k(hyVar, "strokeStyleBuilder");
            f fVar = cuVar.f7422c;
            com.google.android.libraries.navigation.internal.aad.s.k(fVar, "concl/versionUtilsPhoenix");
            com.google.android.libraries.navigation.internal.nu.au auVarE = yVar.e();
            int iB2 = fVar.b(fZ);
            com.google.android.libraries.navigation.internal.nu.an anVarD = auVarE.d(iB2, er.q(new com.google.android.libraries.navigation.internal.nu.b((hz) hyVar.v(), cu.c(patternItemArrK, cVar), null, null)));
            iB = ((com.google.android.libraries.navigation.internal.ow.dr) auVarE.b(iA, iB2, anVarD)).f30632e;
            auVarE.k(anVarD);
        } else {
            iB = this.f7466d.b(this.f7465c, this.f7477o, iA, this.f7464b.z());
        }
        com.google.android.libraries.navigation.internal.ace.an anVar = this.f7468f;
        if (!anVar.f15117b.G()) {
            anVar.x();
        }
        com.google.android.libraries.navigation.internal.ace.ao aoVar = (com.google.android.libraries.navigation.internal.ace.ao) anVar.f15117b;
        aoVar.f11486b |= 128;
        aoVar.f11493i = iB;
        this.f7478p.d((com.google.android.libraries.navigation.internal.ace.ao) this.f7468f.v(), f7463a, e(), 1.0f, new Runnable() { // from class: com.google.android.libraries.navigation.internal.aak.de
            @Override // java.lang.Runnable
            public final void run() {
                dh dhVar = this.f7459a;
                dhVar.f7466d.d(dhVar.f7465c, i7);
            }
        });
    }

    private final void g() {
        if (this.f7464b.I()) {
            gh ghVar = this.f7476n;
            if (!ghVar.f15117b.G()) {
                ghVar.x();
            }
            gi.d((gi) ghVar.f15117b);
            gh ghVar2 = this.f7476n;
            if (!ghVar2.f15117b.G()) {
                ghVar2.x();
            }
            gi giVar = (gi) ghVar2.f15117b;
            giVar.f12137b &= -9;
            giVar.f12145j = -1;
        } else {
            gh ghVar3 = this.f7476n;
            if (!ghVar3.f15117b.G()) {
                ghVar3.x();
            }
            gi.e((gi) ghVar3.f15117b);
            gh ghVar4 = this.f7476n;
            if (!ghVar4.f15117b.G()) {
                ghVar4.x();
            }
            gi giVar2 = (gi) ghVar4.f15117b;
            giVar2.f12137b &= -5;
            giVar2.f12143h = -1;
        }
        this.f7464b.E(this.f7479q);
        this.f7464b.D(this.f7480r);
        List list = this.f7479q;
        List list2 = this.f7480r;
        com.google.android.libraries.navigation.internal.aad.s.a(!list.isEmpty(), "Outline cannot be empty");
        ArrayList<List> arrayList = new ArrayList(list2.size() + 1);
        arrayList.add(list);
        arrayList.addAll(list2);
        int size = 0;
        for (List list3 : arrayList) {
            com.google.android.libraries.navigation.internal.aad.s.k(list3, arrayList.toString());
            size += list3.size();
        }
        double[] dArr = new double[size + size];
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        int i7 = 0;
        for (int i8 = 0; i8 < size2; i8++) {
            List<LatLng> list4 = (List) arrayList.get(i8);
            if (!list4.isEmpty()) {
                for (LatLng latLng : list4) {
                    dArr[i7] = latLng.latitude;
                    dArr[i7 + 1] = latLng.longitude;
                    i7 += 2;
                }
                arrayList2.add(Integer.valueOf(i7 / 2));
            }
        }
        e eVar = new e(dArr, arrayList2);
        gh ghVar5 = this.f7476n;
        com.google.android.libraries.navigation.internal.adh.x xVarB = com.google.android.libraries.navigation.internal.nw.k.b(eVar.f7528a);
        if (!ghVar5.f15117b.G()) {
            ghVar5.x();
        }
        gi giVar3 = (gi) ghVar5.f15117b;
        giVar3.f12137b |= 1;
        giVar3.f12138c = xVarB;
        gh ghVar6 = this.f7476n;
        int length = eVar.f7528a.length >> 1;
        if (!ghVar6.f15117b.G()) {
            ghVar6.x();
        }
        gi giVar4 = (gi) ghVar6.f15117b;
        giVar4.f12137b |= 2;
        giVar4.f12141f = length;
        gh ghVar7 = this.f7476n;
        if (!ghVar7.f15117b.G()) {
            ghVar7.x();
        }
        ((gi) ghVar7.f15117b).f12139d = com.google.android.libraries.navigation.internal.adh.bj.f15127a;
        gh ghVar8 = this.f7476n;
        List list5 = eVar.f7529b;
        if (!ghVar8.f15117b.G()) {
            ghVar8.x();
        }
        gi giVar5 = (gi) ghVar8.f15117b;
        com.google.android.libraries.navigation.internal.adh.bq bqVar = giVar5.f12139d;
        if (!bqVar.c()) {
            giVar5.f12139d = com.google.android.libraries.navigation.internal.adh.bi.w(bqVar);
        }
        com.google.android.libraries.navigation.internal.adh.b.n(list5, giVar5.f12139d);
        com.google.android.libraries.navigation.internal.ace.an anVar = this.f7468f;
        gh ghVar9 = this.f7476n;
        if (!anVar.f15117b.G()) {
            anVar.x();
        }
        com.google.android.libraries.navigation.internal.ace.ao aoVar = (com.google.android.libraries.navigation.internal.ace.ao) anVar.f15117b;
        gi giVar6 = (gi) ghVar9.v();
        com.google.android.libraries.navigation.internal.ace.ao aoVar2 = com.google.android.libraries.navigation.internal.ace.ao.f11484a;
        giVar6.getClass();
        aoVar.f11487c = giVar6;
        aoVar.f11486b |= 1;
    }

    private final void h() {
        int iB = this.f7464b.J() ? this.f7464b.B() : 0;
        hy hyVar = this.f7477o;
        if (!hyVar.f15117b.G()) {
            hyVar.x();
        }
        hz hzVar = (hz) hyVar.f15117b;
        hz hzVar2 = hz.f12260a;
        hzVar.f12262b |= 1;
        hzVar.f12263c = iB;
    }

    private final void i() {
        int iA = this.f7472j.a(this.f7464b.y(), this.f7471i);
        hy hyVar = this.f7477o;
        if (!hyVar.f15117b.G()) {
            hyVar.x();
        }
        hz hzVar = (hz) hyVar.f15117b;
        hz hzVar2 = hz.f12260a;
        hzVar.f12262b |= 8;
        hzVar.f12265e = iA;
    }

    private final void j() {
        int iC = this.f7464b.C();
        if (iC == 0) {
            com.google.android.libraries.navigation.internal.ace.an anVar = this.f7468f;
            int i7 = com.google.android.libraries.navigation.internal.ace.cz.f11753b;
            if (!anVar.f15117b.G()) {
                anVar.x();
            }
            com.google.android.libraries.navigation.internal.ace.ao aoVar = (com.google.android.libraries.navigation.internal.ace.ao) anVar.f15117b;
            com.google.android.libraries.navigation.internal.ace.ao aoVar2 = com.google.android.libraries.navigation.internal.ace.ao.f11484a;
            int i8 = i7 - 1;
            if (i7 == 0) {
                throw null;
            }
            aoVar.f11490f = i8;
            aoVar.f11486b |= 8;
            return;
        }
        if (iC == 1) {
            com.google.android.libraries.navigation.internal.ace.an anVar2 = this.f7468f;
            int i9 = com.google.android.libraries.navigation.internal.ace.cz.f11752a;
            if (!anVar2.f15117b.G()) {
                anVar2.x();
            }
            com.google.android.libraries.navigation.internal.ace.ao aoVar3 = (com.google.android.libraries.navigation.internal.ace.ao) anVar2.f15117b;
            com.google.android.libraries.navigation.internal.ace.ao aoVar4 = com.google.android.libraries.navigation.internal.ace.ao.f11484a;
            int i10 = i9 - 1;
            if (i9 == 0) {
                throw null;
            }
            aoVar3.f11490f = i10;
            aoVar3.f11486b |= 8;
            return;
        }
        if (iC != 2) {
            com.google.android.libraries.navigation.internal.ace.an anVar3 = this.f7468f;
            int i11 = com.google.android.libraries.navigation.internal.ace.cz.f11753b;
            if (!anVar3.f15117b.G()) {
                anVar3.x();
            }
            com.google.android.libraries.navigation.internal.ace.ao aoVar5 = (com.google.android.libraries.navigation.internal.ace.ao) anVar3.f15117b;
            com.google.android.libraries.navigation.internal.ace.ao aoVar6 = com.google.android.libraries.navigation.internal.ace.ao.f11484a;
            int i12 = i11 - 1;
            if (i11 == 0) {
                throw null;
            }
            aoVar5.f11490f = i12;
            aoVar5.f11486b |= 8;
            return;
        }
        com.google.android.libraries.navigation.internal.ace.an anVar4 = this.f7468f;
        int i13 = com.google.android.libraries.navigation.internal.ace.cz.f11754c;
        if (!anVar4.f15117b.G()) {
            anVar4.x();
        }
        com.google.android.libraries.navigation.internal.ace.ao aoVar7 = (com.google.android.libraries.navigation.internal.ace.ao) anVar4.f15117b;
        com.google.android.libraries.navigation.internal.ace.ao aoVar8 = com.google.android.libraries.navigation.internal.ace.ao.f11484a;
        int i14 = i13 - 1;
        if (i13 == 0) {
            throw null;
        }
        aoVar7.f11490f = i14;
        aoVar7.f11486b |= 8;
    }

    @Override // com.google.android.libraries.navigation.internal.nu.ap
    public final /* bridge */ /* synthetic */ void D(Object obj) {
        this.f7473k.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aak.df
            @Override // java.lang.Runnable
            public final void run() {
                dh dhVar = this.f7461a;
                dhVar.f7467e.a();
                if (dhVar.f7469g && !dhVar.f7470h && dhVar.f7464b.H()) {
                    dhVar.f7464b.F();
                }
            }
        });
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fq
    public final void b(int i7) {
        this.f7467e.a();
        com.google.android.libraries.navigation.internal.aad.s.d(this.f7469g, "init() should be called first");
        if (this.f7470h) {
            return;
        }
        switch (i7) {
            case 0:
            case 1:
            case 2:
                g();
                this.f7478p.b((com.google.android.libraries.navigation.internal.ace.ao) this.f7468f.v(), f7463a, e());
                return;
            case 3:
                i();
                f();
                return;
            case 4:
            case 6:
                h();
                f();
                return;
            case 5:
            case 7:
            case 11:
                f();
                return;
            case 8:
            case 9:
            default:
                throw new IllegalArgumentException(com.google.android.libraries.navigation.internal.b.b.j(i7, "Invalid notifyPropertyUpdated(", ")"));
            case 10:
                j();
                this.f7478p.b((com.google.android.libraries.navigation.internal.ace.ao) this.f7468f.v(), f7463a, e());
                return;
            case 12:
                this.f7478p.e(e());
                return;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.fq
    public final void c() {
        this.f7467e.a();
        com.google.android.libraries.navigation.internal.aad.s.d(this.f7469g, "init() should be called first");
        if (this.f7470h) {
            return;
        }
        this.f7466d.d(this.f7465c, ((com.google.android.libraries.navigation.internal.ace.ao) this.f7468f.f15117b).f11493i);
        this.f7478p.a();
        this.f7470h = true;
    }

    public final void d() {
        com.google.android.libraries.navigation.internal.aeo.d.q();
        this.f7467e.a();
        boolean z6 = this.f7469g;
        boolean z7 = false;
        if (!z6 && !this.f7470h) {
            z7 = true;
        }
        com.google.android.libraries.navigation.internal.aad.s.e(z7, "isInitialized=%s isRemoved=%s", Boolean.valueOf(z6), Boolean.valueOf(this.f7470h));
        com.google.android.libraries.navigation.internal.ace.an anVar = this.f7468f;
        int i7 = this.f7475m;
        if (!anVar.f15117b.G()) {
            anVar.x();
        }
        com.google.android.libraries.navigation.internal.ace.ao aoVar = (com.google.android.libraries.navigation.internal.ace.ao) anVar.f15117b;
        com.google.android.libraries.navigation.internal.ace.ao aoVar2 = com.google.android.libraries.navigation.internal.ace.ao.f11484a;
        aoVar.f11486b |= 512;
        aoVar.f11495k = i7;
        com.google.android.libraries.navigation.internal.ace.an anVar2 = this.f7468f;
        if (!anVar2.f15117b.G()) {
            anVar2.x();
        }
        com.google.android.libraries.navigation.internal.ace.ao aoVar3 = (com.google.android.libraries.navigation.internal.ace.ao) anVar2.f15117b;
        aoVar3.f11486b |= 4;
        aoVar3.f11489e = true;
        g();
        j();
        i();
        h();
        f();
        this.f7469g = true;
    }
}
