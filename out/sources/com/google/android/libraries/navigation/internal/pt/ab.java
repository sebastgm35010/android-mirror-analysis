package com.google.android.libraries.navigation.internal.pt;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ab implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.geo.mapcore.api.model.z f32789a = new com.google.android.libraries.geo.mapcore.api.model.z();

    @Override // com.google.android.libraries.navigation.internal.pt.o
    public final float a(com.google.android.libraries.navigation.internal.ny.f fVar, q qVar, com.google.android.libraries.geo.mapcore.api.model.z zVar, com.google.android.libraries.navigation.internal.ace.b bVar) {
        Iterator it = qVar.f32911f.f32900c.iterator();
        while (it.hasNext()) {
            List listP = ((com.google.android.libraries.geo.mapcore.api.model.ak) it.next()).p();
            for (int i7 = 1; i7 < listP.size(); i7++) {
                if (com.google.android.libraries.geo.mapcore.api.model.z.k((com.google.android.libraries.geo.mapcore.api.model.z) listP.get(i7 - 1), (com.google.android.libraries.geo.mapcore.api.model.z) listP.get(i7), zVar, this.f32789a) < 10000.0f) {
                    return 1.0f;
                }
            }
        }
        return 0.0f;
    }
}
