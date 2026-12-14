package com.google.android.libraries.navigation.internal.aag;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends c {
    public k(i iVar) {
        super(iVar);
    }

    @Override // com.google.android.libraries.navigation.internal.aag.c
    protected final void c(j jVar) {
        d dVar = (d) this.f7036a;
        dVar.f7038a.a();
        dVar.f7038a.d();
    }

    @Override // com.google.android.libraries.navigation.internal.aag.c
    protected final boolean d(j jVar) {
        d dVar = (d) this.f7036a;
        boolean zD = dVar.f7038a.d();
        if (zD) {
            dVar.f7038a.b();
        }
        return zD;
    }

    @Override // com.google.android.libraries.navigation.internal.aag.c
    protected final boolean h(j jVar) {
        return ((d) this.f7036a).f7038a.d();
    }

    @Override // com.google.android.libraries.navigation.internal.aag.c
    public final int i(long j7, LinkedList linkedList, List list) {
        g gVar;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((c) it.next()).f()) {
                return 1;
            }
        }
        if (linkedList.size() < 3) {
            return 2;
        }
        Iterator it2 = linkedList.iterator();
        do {
            if (!it2.hasNext()) {
                gVar = null;
                break;
            }
            gVar = (g) it2.next();
        } while (gVar.e() <= 1);
        g gVar2 = (g) linkedList.getLast();
        if (gVar == null || gVar2.e() <= 1) {
            return 1;
        }
        float f7 = true != list.isEmpty() ? 0.17453292f : 0.08726646f;
        float fAbs = Math.abs(c.a(gVar.i(), gVar2.i()));
        if (fAbs < f7) {
            return 1;
        }
        float fB = (gVar2.b() + gVar2.d()) * 0.5f;
        float fJ = gVar2.j() / fB;
        if (fJ < 0.75f) {
            return 1;
        }
        float fAbs2 = Math.abs(fJ - (gVar.j() / fB));
        if (fAbs2 != 0.0f) {
            float f8 = fAbs / fAbs2;
            if (f8 < 0.5f) {
                return 1;
            }
            if (f8 < 0.9f) {
                return 2;
            }
        }
        return 3;
    }
}
