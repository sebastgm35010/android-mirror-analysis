package com.google.android.libraries.navigation.internal.adh;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes4.dex */
public final class di {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final di f15213a = new di();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ConcurrentMap f15215c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ds f15214b = new cp();

    private di() {
    }

    public final dr a(Class cls) {
        ca.f(cls, "messageType");
        dr drVarM = (dr) this.f15215c.get(cls);
        if (drVarM == null) {
            cw cwVar = ((cp) this.f15214b).f15178a;
            ef efVar = dt.f15243a;
            cv cvVarA = cwVar.a(cls);
            if (cvVarA.b()) {
                drVarM = new dc(dt.f15243a, au.f15073a, cvVarA.a());
            } else {
                drVarM = db.m(cvVarA, df.f15211a, cl.f15171a, dt.f15243a, cp.a(cvVarA) ? au.f15073a : null, cu.f15186a);
            }
            ca.f(cls, "messageType");
            dr drVar = (dr) this.f15215c.putIfAbsent(cls, drVarM);
            if (drVar != null) {
                return drVar;
            }
        }
        return drVarM;
    }

    public final dr b(Object obj) {
        return a(obj.getClass());
    }
}
