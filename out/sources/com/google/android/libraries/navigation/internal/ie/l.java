package com.google.android.libraries.navigation.internal.ie;

import com.google.android.libraries.navigation.internal.adh.cz;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class l implements com.google.android.libraries.navigation.internal.p003if.h, com.google.android.libraries.navigation.internal.nh.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gk.d f26254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ya.aa f26255b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile cz f26257d = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f26256c = new HashMap();

    public l(com.google.android.libraries.navigation.internal.dq.c cVar, com.google.android.libraries.navigation.internal.gk.d dVar, com.google.android.libraries.navigation.internal.ya.aa aaVar) {
        this.f26254a = dVar;
        this.f26255b = aaVar;
        cVar.d().g(this, com.google.android.libraries.navigation.internal.ze.ac.INSTANCE);
    }

    @Override // com.google.android.libraries.navigation.internal.nh.t
    public final void a(com.google.android.libraries.navigation.internal.nh.m mVar) {
        this.f26257d = null;
    }

    @Override // com.google.android.libraries.navigation.internal.p003if.h
    public final cz b() {
        cz czVar;
        cz czVar2 = this.f26257d;
        if (czVar2 != null) {
            return czVar2;
        }
        com.google.android.libraries.navigation.internal.gk.d dVar = this.f26254a;
        com.google.android.libraries.navigation.internal.ya.aa aaVar = this.f26255b;
        Map map = this.f26256c;
        com.google.android.libraries.navigation.internal.gk.c cVarA = dVar.a(aaVar);
        synchronized (map) {
            try {
                czVar = (cz) this.f26256c.get(((com.google.android.libraries.navigation.internal.gk.a) cVarA).f25020a);
                if (czVar == null) {
                    czVar = ((com.google.android.libraries.navigation.internal.gk.a) cVarA).f25021b;
                    this.f26256c.put(((com.google.android.libraries.navigation.internal.gk.a) cVarA).f25020a, czVar);
                }
                this.f26257d = czVar;
            } catch (Throwable th) {
                throw th;
            }
        }
        return czVar;
    }
}
