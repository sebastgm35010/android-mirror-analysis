package com.google.android.libraries.navigation.internal.gi;

import android.content.IntentFilter;

/* JADX INFO: loaded from: classes4.dex */
final class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ i f24981a;

    public g(i iVar) {
        this.f24981a = iVar;
    }

    @Override // java.lang.Runnable
    public final synchronized void run() {
        i iVar = this.f24981a;
        a aVarA = iVar.f24997m.a(iVar.f24991g);
        if (aVarA != null) {
            long epochMilli = this.f24981a.f24992h.g().toEpochMilli();
            long j7 = aVarA.f24965b;
            long j8 = j7 - epochMilli;
            if (j8 > i.f24984a) {
                this.f24981a.e(aVarA.f24964a, j7, j8);
                return;
            }
            i iVar2 = this.f24981a;
            synchronized (iVar2) {
                try {
                    iVar2.f24998n = null;
                    long epochMilli2 = iVar2.f24992h.g().toEpochMilli();
                    if (epochMilli2 >= iVar2.f24996l + i.f24985b) {
                        iVar2.f24996l = epochMilli2;
                        iVar2.f24997m.b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (i.g(this.f24981a.f24990f)) {
            i iVar3 = this.f24981a;
            iVar3.f25000p.c(iVar3.f25002r);
            return;
        }
        h hVar = new h(this.f24981a);
        i iVar4 = this.f24981a;
        hVar.f24982a = true;
        iVar4.f24990f.registerReceiver(hVar, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }
}
