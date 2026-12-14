package com.google.android.libraries.navigation.internal.ub;

import android.content.SharedPreferences;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.hi.y;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.hi.d f37356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f37357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f37358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SharedPreferences.OnSharedPreferenceChangeListener f37359d = new s(this);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p f37360e;

    public t(com.google.android.libraries.navigation.internal.hi.d dVar) {
        ar.q(dVar);
        this.f37356a = dVar;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0036  */
    public final void a() {
        boolean z6;
        if (this.f37356a.x(y.aM, true)) {
            com.google.android.libraries.navigation.internal.hi.d dVar = this.f37356a;
            com.google.android.libraries.navigation.internal.hi.t tVar = y.M;
            com.google.android.libraries.navigation.internal.aaw.e eVar = com.google.android.libraries.navigation.internal.aaw.e.f8395a;
            com.google.android.libraries.navigation.internal.aaw.b bVar = ((com.google.android.libraries.navigation.internal.aaw.e) dVar.f(tVar, (dg) eVar.H(7), eVar)).f8397b;
            if (bVar == null) {
                bVar = com.google.android.libraries.navigation.internal.aaw.b.f8388a;
            }
            int iA = com.google.android.libraries.navigation.internal.aaw.c.a(bVar.f8390b);
            if (iA == 0) {
                iA = com.google.android.libraries.navigation.internal.aaw.c.f8393c;
            }
            if (iA == 0) {
                throw null;
            }
            z6 = iA + (-2) != 1;
        }
        this.f37357b = z6;
    }

    public final void b() {
        this.f37358c = this.f37356a.x(y.aO, true);
    }
}
