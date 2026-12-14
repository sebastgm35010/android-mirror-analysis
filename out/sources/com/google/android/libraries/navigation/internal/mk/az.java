package com.google.android.libraries.navigation.internal.mk;

import androidx.annotation.AttrRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.StyleRes;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class az {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    by f28748b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @LayoutRes
    int f28751e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @AttrRes
    int f28754h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @StyleRes
    int f28755i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    com.google.android.libraries.navigation.internal.mp.g f28757k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ba f28747a = new ba();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ba f28749c = new ba();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final List f28750d = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    com.google.android.libraries.navigation.internal.mp.w f28752f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Integer f28753g = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    com.google.android.libraries.navigation.internal.mp.y f28756j = null;

    /* JADX WARN: Code duplicated, block: B:8:0x0019  */
    private final void d(com.google.android.libraries.navigation.internal.mp.w wVar, boolean z6) {
        ba baVar;
        ba baVar2 = this.f28747a;
        cw cwVarA = wVar.a();
        if (baVar2.c(cwVarA)) {
            if (z6) {
                baVar = this.f28749c;
            } else {
                baVar = this.f28747a;
            }
        } else if (z6) {
            this.f28749c.c(cwVarA);
            baVar = this.f28749c;
        } else {
            baVar = this.f28747a;
        }
        baVar.f28760b.put(wVar.a(), Integer.valueOf(baVar.f28759a.size()));
        if (wVar.c()) {
            baVar.f28762d++;
        } else {
            baVar.f28763e++;
        }
        baVar.f28759a.add(wVar);
    }

    public final cc a() {
        return this.f28757k.d();
    }

    final void b(com.google.android.libraries.navigation.internal.mp.m[] mVarArr, boolean z6) {
        for (com.google.android.libraries.navigation.internal.mp.m mVar : mVarArr) {
            if (mVar != null && mVar != com.google.android.libraries.navigation.internal.mp.m.f28975e) {
                if (mVar instanceof com.google.android.libraries.navigation.internal.mp.i) {
                    if (z6) {
                        throw new com.google.android.libraries.navigation.internal.ya.cb("Can't handle view node in child layout: ".concat(mVar.toString()));
                    }
                    this.f28750d.add((com.google.android.libraries.navigation.internal.mp.i) mVar);
                } else if (mVar instanceof com.google.android.libraries.navigation.internal.mp.o) {
                    this.f28755i = ((com.google.android.libraries.navigation.internal.mp.o) mVar).f28976a;
                } else if (mVar instanceof com.google.android.libraries.navigation.internal.mp.n) {
                    this.f28754h = 0;
                } else if (mVar instanceof com.google.android.libraries.navigation.internal.mp.z) {
                    this.f28753g = 0;
                } else if (mVar instanceof com.google.android.libraries.navigation.internal.mp.aa) {
                } else if (mVar instanceof com.google.android.libraries.navigation.internal.mp.y) {
                    com.google.android.libraries.navigation.internal.mp.y yVar = (com.google.android.libraries.navigation.internal.mp.y) mVar;
                    this.f28756j = yVar;
                    d(yVar.f28995c, z6);
                } else if (mVar instanceof com.google.android.libraries.navigation.internal.mp.w) {
                    com.google.android.libraries.navigation.internal.mp.w wVar = (com.google.android.libraries.navigation.internal.mp.w) mVar;
                    if (wVar.a() == e.ID) {
                        this.f28752f = wVar;
                        d(wVar, z6);
                    } else {
                        d(wVar, z6);
                    }
                } else {
                    if (!(mVar instanceof com.google.android.libraries.navigation.internal.mp.k)) {
                        throw new com.google.android.libraries.navigation.internal.ya.cb("Can't handle node: ".concat(mVar.toString()));
                    }
                    b(((com.google.android.libraries.navigation.internal.mp.k) mVar).f28974a, z6);
                }
            }
        }
    }

    final boolean c() {
        return this.f28748b != null;
    }
}
