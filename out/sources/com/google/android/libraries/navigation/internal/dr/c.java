package com.google.android.libraries.navigation.internal.dr;

import com.google.android.libraries.navigation.internal.fz.f;
import com.google.android.libraries.navigation.internal.fz.h;
import com.google.android.libraries.navigation.internal.fz.i;
import com.google.android.libraries.navigation.internal.nh.m;
import com.google.android.libraries.navigation.internal.nh.p;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.google.android.libraries.navigation.internal.ze.bh;
import com.google.android.libraries.navigation.internal.ze.by;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements com.google.android.libraries.navigation.internal.dq.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f23133b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final by f23132a = new by();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p f23134c = new p(h.f24611d);

    public c(Executor executor, com.google.android.libraries.navigation.internal.dq.d dVar) {
        int i7 = er.f39868d;
        er erVar = lr.f40142a;
        new p(erVar);
        new p(erVar);
        this.f23133b = executor;
        i.f24614a = dVar;
        i.f24615b = dVar;
    }

    @Override // com.google.android.libraries.navigation.internal.dq.b
    public final void a() {
    }

    @Override // com.google.android.libraries.navigation.internal.dq.c
    public final h b(String str) {
        f fVar = h.f24611d;
        if (str.equals(fVar.f24613f)) {
            return fVar;
        }
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.dq.c
    public final h c() {
        return h.f24611d;
    }

    @Override // com.google.android.libraries.navigation.internal.dq.c
    public final m d() {
        return this.f23134c.f29299a;
    }

    @Override // com.google.android.libraries.navigation.internal.dq.c
    public final bh e() {
        return this.f23132a;
    }

    @Override // com.google.android.libraries.navigation.internal.dq.c
    public final void f() {
    }

    @Override // com.google.android.libraries.navigation.internal.dq.c
    public final void g() {
    }

    public final void h() {
        this.f23133b.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.dr.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f23131a.f23132a.d(null);
            }
        });
    }
}
