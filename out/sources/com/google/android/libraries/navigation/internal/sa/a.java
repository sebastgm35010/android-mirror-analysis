package com.google.android.libraries.navigation.internal.sa;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final com.google.android.libraries.navigation.internal.ir.e f34882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final as f34883b;

    protected a(as asVar, com.google.android.libraries.navigation.internal.ir.e eVar) {
        this.f34883b = asVar;
        this.f34882a = eVar;
    }

    protected abstract com.google.android.libraries.navigation.internal.sn.u c();

    protected abstract void d();

    protected final void e() {
        c().f35918a = 3;
        this.f34882a.a(new com.google.android.libraries.navigation.internal.rw.m(c()));
    }

    public final void f() {
        if (c().f35918a == 1) {
            d();
        }
        this.f34883b.c(c());
    }
}
