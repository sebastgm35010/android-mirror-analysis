package com.google.android.libraries.navigation.internal.xi;

import android.net.Uri;
import com.google.android.libraries.navigation.internal.adh.di;
import com.google.android.libraries.navigation.internal.ze.ax;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class ac extends au {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final au f39199a = new ac();

    private ac() {
    }

    @Override // com.google.android.libraries.navigation.internal.xi.au
    public final /* bridge */ /* synthetic */ at a(m mVar, String str, Executor executor, com.google.android.libraries.navigation.internal.wz.f fVar, d dVar) {
        com.google.android.libraries.navigation.internal.adh.ar arVarB;
        com.google.android.libraries.navigation.internal.ya.ar.q(dVar);
        b bVar = (b) mVar;
        if (bVar.f39249f) {
            arVarB = com.google.android.libraries.navigation.internal.adh.ar.b();
        } else {
            com.google.android.libraries.navigation.internal.adh.ar arVar = com.google.android.libraries.navigation.internal.adh.ar.f15069a;
            di diVar = di.f15213a;
            arVarB = com.google.android.libraries.navigation.internal.adh.ar.f15069a;
        }
        com.google.android.libraries.navigation.internal.xn.a aVar = new com.google.android.libraries.navigation.internal.xn.a(bVar.f39245b, arVarB);
        Uri uri = bVar.f39244a;
        return new ae(str, ax.g(uri), aVar, executor, fVar, bVar.f39246c, new com.google.android.libraries.navigation.internal.xt.o());
    }

    @Override // com.google.android.libraries.navigation.internal.xi.au
    public final String b(d dVar) {
        com.google.android.libraries.navigation.internal.ya.ar.q(dVar);
        return "singleproc";
    }
}
