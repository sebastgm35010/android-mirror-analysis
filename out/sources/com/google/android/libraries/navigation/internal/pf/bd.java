package com.google.android.libraries.navigation.internal.pf;

import android.util.SparseArray;
import com.google.android.libraries.navigation.internal.ace.hc;
import com.google.android.libraries.navigation.internal.ace.hk;
import com.google.android.libraries.navigation.internal.afa.ey;
import com.google.android.libraries.navigation.internal.afb.ez;
import com.google.android.libraries.navigation.internal.afb.fp;
import com.google.android.libraries.navigation.internal.afb.hd;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class bd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ez f31477a = new fp();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f31478b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f31479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f31480d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.pk.f f31481e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f31482f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f31483g;

    public bd(j jVar, f fVar, com.google.android.libraries.navigation.internal.pk.f fVar2, ey eyVar, Set set, int i7, boolean z6) {
        this.f31479c = fVar;
        this.f31480d = jVar;
        this.f31481e = fVar2;
        this.f31482f = i7;
        this.f31483g = z6;
        hd hdVar = new hd(fVar.f31800b.f31801a.f19992h + ((lr) fVar.f31799a).f40144c);
        e eVar = new e(fVar);
        while (eVar.hasNext()) {
            hc next = eVar.next();
            int i8 = eVar.f31741a;
            com.google.android.libraries.navigation.internal.ace.df dfVar = next.f12206d;
            if (!set.contains(Integer.valueOf((dfVar == null ? com.google.android.libraries.navigation.internal.ace.df.f11779a : dfVar).f11782c)) && com.google.android.libraries.navigation.internal.oi.a.c(next, eyVar)) {
                float fD = com.google.android.libraries.navigation.internal.ps.ay.d(i8, next.f12213k);
                float fB = com.google.android.libraries.navigation.internal.ps.ay.b(i8, next.f12214l);
                float f7 = i7;
                if (fD <= f7 && f7 < fB) {
                    long j7 = next.f12208f;
                    if (j7 == 0 || hdVar.c(j7)) {
                        hk hkVar = next.f12205c;
                        if (((hkVar == null ? hk.f12232a : hkVar).f12234b & 1) != 0) {
                            long j8 = (hkVar == null ? hk.f12232a : hkVar).f12235c;
                            SparseArray sparseArray = (SparseArray) this.f31477a.h(j8);
                            if (sparseArray == null) {
                                SparseArray sparseArray2 = new SparseArray();
                                com.google.android.libraries.navigation.internal.ace.df dfVar2 = next.f12206d;
                                sparseArray2.put((dfVar2 == null ? com.google.android.libraries.navigation.internal.ace.df.f11779a : dfVar2).f11782c, next);
                                this.f31477a.a(j8, sparseArray2);
                            } else {
                                a(fVar, sparseArray, next);
                            }
                        } else {
                            if (((hkVar == null ? hk.f12232a : hkVar).f12234b & 2) != 0) {
                                this.f31478b.add(next);
                            }
                        }
                    }
                }
            }
        }
    }

    public static void a(f fVar, SparseArray sparseArray, hc hcVar) {
        com.google.android.libraries.navigation.internal.ace.df dfVar = hcVar.f12206d;
        if (dfVar == null) {
            dfVar = com.google.android.libraries.navigation.internal.ace.df.f11779a;
        }
        int i7 = dfVar.f11782c;
        hc hcVar2 = (hc) sparseArray.get(i7);
        if (hcVar2 != null) {
            float fD = com.google.android.libraries.navigation.internal.ps.ay.d(fVar.a(hcVar2), hcVar2.f12213k);
            float fD2 = com.google.android.libraries.navigation.internal.ps.ay.d(fVar.a(hcVar), hcVar.f12213k);
            com.google.android.libraries.navigation.internal.yc.cg cgVar = com.google.android.libraries.navigation.internal.yc.cg.f39791b;
            hk hkVar = hcVar2.f12205c;
            if (hkVar == null) {
                hkVar = hk.f12232a;
            }
            int i8 = hkVar.f12234b & 1;
            hk hkVar2 = hcVar.f12205c;
            if (hkVar2 == null) {
                hkVar2 = hk.f12232a;
            }
            if (cgVar.g(1 == i8, 1 == (hkVar2.f12234b & 1)).c(hcVar2.f12209g, hcVar.f12209g).b(fD, fD2).d(hcVar2.f12208f, hcVar.f12208f).a() >= 0) {
                return;
            }
        }
        sparseArray.put(i7, hcVar);
    }
}
