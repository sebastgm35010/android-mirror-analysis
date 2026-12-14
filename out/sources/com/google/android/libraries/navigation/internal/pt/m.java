package com.google.android.libraries.navigation.internal.pt;

import com.google.android.libraries.navigation.internal.ow.di;
import com.google.android.libraries.navigation.internal.yc.cg;
import java.util.Comparator;
import java.util.IdentityHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class m implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Comparator f32891a = new Comparator() { // from class: com.google.android.libraries.navigation.internal.pt.i
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            l lVar = (l) ((Map.Entry) obj).getValue();
            l lVar2 = (l) ((Map.Entry) obj2).getValue();
            return cg.f39791b.e(lVar.f32883b, lVar2.f32883b).c(lVar.f32884c, lVar2.f32884c).a();
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.nu.ag f32892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f32893c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final IdentityHashMap f32894d = new IdentityHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n f32895e = new n();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f32896f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f32897g;

    public m(com.google.android.libraries.navigation.internal.nu.ag agVar) {
        k kVar = new k(this);
        this.f32896f = kVar;
        this.f32892b = agVar;
        this.f32897g = false;
        ((di) agVar).f30583b.f(kVar.f32880e);
    }

    @Override // com.google.android.libraries.navigation.internal.pt.h
    public final void a(com.google.android.libraries.navigation.internal.nu.n nVar) {
        synchronized (this.f32893c) {
            this.f32894d.remove(nVar);
            this.f32892b.h(nVar);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.pt.h
    public final void b(g gVar) {
        com.google.android.libraries.navigation.internal.nu.n nVar = ((b) gVar).f32855a;
        com.google.android.libraries.geo.mapcore.api.model.z zVarC = nVar.c();
        com.google.android.libraries.navigation.internal.ace.b bVarF = nVar.f();
        if (bVarF == null) {
            return;
        }
        synchronized (this.f32893c) {
            try {
                if (!this.f32894d.containsKey(nVar)) {
                    this.f32894d.put(nVar, new l(((b) gVar).f32856b, ((b) gVar).f32857c, ((b) gVar).f32858d, zVarC, bVarF, ((b) gVar).f32859e));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f32892b.g();
    }
}
