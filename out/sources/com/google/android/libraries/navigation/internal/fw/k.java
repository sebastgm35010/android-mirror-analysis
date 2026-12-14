package com.google.android.libraries.navigation.internal.fw;

import com.google.android.libraries.navigation.internal.acg.af;
import com.google.android.libraries.navigation.internal.acg.bl;
import com.google.android.libraries.navigation.internal.io.ap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends com.google.android.libraries.navigation.internal.ir.l {
    public k(Class cls, i iVar, ap apVar) {
        super(cls, iVar, apVar);
    }

    @Override // com.google.android.libraries.navigation.internal.ir.l
    protected final void a(com.google.android.libraries.navigation.internal.it.a aVar) {
        List listG;
        i iVar = (i) this.f26733b;
        final com.google.android.libraries.navigation.internal.ie.e eVar = ((com.google.android.libraries.navigation.internal.gk.j) aVar).f25024a;
        Objects.requireNonNull(eVar);
        bl blVar = ((af) new com.google.android.libraries.navigation.internal.aff.a() { // from class: com.google.android.libraries.navigation.internal.gk.h
            /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.libraries.navigation.internal.gk.d, com.google.android.libraries.navigation.internal.ie.e] */
            @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
            public final Object a() {
                return b.b(eVar);
            }
        }.a()).f12564f;
        if (blVar == null) {
            blVar = bl.f12714a;
        }
        int i7 = blVar.f12716b;
        synchronized (iVar) {
            iVar.f24540a = i7;
            listG = iVar.g();
        }
        Iterator it = listG.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }
}
