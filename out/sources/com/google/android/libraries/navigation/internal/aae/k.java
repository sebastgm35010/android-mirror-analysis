package com.google.android.libraries.navigation.internal.aae;

import androidx.collection.LruCache;
import com.google.android.libraries.navigation.internal.b.aa;
import com.google.android.libraries.navigation.internal.b.ad;
import com.google.android.libraries.navigation.internal.b.z;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LruCache f6144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final aa f6145b;

    public k(LruCache lruCache, aa aaVar) {
        this.f6144a = lruCache;
        this.f6145b = aaVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aae.v, com.google.android.libraries.navigation.internal.b.aa
    public final void a(com.google.android.libraries.navigation.internal.b.t tVar, ad adVar) {
        if (com.google.android.libraries.navigation.internal.aad.p.f(v.f6201c, 3)) {
            v.e(tVar);
            v.d(adVar);
        }
        aa aaVar = this.f6145b;
        tVar.f("post-error");
        ((com.google.android.libraries.navigation.internal.b.j) aaVar).f20403a.execute(new com.google.android.libraries.navigation.internal.b.i(tVar, new z(adVar), null));
    }

    @Override // com.google.android.libraries.navigation.internal.aae.v, com.google.android.libraries.navigation.internal.b.aa
    public final void b(com.google.android.libraries.navigation.internal.b.t tVar, z zVar) {
        if (com.google.android.libraries.navigation.internal.aad.p.f(v.f6201c, 3)) {
            v.e(tVar);
            v.f(zVar);
        }
        if (tVar.f20427i && zVar.a()) {
            this.f6144a.put(tVar.f20421c, zVar);
        }
        this.f6145b.b(tVar, zVar);
    }
}
