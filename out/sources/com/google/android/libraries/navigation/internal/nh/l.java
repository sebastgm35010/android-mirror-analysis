package com.google.android.libraries.navigation.internal.nh;

import com.google.android.libraries.navigation.internal.ya.br;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap f29293a = new ConcurrentHashMap();

    private final o c(Object obj) {
        return (o) this.f29293a.get(obj);
    }

    public final synchronized m a(Object obj, br brVar) {
        o oVarC = c(obj);
        if (oVarC != null) {
            return oVarC;
        }
        o oVar = new o(brVar);
        this.f29293a.put(obj, oVar);
        return oVar;
    }

    public final synchronized void b(Object obj) {
        o oVarC = c(obj);
        if (oVarC != null) {
            oVarC.j();
        }
    }
}
