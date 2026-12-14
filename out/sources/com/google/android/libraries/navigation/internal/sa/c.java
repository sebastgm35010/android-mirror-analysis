package com.google.android.libraries.navigation.internal.sa;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.navigation.internal.yc.fv;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public com.google.android.libraries.navigation.internal.di.o f35023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentLinkedDeque f35024b = new ConcurrentLinkedDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f35025c = new AtomicBoolean(false);

    @VisibleForTesting
    public c() {
    }

    public final com.google.android.libraries.navigation.internal.ze.bh a() {
        com.google.android.libraries.navigation.internal.di.o oVar = this.f35023a;
        if (oVar != null) {
            return com.google.android.libraries.navigation.internal.ze.ax.g(oVar);
        }
        com.google.android.libraries.navigation.internal.ze.bi biVar = new com.google.android.libraries.navigation.internal.ze.bi(new Callable() { // from class: com.google.android.libraries.navigation.internal.sa.b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                com.google.android.libraries.navigation.internal.di.o oVar2 = this.f34988a.f35023a;
                Objects.requireNonNull(oVar2);
                return oVar2;
            }
        });
        this.f35024b.add(biVar);
        return biVar;
    }

    public final void b(com.google.android.libraries.navigation.internal.ir.e eVar) {
        if (this.f35025c.compareAndSet(false, true)) {
            fv fvVar = new fv();
            fvVar.b(com.google.android.libraries.navigation.internal.di.p.class, new f(com.google.android.libraries.navigation.internal.di.p.class, this, com.google.android.libraries.navigation.internal.io.ap.NAVIGATION_INTERNAL));
            eVar.c(this, fvVar.a());
        }
    }
}
