package com.google.android.libraries.navigation.internal.pt;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class w implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ae f32919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.pi.a f32920b;

    public w() {
        ae aeVar = new ae();
        this.f32920b = new com.google.android.libraries.navigation.internal.pi.a(0.0f, 0.0f, 0.0f, 0.0f);
        this.f32919a = aeVar;
    }

    @Override // com.google.android.libraries.navigation.internal.pt.o
    public final float a(com.google.android.libraries.navigation.internal.ny.f fVar, q qVar, com.google.android.libraries.geo.mapcore.api.model.z zVar, com.google.android.libraries.navigation.internal.ace.b bVar) {
        if (!ad.a(qVar, fVar, zVar, bVar, this.f32920b)) {
            return 0.5f;
        }
        Iterator it = qVar.f32911f.f32898a.iterator();
        float fA = 0.0f;
        while (it.hasNext()) {
            fA += ae.a(this.f32920b, (com.google.android.libraries.navigation.internal.pi.a) it.next());
        }
        return Math.min(fA, 1.0f);
    }
}
