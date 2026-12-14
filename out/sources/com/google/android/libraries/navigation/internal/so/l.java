package com.google.android.libraries.navigation.internal.so;

import androidx.work.WorkRequest;
import com.google.android.libraries.navigation.internal.aco.df;
import com.google.android.libraries.navigation.internal.io.ap;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends com.google.android.libraries.navigation.internal.ir.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f35985e;

    public l(int i7, Class cls, j jVar, ap apVar) {
        super(cls, jVar, apVar);
        this.f35985e = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.ir.l
    protected final void a(com.google.android.libraries.navigation.internal.it.a aVar) {
        if (this.f35985e != 0) {
            j jVar = (j) this.f26733b;
            com.google.android.libraries.navigation.internal.sp.b bVar = (com.google.android.libraries.navigation.internal.sp.b) aVar;
            k kVar = jVar.f35971a;
            kVar.f35978g = bVar.f36023d;
            c cVar = kVar.f35975d;
            boolean z6 = bVar.f36022c;
            cVar.f35940h = z6;
            if (z6) {
                cVar.f35944l = 0L;
            }
            cVar.e();
            k kVar2 = jVar.f35971a;
            if (kVar2.f35978g) {
                p pVar = kVar2.f35974c;
                pVar.f36006k.post(pVar.f36012q);
                return;
            }
            return;
        }
        com.google.android.libraries.navigation.internal.rf.b bVar2 = (com.google.android.libraries.navigation.internal.rf.b) aVar;
        c cVar2 = ((j) this.f26733b).f35971a.f35975d;
        if (cVar2.f35940h) {
            return;
        }
        df dfVar = bVar2.f34034a.f21073a;
        if (dfVar == df.ACT || dfVar == df.PREPARE) {
            cVar2.f35944l = cVar2.f35933a.c();
            cVar2.f35945m = bVar2.f34034a.a();
            if (cVar2.f35934b.a().a()) {
                cVar2.e();
                return;
            }
            cVar2.f35942j = true;
            cVar2.f35939g = true;
            cVar2.e();
            cVar2.f35935c.removeCallbacks(cVar2.f35946n);
            cVar2.f35935c.postDelayed(cVar2.f35946n, WorkRequest.MIN_BACKOFF_MILLIS);
            cVar2.f35935c.removeCallbacks(cVar2.f35947o);
            cVar2.f35935c.postDelayed(cVar2.f35947o, 1000L);
        }
    }
}
