package com.google.android.libraries.navigation.internal.ij;

import com.google.android.libraries.navigation.internal.ze.ac;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class r implements com.google.android.libraries.navigation.internal.ik.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f26422f = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.ij.r");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.im.a f26423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f26424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f26425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f26426d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.hi.d f26427e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AtomicInteger f26428g = new AtomicInteger(0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final q f26429h;

    public r(com.google.android.libraries.navigation.internal.im.a aVar, o oVar, com.google.android.libraries.navigation.internal.aei.a aVar2, com.google.android.libraries.navigation.internal.aei.a aVar3, com.google.android.libraries.navigation.internal.hi.d dVar) {
        q qVar = new q(this);
        this.f26429h = qVar;
        this.f26423a = aVar;
        this.f26424b = oVar;
        this.f26425c = aVar2;
        this.f26426d = aVar3;
        this.f26427e = dVar;
        aVar.c().e(qVar, ac.INSTANCE);
    }

    @Override // com.google.android.libraries.navigation.internal.ik.a
    public final void a() {
        this.f26428g.incrementAndGet();
        o oVar = this.f26424b;
        synchronized (oVar.f26404i) {
            try {
                if (oVar.f26414s != 3) {
                    oVar.f26414s = 2;
                } else {
                    oVar.d(0L, f.FORCED_UPDATE, Thread.currentThread().getName());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
