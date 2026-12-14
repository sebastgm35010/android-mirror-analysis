package com.google.android.libraries.navigation.internal.hv;

import com.google.android.libraries.navigation.internal.gk.j;
import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.ir.l;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends l {
    public e(Class cls, c cVar, ap apVar) {
        super(cls, cVar, apVar);
    }

    @Override // com.google.android.libraries.navigation.internal.ir.l
    protected final void a(com.google.android.libraries.navigation.internal.it.a aVar) {
        c cVar = (c) this.f26733b;
        j jVar = (j) aVar;
        synchronized (cVar.f26059a) {
            d dVar = cVar.f26059a;
            final com.google.android.libraries.navigation.internal.ie.e eVar = jVar.f25024a;
            Objects.requireNonNull(eVar);
            dVar.f26060a = new com.google.android.libraries.navigation.internal.aff.a() { // from class: com.google.android.libraries.navigation.internal.gk.i
                /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.libraries.navigation.internal.gk.d, com.google.android.libraries.navigation.internal.ie.e] */
                @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
                public final Object a() {
                    return b.e(eVar);
                }
            };
            d dVar2 = cVar.f26059a;
            dVar2.f26061b = null;
            dVar2.f26062c = null;
        }
    }
}
