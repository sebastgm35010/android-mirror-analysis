package com.google.android.libraries.navigation.internal.qs;

import android.util.SparseArray;
import com.google.android.libraries.navigation.internal.nu.au;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicInteger f33870a = new AtomicInteger();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray f33871b = new SparseArray();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final au f33872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ou.a f33873d;

    public u(au auVar, com.google.android.libraries.navigation.internal.ou.a aVar) {
        this.f33872c = auVar;
        this.f33873d = aVar;
    }

    public final c a(int i7) {
        t tVar;
        synchronized (this) {
            try {
                tVar = (t) this.f33871b.get(i7);
                if (tVar == null) {
                    tVar = new t(i7);
                    this.f33871b.put(i7, tVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return tVar;
    }

    public final d b() {
        return new r(this.f33870a.getAndIncrement(), this.f33872c, this.f33873d);
    }
}
