package com.google.android.libraries.navigation.internal.ow;

import com.google.android.libraries.navigation.internal.yc.lr;

/* JADX INFO: loaded from: classes4.dex */
final class au implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ az f30344a;

    public au(az azVar) {
        this.f30344a = azVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        az azVar;
        boolean z6;
        synchronized (this.f30344a.f30367k) {
            azVar = this.f30344a;
            z6 = azVar.f30368l;
        }
        int i7 = 0;
        while (true) {
            com.google.android.libraries.navigation.internal.yc.er erVar = azVar.f30379w;
            if (i7 >= ((lr) erVar).f40144c) {
                break;
            }
            ((gs) erVar.get(i7)).f30824d.B(z6);
            i7++;
        }
        com.google.android.libraries.navigation.internal.pz.j jVar = this.f30344a.f30360d;
        if (jVar != null) {
            jVar.B(z6);
        }
    }
}
