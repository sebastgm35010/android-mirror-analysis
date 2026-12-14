package com.google.android.libraries.geo.mapcore.api.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private aq f3744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3745c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private z[] f3746d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f3747e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f3750h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3743a = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f3748f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f3749g = new ArrayList();

    public d(aq aqVar) {
        int i7 = 0;
        this.f3744b = aqVar;
        aqVar.c();
        this.f3745c = 4;
        this.f3746d = new z[4];
        while (true) {
            z[] zVarArr = this.f3746d;
            if (i7 >= zVarArr.length) {
                return;
            }
            zVarArr[i7] = new z();
            i7++;
        }
    }

    private final void c(int i7, z zVar, long j7, boolean z6, float f7) {
        z zVarJ;
        z zVarJ2;
        boolean z7;
        if (i7 == this.f3745c) {
            if (z6) {
                if (this.f3750h == this.f3748f.size()) {
                    this.f3748f.add(new ai(16, 0, 0, 0));
                    this.f3749g.add(new c());
                }
                this.f3750h++;
            }
            ai aiVar = (ai) this.f3748f.get(this.f3750h - 1);
            if (aiVar.c(zVar) && this.f3747e) {
                c cVar = (c) this.f3749g.get(this.f3750h - 1);
                int i8 = cVar.f3742b;
                long[] jArr = cVar.f3741a;
                int length = jArr.length;
                if (i8 == length) {
                    cVar.f3741a = Arrays.copyOf(jArr, length + length);
                }
                long[] jArr2 = cVar.f3741a;
                int i9 = cVar.f3742b;
                cVar.f3742b = i9 + 1;
                jArr2[i9] = j7;
            }
            if (z6) {
                aiVar.f3629b = f7;
                return;
            }
            return;
        }
        if (i7 == 0) {
            zVarJ = this.f3744b.g();
            zVarJ2 = this.f3744b.j(0);
        } else {
            zVarJ = this.f3744b.j(i7 - 1);
            zVarJ2 = this.f3744b.j(i7);
        }
        if (aa.e(zVarJ, zVarJ2, zVar) >= 0) {
            int i10 = i7 + 1;
            if (z6) {
                z7 = true;
            } else {
                if (aa.e(zVarJ, zVarJ2, this.f3746d[i7]) < 0) {
                    z zVar2 = new z();
                    aa.h(zVarJ, zVarJ2, zVar, this.f3746d[i7], zVar2);
                    c(i10, zVar2, j7, true, f7 - zVar.h(zVar2));
                }
                z7 = false;
            }
            c(i10, zVar, j7, z7, f7);
        } else if (!z6 && aa.e(zVarJ, zVarJ2, this.f3746d[i7]) >= 0) {
            z zVar3 = new z();
            aa.h(zVarJ, zVarJ2, this.f3746d[i7], zVar, zVar3);
            c(i7 + 1, zVar3, j7, false, f7 - zVar.h(zVar3));
        }
        this.f3746d[i7].U(zVar);
    }

    public final void a(ak akVar, List list) {
        b(akVar, null, list, null);
    }

    public final void b(ak akVar, long[] jArr, List list, List list2) {
        this.f3750h = 0;
        this.f3747e = (jArr == null || list2 == null) ? false : true;
        ap apVarN = akVar.n();
        if (this.f3744b.b(apVarN)) {
            if (this.f3744b.l(apVarN)) {
                if (this.f3743a) {
                    ak akVarM = ak.m(akVar, 0, akVar.e());
                    akVarM.f3641f = 0.0f;
                    list.add(akVarM);
                } else {
                    list.add(akVar);
                }
                if (jArr == null || list2 == null) {
                    return;
                }
                list2.add(jArr);
                return;
            }
            z zVar = new z();
            z zVar2 = new z();
            akVar.t(0, zVar);
            akVar.t(0, zVar2);
            float fH = !this.f3743a ? akVar.f3641f : 0.0f;
            c(0, zVar, (jArr == null || list2 == null) ? 0L : jArr[0], true, fH);
            for (int i7 = 1; i7 < akVar.e(); i7++) {
                akVar.t(i7, zVar);
                fH += zVar.h(zVar2);
                akVar.t(i7, zVar2);
                c(0, zVar, (jArr == null || list2 == null) ? 0L : jArr[i7], false, fH);
            }
            for (int i8 = 0; i8 < this.f3750h; i8++) {
                ai aiVar = (ai) this.f3748f.get(i8);
                if (aiVar.f3628a > 1) {
                    ak akVarA = aiVar.a();
                    if (this.f3743a) {
                        akVarA.f3641f = 0.0f;
                    }
                    list.add(akVarA);
                }
                aiVar.b();
                if (jArr != null && list2 != null) {
                    c cVar = (c) this.f3749g.get(i8);
                    int i9 = cVar.f3742b;
                    if (i9 > 1) {
                        list2.add(Arrays.copyOf(cVar.f3741a, i9));
                    }
                    cVar.f3742b = 0;
                }
            }
        }
    }
}
