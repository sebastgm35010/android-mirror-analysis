package com.google.android.libraries.navigation.internal.cs;

import com.google.android.libraries.navigation.internal.yc.er;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class aw implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f21960a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f21961b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f21962c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f21963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f21964e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f21965f;

    public aw(com.google.android.libraries.navigation.internal.oj.t tVar, com.google.android.libraries.geo.mapcore.api.model.ak akVar, com.google.android.libraries.navigation.internal.ace.b bVar, er erVar) {
        com.google.android.libraries.geo.mapcore.api.model.z zVarJ;
        float fH;
        this.f21965f = erVar;
        int iIndexOf = erVar.indexOf(bVar);
        this.f21964e = iIndexOf;
        this.f21963d = iIndexOf;
        com.google.android.libraries.geo.mapcore.api.model.d dVar = new com.google.android.libraries.geo.mapcore.api.model.d(tVar.t().f3723b);
        ArrayList arrayList = new ArrayList();
        dVar.a(akVar, arrayList);
        com.google.android.libraries.geo.mapcore.api.model.ak akVar2 = !arrayList.isEmpty() ? (com.google.android.libraries.geo.mapcore.api.model.ak) arrayList.get(0) : null;
        if (akVar2 == null || akVar2.e() == 0) {
            return;
        }
        float fA = akVar2.a() / 10.0f;
        com.google.android.libraries.geo.mapcore.api.model.z zVarJ2 = akVar2.j(0);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(zVarJ2);
        int iE = akVar2.e();
        int i7 = 1;
        loop0: while (true) {
            float f7 = fA;
            while (true) {
                if (i7 >= iE || arrayList2.size() >= 10) {
                    break loop0;
                }
                zVarJ = akVar2.j(i7);
                fH = zVarJ2.h(zVarJ);
                if (fH < f7) {
                    f7 -= fH;
                    i7++;
                    zVarJ2 = zVarJ;
                }
            }
            zVarJ2 = zVarJ2.B(zVarJ, f7 / fH);
            arrayList2.add(zVarJ2);
        }
        int size = arrayList2.size() / 2;
        for (int i8 = 0; i8 < arrayList2.size(); i8++) {
            int i9 = i8 / 2;
            if ((i8 & 1) != 0) {
                i9 = (-i9) - 1;
            }
            this.f21960a.add((com.google.android.libraries.geo.mapcore.api.model.z) arrayList2.get(i9 + size));
        }
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final av next() {
        this.f21961b++;
        av avVar = new av((com.google.android.libraries.geo.mapcore.api.model.z) this.f21960a.get(this.f21962c), (com.google.android.libraries.navigation.internal.ace.b) this.f21965f.get(this.f21963d));
        int size = (this.f21963d + 1) % this.f21965f.size();
        this.f21963d = size;
        if (size == this.f21964e && this.f21962c < this.f21960a.size()) {
            this.f21962c++;
        }
        return avVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f21961b < 40 && this.f21962c < this.f21960a.size();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
