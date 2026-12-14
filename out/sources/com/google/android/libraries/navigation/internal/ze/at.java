package com.google.android.libraries.navigation.internal.ze;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes4.dex */
final class at implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Future f42312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final as f42313b;

    public at(Future future, as asVar) {
        this.f42312a = future;
        this.f42313b = asVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Throwable thK;
        Object obj = this.f42312a;
        if ((obj instanceof com.google.android.libraries.navigation.internal.zf.a) && (thK = ((com.google.android.libraries.navigation.internal.zf.a) obj).k()) != null) {
            this.f42313b.a(thK);
            return;
        }
        try {
            this.f42313b.b(ax.l(this.f42312a));
        } catch (ExecutionException e7) {
            this.f42313b.a(e7.getCause());
        } catch (Throwable th) {
            this.f42313b.a(th);
        }
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.ak akVarB = com.google.android.libraries.navigation.internal.ya.al.b(this);
        akVarB.f(this.f42313b);
        return akVarB.toString();
    }
}
