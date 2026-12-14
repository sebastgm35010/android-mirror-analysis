package com.google.android.libraries.navigation.internal.pz;

/* JADX INFO: loaded from: classes4.dex */
public abstract class f {
    public abstract com.google.android.libraries.navigation.internal.ps.aq a();

    public abstract e b();

    public abstract com.google.android.libraries.navigation.internal.qw.a c();

    public abstract boolean d();

    public abstract int e();

    public final f f(boolean z6) {
        return b() != null ? b().a(z6) : new b(e(), c(), a(), z6, null);
    }

    public final boolean g(f fVar) {
        return a().equals(fVar.a()) && e() == fVar.e() && c().equals(fVar.c()) && b() == fVar.b();
    }

    public final String toString() {
        return b() != null ? b().name() : "CUSTOM_DRAW_MODE";
    }
}
