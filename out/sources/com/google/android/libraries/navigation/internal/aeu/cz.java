package com.google.android.libraries.navigation.internal.aeu;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class cz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dy f18731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f18732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f18733c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final cx f18734d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f18735e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f18736f;

    public cz(cx cxVar, Map map, Map map2, dy dyVar, Object obj, Map map3) {
        this.f18734d = cxVar;
        this.f18735e = Collections.unmodifiableMap(new HashMap(map));
        this.f18736f = Collections.unmodifiableMap(new HashMap(map2));
        this.f18731a = dyVar;
        this.f18732b = obj;
        this.f18733c = map3 != null ? Collections.unmodifiableMap(new HashMap(map3)) : null;
    }

    final com.google.android.libraries.navigation.internal.aer.ah a() {
        if (this.f18736f.isEmpty() && this.f18735e.isEmpty() && this.f18734d == null) {
            return null;
        }
        return new cy();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && cz.class == obj.getClass()) {
            cz czVar = (cz) obj;
            if (com.google.android.libraries.navigation.internal.ya.am.a(this.f18734d, czVar.f18734d) && com.google.android.libraries.navigation.internal.ya.am.a(this.f18735e, czVar.f18735e) && com.google.android.libraries.navigation.internal.ya.am.a(this.f18736f, czVar.f18736f) && com.google.android.libraries.navigation.internal.ya.am.a(this.f18731a, czVar.f18731a) && com.google.android.libraries.navigation.internal.ya.am.a(this.f18732b, czVar.f18732b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f18734d, this.f18735e, this.f18736f, this.f18731a, this.f18732b});
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.ak akVarB = com.google.android.libraries.navigation.internal.ya.al.b(this);
        akVarB.g("defaultMethodConfig", this.f18734d);
        akVarB.g("serviceMethodMap", this.f18735e);
        akVarB.g("serviceMap", this.f18736f);
        akVarB.g("retryThrottling", this.f18731a);
        akVarB.g("loadBalancingConfig", this.f18732b);
        return akVarB.toString();
    }
}
