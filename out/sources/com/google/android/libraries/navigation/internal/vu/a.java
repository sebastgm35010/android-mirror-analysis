package com.google.android.libraries.navigation.internal.vu;

import com.google.android.libraries.navigation.internal.ze.as;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AtomicReference f38079a;

    public a(as asVar) {
        AtomicReference atomicReference = new AtomicReference();
        this.f38079a = atomicReference;
        atomicReference.set(asVar);
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final void a(Throwable th) {
        as asVar = (as) this.f38079a.getAndSet(null);
        if (asVar != null) {
            asVar.a(th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final void b(Object obj) {
        as asVar = (as) this.f38079a.getAndSet(null);
        if (asVar != null) {
            asVar.b(obj);
        }
    }

    public final void c() {
        this.f38079a.set(null);
    }
}
