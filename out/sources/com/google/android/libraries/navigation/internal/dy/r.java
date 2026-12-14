package com.google.android.libraries.navigation.internal.dy;

import com.google.android.libraries.navigation.internal.di.ap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ z f23421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f23422b = false;

    public r(z zVar) {
        this.f23421a = zVar;
    }

    public final void a(com.google.android.libraries.navigation.internal.ec.e eVar) {
        z zVar = this.f23421a;
        if (zVar.A == null) {
            eVar.b();
            return;
        }
        this.f23422b = zVar.f23448r.k(zVar.f23435e.a());
        synchronized (this.f23421a.f23447q) {
            try {
                z zVar2 = this.f23421a;
                zVar2.f23448r.b(zVar2.f23447q);
                z zVar3 = this.f23421a;
                float f7 = true != (zVar3.f23432b.f16515j ? ap.b(zVar3.f23447q.f23689l, zVar3.f23434d.c()) : ap.b(zVar3.f23447q.f23688k, zVar3.f23434d.g().toEpochMilli())) ? 0.0f : 1.0f;
                com.google.android.libraries.navigation.internal.ec.e eVar2 = this.f23421a.f23447q;
                if (eVar2.f23687j != f7) {
                    eVar2.f23687j = f7;
                }
                eVar.c(eVar2);
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it = this.f23421a.f23440j.iterator();
        while (it.hasNext()) {
            ((com.google.android.libraries.navigation.internal.dz.f) it.next()).a();
        }
    }

    public final boolean b() {
        synchronized (this.f23421a.f23447q) {
            try {
                if (this.f23421a.f23447q.f()) {
                    return this.f23422b;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
