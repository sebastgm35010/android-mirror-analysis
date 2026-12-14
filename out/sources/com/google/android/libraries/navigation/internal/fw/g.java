package com.google.android.libraries.navigation.internal.fw;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
final class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ i f24538a;

    public g(i iVar) {
        this.f24538a = iVar;
    }

    final /* synthetic */ void a() {
        o oVarE;
        i iVar = this.f24538a;
        synchronized (iVar) {
            oVarE = iVar.e();
        }
        oVarE.b();
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f24538a.f24542c.schedule(new Runnable() { // from class: com.google.android.libraries.navigation.internal.fw.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f24537a.a();
            }
        }, 4372L, TimeUnit.MILLISECONDS);
    }
}
