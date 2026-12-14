package com.google.android.libraries.navigation.internal.qs;

import com.google.android.libraries.navigation.internal.yc.er;
import java.io.Closeable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public final class l implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final er f33844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f33845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f33846c = new AtomicBoolean(false);

    public l(er erVar, n nVar) {
        this.f33844a = erVar;
        this.f33845b = nVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        er erVar;
        if (!this.f33846c.compareAndSet(false, true)) {
            ((com.google.android.libraries.navigation.internal.ye.h) r.f33864a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 1255)).p("CvoStylesRef.close() called twice; this represents a usage error.");
            return;
        }
        n nVar = this.f33845b;
        synchronized (nVar) {
            try {
                int i7 = nVar.f33848a - 1;
                nVar.f33848a = i7;
                erVar = null;
                if (i7 == 0) {
                    er erVar2 = nVar.f33849b;
                    nVar.f33849b = null;
                    nVar.f33850c = null;
                    erVar = erVar2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (erVar != null) {
            int size = erVar.size();
            for (int i8 = 0; i8 < size; i8++) {
                nVar.f33851d.b((String) erVar.get(i8));
            }
        }
    }
}
