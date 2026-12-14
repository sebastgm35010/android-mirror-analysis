package com.google.android.libraries.geo.mapcore.renderer;

import androidx.tracing.Trace;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class dd implements du {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f4861c = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.geo.mapcore.renderer.dd");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Comparator f4862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ee[] f4863b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final dc f4864d;

    public dd(int i7, dc dcVar, Comparator comparator) {
        this.f4864d = dcVar;
        this.f4862a = comparator;
        if (i7 <= 0) {
            ((com.google.android.libraries.navigation.internal.ye.h) f4861c.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(1296)).q("Invalid numBins: %d", 0);
            this.f4863b = new ee[0];
        } else {
            this.f4863b = new ee[i7];
            for (int i8 = 0; i8 < i7; i8++) {
                this.f4863b[i8] = new ee(comparator);
            }
        }
    }

    private final ee h(ak akVar) {
        ee[] eeVarArr = this.f4863b;
        if (eeVarArr.length == 1) {
            return eeVarArr[0];
        }
        int iA = this.f4864d.a(akVar);
        ee[] eeVarArr2 = this.f4863b;
        if (iA < eeVarArr2.length && iA >= 0) {
            return eeVarArr2[iA];
        }
        ((com.google.android.libraries.navigation.internal.ye.h) f4861c.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(1295)).t("layerIndex is: %d , while numBins is: %d", iA, this.f4863b.length);
        return this.f4863b[0];
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.du
    public final List a(br brVar) {
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        while (true) {
            ee[] eeVarArr = this.f4863b;
            if (i7 >= eeVarArr.length) {
                return arrayList;
            }
            arrayList.addAll(eeVarArr[i7].a(brVar));
            i7++;
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.du
    public final void b(ak akVar) {
        h(akVar).b(akVar);
    }

    public final void c(w wVar) {
        int i7 = 0;
        while (true) {
            ee[] eeVarArr = this.f4863b;
            if (i7 >= eeVarArr.length) {
                String[] strArr = com.google.android.libraries.navigation.internal.nk.e.f29327a;
                Trace.setCounter("drawnSortedRenderBins", eeVarArr.length);
                return;
            } else {
                eeVarArr[i7].c(wVar);
                i7++;
            }
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.du
    public final void d(ak akVar) {
        if (this.f4862a != null) {
            h(akVar).h();
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.du
    public final void e() {
        int i7 = 0;
        while (true) {
            ee[] eeVarArr = this.f4863b;
            if (i7 >= eeVarArr.length) {
                return;
            }
            eeVarArr[i7].e();
            i7++;
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.du
    public final void f(long j7) {
        for (ee eeVar : this.f4863b) {
            eeVar.f(j7);
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.du
    public final boolean g(ak akVar) {
        return h(akVar).g(akVar);
    }
}
