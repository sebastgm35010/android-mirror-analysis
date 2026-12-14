package com.google.android.libraries.navigation.internal.acf;

import com.google.android.libraries.navigation.internal.ace.et;
import com.google.android.libraries.navigation.internal.adh.ar;
import com.google.android.libraries.navigation.internal.adh.cc;
import com.google.android.libraries.navigation.internal.adh.dg;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ar f12514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f12515b = new d(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f12516c = new f();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final f f12518e = new f();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final g f12519f = new g();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e f12517d = null;

    public c(ar arVar) {
        this.f12514a = arVar;
    }

    public final int a() {
        return this.f12516c.f12524b;
    }

    @Override // com.google.android.libraries.navigation.internal.acf.k
    public final void b() {
        super.b();
        this.f12515b.c();
        this.f12516c.c();
        this.f12518e.c();
        e eVar = this.f12517d;
        if (eVar != null) {
            eVar.a();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.acf.k
    protected final void c(int i7, int i8, int i9) {
        if (i7 == 1) {
            this.f12516c.f(i8, i9);
        } else if (i7 == 2) {
            this.f12518e.f(i8, i9);
        } else {
            if (i7 != 4) {
                return;
            }
            this.f12515b.d(0, i8, i9);
        }
    }

    public final int d() {
        return this.f12518e.f12524b;
    }

    public final long e(int i7) {
        return p(this.f12516c.b(i7), this.f12516c.a(i7));
    }

    public final et f(int i7) throws cc {
        return (et) ((dg) et.f11951a.H(7)).j(this.f12531t, this.f12518e.b(i7), this.f12518e.a(i7), this.f12514a);
    }

    @Override // com.google.android.libraries.navigation.internal.acf.k
    protected final boolean q(int i7) {
        return i7 == 3;
    }
}
