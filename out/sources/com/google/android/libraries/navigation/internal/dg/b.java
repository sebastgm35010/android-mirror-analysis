package com.google.android.libraries.navigation.internal.dg;

import com.google.android.apps.gmm.location.navigation.bs;
import com.google.android.apps.gmm.location.navigation.bt;
import com.google.android.libraries.navigation.internal.aef.Cdo;
import com.google.android.libraries.navigation.internal.ael.f;
import com.google.android.libraries.navigation.internal.ael.p;
import com.google.android.libraries.navigation.internal.ip.r;
import com.google.android.libraries.navigation.internal.p003if.h;
import com.google.android.libraries.navigation.internal.rc.n;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f22550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f22551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f22552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f22553d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f22554e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f22555f;

    public b(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, com.google.android.libraries.navigation.internal.aff.a aVar3, com.google.android.libraries.navigation.internal.aff.a aVar4, com.google.android.libraries.navigation.internal.aff.a aVar5, com.google.android.libraries.navigation.internal.aff.a aVar6) {
        this.f22550a = aVar;
        this.f22551b = aVar2;
        this.f22552c = aVar3;
        this.f22553d = aVar4;
        this.f22554e = aVar5;
        this.f22555f = aVar6;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        h hVar = (h) this.f22550a.a();
        com.google.android.libraries.navigation.internal.mb.b bVar = (com.google.android.libraries.navigation.internal.mb.b) this.f22551b.a();
        Set<an> setA = ((p) this.f22552c).a();
        com.google.android.libraries.navigation.internal.rc.f fVar = (com.google.android.libraries.navigation.internal.rc.f) this.f22553d.a();
        n nVar = (n) this.f22554e.a();
        bl blVarA = ((r) this.f22555f).a();
        float fMin = Math.min(1.0E-4f, ((Cdo) hVar.b()).O);
        float f7 = ((Cdo) hVar.b()).N;
        HashSet hashSet = new HashSet();
        for (an anVar : setA) {
            if (anVar.g()) {
                hashSet.add((bs) anVar.c());
            }
        }
        return (hashSet.isEmpty() || (f7 == 0.0f && fMin == 0.0f)) ? com.google.android.libraries.navigation.internal.ya.a.f39427a : an.i(new bt(f7, fMin, new a(hashSet), bVar.b(), bVar, fVar, nVar, blVarA));
    }
}
