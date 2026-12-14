package com.google.android.libraries.navigation.internal.pn;

import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.gb.i;
import com.google.android.libraries.navigation.internal.gb.j;
import com.google.android.libraries.navigation.internal.gb.k;
import com.google.android.libraries.navigation.internal.nk.e;

/* JADX INFO: loaded from: classes4.dex */
final class c extends k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f32190c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32191d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ d f32192e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, int i7) {
        super(Integer.MAX_VALUE);
        this.f32192e = dVar;
        this.f32190c = 0L;
        this.f32191d = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.gb.k
    protected final /* bridge */ /* synthetic */ void n(Object obj, Object obj2) {
        b bVar = (b) obj2;
        com.google.android.libraries.navigation.internal.nk.d dVarB = e.b("onEject");
        try {
            d dVar = this.f32192e;
            dVar.f32193a -= bVar.f32187b;
            dVar.f32194b -= bVar.f32188c;
            com.google.android.libraries.navigation.internal.pq.e eVar = bVar.f32186a;
            if (eVar != null) {
                dVar.f32195c--;
                eVar.s();
            }
            if (dVarB != null) {
                Trace.endSection();
            }
        } catch (Throwable th) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.gb.k
    protected final /* bridge */ /* synthetic */ void o(Object obj, Object obj2) {
        com.google.android.libraries.navigation.internal.pq.e eVar;
        b bVar = (b) obj2;
        if (bVar == null || (eVar = bVar.f32186a) == null) {
            return;
        }
        eVar.p();
    }

    @Override // com.google.android.libraries.navigation.internal.gb.k
    protected final /* bridge */ /* synthetic */ void p(Object obj, Object obj2) {
        com.google.android.libraries.navigation.internal.pq.e eVar = ((b) obj2).f32186a;
        if (eVar != null) {
            eVar.p();
        }
    }

    public final j s() {
        i iVar = new i(this.f24683a);
        if (iVar.hasNext()) {
            return iVar.next();
        }
        return null;
    }
}
