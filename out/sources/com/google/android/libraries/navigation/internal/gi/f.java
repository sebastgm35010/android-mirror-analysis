package com.google.android.libraries.navigation.internal.gi;

import com.google.android.libraries.navigation.internal.wf.dw;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes4.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ i f24980a;

    public f(i iVar) {
        this.f24980a = iVar;
    }

    public final void a(short s6) {
        synchronized (this.f24980a) {
            try {
                Future future = this.f24980a.f24993i;
                if (future != null) {
                    future.cancel(true);
                }
                i iVar = this.f24980a;
                iVar.f24999o = s6;
                dw dwVar = iVar.f25001q;
                if (dwVar != null) {
                    dwVar.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        i iVar = this.f24980a;
        iVar.d(Math.min(i.f24987d, (long) ((i.f24986c * Math.pow(1.6d, iVar.f24995k)) + (iVar.f24994j.nextDouble() * i.f24988e))));
        iVar.f24995k++;
    }

    public final void c(String str, long j7) {
        i iVar = this.f24980a;
        iVar.f24996l = -1L;
        long epochMilli = iVar.f24992h.g().toEpochMilli() + j7;
        this.f24980a.e(str, epochMilli, j7);
        i iVar2 = this.f24980a;
        iVar2.f24997m.c(iVar2.f24991g, str, epochMilli);
    }
}
