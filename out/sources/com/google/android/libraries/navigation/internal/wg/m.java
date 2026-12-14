package com.google.android.libraries.navigation.internal.wg;

import android.content.Context;
import com.google.android.libraries.navigation.internal.ys.av;

/* JADX INFO: loaded from: classes4.dex */
public class m implements com.google.android.libraries.navigation.internal.vg.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f38677b = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.wg.m");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.vg.c f38678a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.wi.d f38679c;

    public m(Context context, int i7, com.google.android.libraries.navigation.internal.kq.l lVar, com.google.android.libraries.navigation.internal.wi.d dVar) {
        this.f38678a = new com.google.android.libraries.navigation.internal.vg.c(context, i7, "6.0.2", lVar);
        this.f38679c = dVar;
    }

    @Override // com.google.android.libraries.navigation.internal.vg.e
    public final com.google.android.libraries.navigation.internal.vg.d a(com.google.android.libraries.navigation.internal.aav.b bVar) {
        return b(bVar, null);
    }

    @Override // com.google.android.libraries.navigation.internal.vg.e
    public final com.google.android.libraries.navigation.internal.vg.d b(com.google.android.libraries.navigation.internal.aav.b bVar, String str) {
        l lVar = new l(this, bVar);
        this.f38678a.d(lVar);
        return lVar;
    }

    public final void c(av avVar) {
        this.f38679c.b(new k(this, avVar));
    }

    @Override // com.google.android.libraries.navigation.internal.vg.e
    public final void e(com.google.android.libraries.navigation.internal.aav.b bVar) {
        this.f38678a.e(bVar);
    }

    @Override // com.google.android.libraries.navigation.internal.vg.e
    public final void h() {
        this.f38678a.h();
    }

    @Override // com.google.android.libraries.navigation.internal.vg.e
    public final void i() {
        this.f38678a.g();
    }

    @Override // com.google.android.libraries.navigation.internal.vg.e
    public final void l(com.google.android.libraries.navigation.internal.aav.b bVar, int i7) {
        c(this.f38678a.c(bVar, i7, 0));
    }
}
