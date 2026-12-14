package com.google.android.libraries.geo.mapcore.renderer;

import androidx.tracing.Trace;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ee implements du {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f4954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Comparator f4955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f4956c;

    public ee(String str) {
        this((Comparator) null);
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.du
    public final List a(br brVar) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f4954a;
        int size = arrayList2.size();
        for (int i7 = 0; i7 < size; i7++) {
            ak akVar = (ak) arrayList2.get(i7);
            if (akVar.n()) {
                akVar.z(brVar);
            } else {
                arrayList.add(akVar);
            }
        }
        int size2 = arrayList.size();
        for (int i8 = 0; i8 < size2; i8++) {
            this.f4954a.remove((ak) arrayList.get(i8));
        }
        return arrayList;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.du
    public final void b(ak akVar) {
        this.f4954a.add(akVar);
        h();
    }

    public final void c(w wVar) {
        int i7 = 0;
        if (this.f4955b != null) {
            synchronized (this) {
                try {
                    if (this.f4956c) {
                        for (int i8 = 0; i8 < this.f4954a.size(); i8++) {
                            ((ak) this.f4954a.get(i8)).y();
                        }
                        Collections.sort(this.f4954a, this.f4955b);
                        this.f4956c = false;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        int size = this.f4954a.size();
        int i9 = 0;
        while (i7 < size) {
            ak akVar = i7 == 0 ? null : (ak) this.f4954a.get(i7 - 1);
            int i10 = i7 + 1;
            ak akVar2 = (ak) this.f4954a.get(i7);
            ak akVar3 = i7 != this.f4954a.size() + (-1) ? (ak) this.f4954a.get(i10) : null;
            if (akVar2.p()) {
                akVar2.F(akVar, akVar3, wVar);
                i9++;
            }
            i7 = i10;
        }
        String[] strArr = com.google.android.libraries.navigation.internal.nk.e.f29327a;
        Trace.setCounter("drawnEntities", i9);
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.du
    public final void d(ak akVar) {
        h();
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.du
    public final void e() {
        ArrayList arrayList = this.f4954a;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((ak) arrayList.get(i7)).d(true);
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.du
    public final void f(long j7) {
        int size = this.f4954a.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((ak) this.f4954a.get(i7)).b(j7);
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.du
    public final boolean g(ak akVar) {
        return this.f4954a.remove(akVar);
    }

    public final void h() {
        if (this.f4955b != null) {
            synchronized (this) {
                this.f4956c = true;
            }
        }
    }

    public final String toString() {
        return "SortedRenderBin";
    }

    public ee(Comparator comparator) {
        this.f4954a = new ArrayList();
        this.f4956c = false;
        this.f4955b = comparator;
    }
}
