package com.google.android.libraries.navigation.internal.yg;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class r extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f40375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f40376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t f40377c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s f40378d;

    public r(q qVar) {
        HashMap map = new HashMap();
        this.f40375a = map;
        HashMap map2 = new HashMap();
        this.f40376b = map2;
        map.putAll(qVar.f40371c);
        map2.putAll(qVar.f40372d);
        this.f40377c = qVar.f40373e;
        this.f40378d = qVar.f40374f;
    }

    @Override // com.google.android.libraries.navigation.internal.yg.u
    protected final void a(com.google.android.libraries.navigation.internal.ye.ac acVar, Object obj, Object obj2) {
        t tVar = (t) this.f40375a.get(acVar);
        if (tVar != null) {
            tVar.a(acVar, obj, obj2);
        } else {
            this.f40377c.a(acVar, obj, obj2);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.yg.u
    protected final void b(com.google.android.libraries.navigation.internal.ye.ac acVar, Iterator it, Object obj) {
        s sVar = (s) this.f40376b.get(acVar);
        if (sVar != null) {
            sVar.a(acVar, it, obj);
        } else if (this.f40378d != null && !this.f40375a.containsKey(acVar)) {
            this.f40378d.a(acVar, it, obj);
        } else {
            while (it.hasNext()) {
                a(acVar, it.next(), obj);
            }
        }
    }
}
