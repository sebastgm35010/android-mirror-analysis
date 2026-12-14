package com.google.android.libraries.navigation.internal.nh;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final class aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f29271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u f29272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ab f29273c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile boolean f29274d = false;

    public aa(u uVar, Executor executor, ab abVar) {
        this.f29272b = uVar;
        this.f29271a = executor;
        this.f29273c = abVar;
    }

    final void a() {
        this.f29274d = true;
    }

    final void b(final s sVar) {
        this.f29271a.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.nh.v
            @Override // java.lang.Runnable
            public final void run() {
                aa aaVar = this.f29306a;
                if (aaVar.f29274d) {
                    return;
                }
                s sVar2 = sVar;
                sVar2.q(true);
                try {
                    aaVar.f29273c.b(aaVar.f29272b, sVar2);
                } finally {
                    sVar2.q(false);
                }
            }
        });
    }
}
