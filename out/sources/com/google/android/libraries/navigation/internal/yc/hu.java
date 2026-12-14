package com.google.android.libraries.navigation.internal.yc;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes4.dex */
public final class hu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f40015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f40016b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f40017c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ij f40018d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ij f40019e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    com.google.android.libraries.navigation.internal.ya.y f40020f;

    final int a() {
        int i7 = this.f40017c;
        if (i7 == -1) {
            return 4;
        }
        return i7;
    }

    final int b() {
        int i7 = this.f40016b;
        if (i7 == -1) {
            return 16;
        }
        return i7;
    }

    public final hu c() {
        h(ij.WEAK);
        return this;
    }

    final ij d() {
        return (ij) com.google.android.libraries.navigation.internal.ya.al.c(this.f40018d, ij.STRONG);
    }

    final ij e() {
        return (ij) com.google.android.libraries.navigation.internal.ya.al.c(this.f40019e, ij.STRONG);
    }

    public final ConcurrentMap f() {
        if (!this.f40015a) {
            return new ConcurrentHashMap(b(), 0.75f, a());
        }
        ij ijVarD = d();
        ij ijVar = ij.STRONG;
        if (ijVarD == ijVar && e() == ijVar) {
            return new jg(this, ik.f40050a);
        }
        if (d() == ijVar && e() == ij.WEAK) {
            return new jg(this, io.f40053a);
        }
        ij ijVarD2 = d();
        ij ijVar2 = ij.WEAK;
        if (ijVarD2 == ijVar2 && e() == ijVar) {
            return new jg(this, iu.f40058a);
        }
        if (d() == ijVar2 && e() == ijVar2) {
            return new jg(this, iy.f40062a);
        }
        throw new AssertionError();
    }

    public final void g(ij ijVar) {
        ij ijVar2 = this.f40018d;
        com.google.android.libraries.navigation.internal.ya.ar.o(ijVar2 == null, "Key strength was already set to %s", ijVar2);
        com.google.android.libraries.navigation.internal.ya.ar.q(ijVar);
        this.f40018d = ijVar;
        if (ijVar != ij.STRONG) {
            this.f40015a = true;
        }
    }

    final void h(ij ijVar) {
        ij ijVar2 = this.f40019e;
        com.google.android.libraries.navigation.internal.ya.ar.o(ijVar2 == null, "Value strength was already set to %s", ijVar2);
        com.google.android.libraries.navigation.internal.ya.ar.q(ijVar);
        this.f40019e = ijVar;
        if (ijVar != ij.STRONG) {
            this.f40015a = true;
        }
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.ak akVarB = com.google.android.libraries.navigation.internal.ya.al.b(this);
        int i7 = this.f40016b;
        if (i7 != -1) {
            akVarB.c("initialCapacity", i7);
        }
        int i8 = this.f40017c;
        if (i8 != -1) {
            akVarB.c("concurrencyLevel", i8);
        }
        ij ijVar = this.f40018d;
        if (ijVar != null) {
            akVarB.g("keyStrength", com.google.android.libraries.navigation.internal.ya.c.a(ijVar.toString()));
        }
        ij ijVar2 = this.f40019e;
        if (ijVar2 != null) {
            akVarB.g("valueStrength", com.google.android.libraries.navigation.internal.ya.c.a(ijVar2.toString()));
        }
        if (this.f40020f != null) {
            akVarB.f("keyEquivalence");
        }
        return akVarB.toString();
    }
}
