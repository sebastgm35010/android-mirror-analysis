package com.google.android.libraries.navigation.internal.bp;

import com.google.android.libraries.navigation.internal.yc.nk;

/* JADX INFO: loaded from: classes4.dex */
public final class ak {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ap f20605a;

    public ak(ap apVar) {
        this.f20605a = apVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(String str) {
        synchronized (this.f20605a.T) {
            try {
                an anVar = this.f20605a.U;
                if (anVar != null) {
                    nk it = anVar.f20608b.iterator();
                    while (it.hasNext()) {
                        com.google.android.libraries.navigation.internal.br.at atVar = (com.google.android.libraries.navigation.internal.br.at) it.next();
                        atVar.f20794n = str;
                        atVar.e();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
