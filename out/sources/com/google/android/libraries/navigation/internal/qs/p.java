package com.google.android.libraries.navigation.internal.qs;

import com.google.android.libraries.navigation.internal.nu.as;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.io.Closeable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public final class p implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final as f33859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f33860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f33861c = new AtomicBoolean(false);

    public p(as asVar, o oVar) {
        this.f33859a = asVar;
        this.f33860b = oVar;
    }

    public final as a() {
        ar.k(!this.f33861c.get());
        return this.f33859a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        as asVar;
        if (!this.f33861c.compareAndSet(false, true)) {
            ((com.google.android.libraries.navigation.internal.ye.h) r.f33864a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 1256)).p("StyleCollectionImpl.close() called twice; this represents a usage error.");
            return;
        }
        o oVar = this.f33860b;
        synchronized (oVar) {
            try {
                int i7 = oVar.f33854b - 1;
                oVar.f33854b = i7;
                asVar = null;
                if (i7 == 0) {
                    as asVar2 = oVar.f33855c;
                    ar.q(asVar2);
                    oVar.f33855c = null;
                    asVar = asVar2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (asVar != null) {
            oVar.f33853a.l(asVar);
        }
    }
}
