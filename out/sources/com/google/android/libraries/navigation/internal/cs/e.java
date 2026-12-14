package com.google.android.libraries.navigation.internal.cs;

/* JADX INFO: loaded from: classes4.dex */
public abstract class e {
    public abstract f a();

    public final f b() {
        f fVarA = a();
        k kVar = (k) fVarA;
        boolean z6 = (kVar.f22075m == null && kVar.f22077o == null && kVar.f22079q == null) ? false : true;
        boolean z7 = (kVar.f22074l == null && kVar.f22076n == null && kVar.f22078p == null) ? false : true;
        if (z6) {
            com.google.android.libraries.navigation.internal.ya.ar.l(!z7, "You cannot set V2 MapStyle properties when V3 Style properties are set.");
        }
        return fVarA;
    }

    public abstract void c(ba baVar);

    public abstract void d(bc bcVar);

    public abstract void e(bb bbVar);

    public abstract void f(int i7);

    public abstract void g(boolean z6);

    public abstract void h(boolean z6);

    public abstract void i(boolean z6);

    public abstract void j(boolean z6);

    public abstract void k(boolean z6);

    public abstract void l(boolean z6);

    public abstract void m(int i7);

    public abstract void n(boolean z6);
}
