package com.google.android.libraries.navigation.internal.pj;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f31918a = new ArrayList();

    final void a(d dVar) {
        this.f31918a.add(dVar);
    }

    final boolean b(d dVar, f fVar) {
        ArrayList arrayList = this.f31918a;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            d dVar2 = (d) arrayList.get(i7);
            if (dVar2.f31926b.f(dVar.f31926b) && !fVar.a(dVar2, dVar).f31930c) {
                return true;
            }
        }
        return false;
    }
}
