package com.google.android.libraries.navigation.internal.ij;

import com.google.android.libraries.navigation.internal.kd.am;
import com.google.android.libraries.navigation.internal.ze.ac;

/* JADX INFO: loaded from: classes4.dex */
final class k implements n, com.google.android.libraries.navigation.internal.nh.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f26381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ o f26382b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f26383c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f26384d = 0;

    public k(o oVar, com.google.android.libraries.navigation.internal.aei.a aVar) {
        this.f26382b = oVar;
        this.f26381a = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nh.t
    public final void a(com.google.android.libraries.navigation.internal.nh.m mVar) {
        synchronized (this.f26382b.f26404i) {
            try {
                this.f26383c++;
                com.google.android.libraries.navigation.internal.abs.b bVar = (com.google.android.libraries.navigation.internal.abs.b) mVar.c();
                if (bVar == null) {
                    return;
                }
                long j7 = bVar.f10835b;
                o oVar = this.f26382b;
                boolean z6 = oVar.f26410o < j7;
                if (j7 != 0) {
                    ((com.google.android.libraries.navigation.internal.kc.a) oVar.f26397b.a()).b(am.f27420o, z6);
                }
                if (z6) {
                    this.f26384d++;
                    this.f26382b.c(0L, f.SERVER_RESET_SIGNAL);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ij.n
    public final void b() {
        ((com.google.android.libraries.navigation.internal.hl.v) this.f26382b.f26398c.a()).d(new Runnable() { // from class: com.google.android.libraries.navigation.internal.ij.j
            @Override // java.lang.Runnable
            public final void run() {
                k kVar = this.f26380a;
                ((com.google.android.libraries.navigation.internal.nh.m) kVar.f26381a.a()).e(kVar, ac.INSTANCE);
            }
        }, ac.INSTANCE, com.google.android.libraries.navigation.internal.hl.u.ON_STARTUP_FULLY_COMPLETE);
    }

    @Override // com.google.android.libraries.navigation.internal.ij.n
    public final void c() {
        ((com.google.android.libraries.navigation.internal.nh.m) this.f26381a.a()).h(this);
    }
}
