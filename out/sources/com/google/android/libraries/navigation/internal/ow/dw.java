package com.google.android.libraries.navigation.internal.ow;

import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class dw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ dy f30639a;

    public dw(dy dyVar) {
        this.f30639a = dyVar;
    }

    public final void a(com.google.android.libraries.navigation.internal.yc.er erVar) {
        com.google.android.libraries.navigation.internal.yc.er erVarO;
        Object obj;
        synchronized (this.f30639a) {
            try {
                if (this.f30639a.z()) {
                    this.f30639a.f30649f = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        com.google.android.libraries.navigation.internal.qd.ce ceVar = this.f30639a.f30650g;
        if (ceVar.f33500k.isEmpty()) {
            int i7 = com.google.android.libraries.navigation.internal.yc.er.f39868d;
            erVarO = lr.f40142a;
        } else {
            erVarO = com.google.android.libraries.navigation.internal.yc.er.o(ceVar.f33500k);
        }
        Iterator<E> it = erVarO.iterator();
        while (it.hasNext()) {
            com.google.android.libraries.navigation.internal.adh.ap apVarA = ((com.google.android.libraries.geo.mapcore.api.model.ay) it.next()).a();
            com.google.android.libraries.navigation.internal.yc.em emVar = new com.google.android.libraries.navigation.internal.yc.em();
            int size = erVar.size();
            for (int i8 = 0; i8 < size; i8++) {
                com.google.android.libraries.navigation.internal.pq.d dVar = (com.google.android.libraries.navigation.internal.pq.d) erVar.get(i8);
                if (dVar.A() && (obj = dVar.n().get(apVarA)) != null) {
                    emVar.h(obj);
                }
            }
            if (!emVar.g().isEmpty()) {
                throw null;
            }
        }
    }
}
