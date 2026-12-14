package com.google.android.libraries.navigation.internal.xt;

import androidx.collection.SimpleArrayMap;
import com.google.android.libraries.navigation.internal.yc.fu;

/* JADX INFO: loaded from: classes4.dex */
public class z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final x f39403c = new x();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z f39404a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SimpleArrayMap f39405d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f39406e = false;

    public z(z zVar, SimpleArrayMap simpleArrayMap) {
        if (zVar != null) {
            com.google.android.libraries.navigation.internal.ya.ar.a(zVar.f39406e);
        }
        this.f39404a = zVar;
        this.f39405d = simpleArrayMap;
    }

    static z a(z zVar, z zVar2) {
        if (zVar.d()) {
            return zVar2;
        }
        if (zVar2.d()) {
            return zVar;
        }
        fu<z> fuVarP = fu.p(zVar, zVar2);
        if (fuVarP.isEmpty()) {
            return y.f39401a;
        }
        if (fuVarP.size() == 1) {
            return (z) fuVarP.iterator().next();
        }
        int size = 0;
        for (z zVar3 : fuVarP) {
            do {
                size += zVar3.f39405d.size();
                zVar3 = zVar3.f39404a;
            } while (zVar3 != null);
        }
        if (size == 0) {
            return y.f39401a;
        }
        SimpleArrayMap simpleArrayMap = new SimpleArrayMap(size);
        for (z zVar4 : fuVarP) {
            do {
                for (int i7 = 0; i7 < zVar4.f39405d.size(); i7++) {
                    com.google.android.libraries.navigation.internal.ya.ar.f(simpleArrayMap.put((x) zVar4.f39405d.keyAt(i7), zVar4.f39405d.valueAt(i7)) == null, "Duplicate bindings: %s", zVar4.f39405d.keyAt(i7));
                }
                zVar4 = zVar4.f39404a;
            } while (zVar4 != null);
        }
        return new y(null, simpleArrayMap).b();
    }

    final z b() {
        if (this.f39406e) {
            throw new IllegalStateException("Already frozen");
        }
        this.f39406e = true;
        return (this.f39404a == null || !this.f39405d.isEmpty()) ? this : this.f39404a;
    }

    final boolean c(x xVar) {
        if (this.f39405d.containsKey(xVar)) {
            return true;
        }
        z zVar = this.f39404a;
        return zVar != null && zVar.c(xVar);
    }

    public final boolean d() {
        return this == y.f39401a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpanExtras<");
        for (z zVar = this; zVar != null; zVar = zVar.f39404a) {
            for (int i7 = 0; i7 < zVar.f39405d.size(); i7++) {
                sb.append(this.f39405d.valueAt(i7));
                sb.append("], ");
            }
        }
        sb.append(">");
        return sb.toString();
    }
}
