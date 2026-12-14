package com.google.android.libraries.navigation.internal.aaf;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class hw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f6956a = "hw";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicReference f6957b = new AtomicReference(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AtomicReference f6958c = new AtomicReference(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private final hz f6959d;

    @VisibleForTesting
    public hw(hz hzVar) {
        this.f6959d = hzVar;
        com.google.android.libraries.navigation.internal.aeo.d.l();
    }

    @Nullable
    public static com.google.android.libraries.navigation.internal.lw.o a() {
        return (com.google.android.libraries.navigation.internal.lw.o) f6957b.get();
    }

    public static hw b(Context context, Cif cif, String str, com.google.android.libraries.navigation.internal.vy.c cVar, @Nullable dz dzVar) {
        hz hzVar;
        e(context);
        com.google.android.libraries.navigation.internal.kq.k kVarA = dr.a(context, "MAPS_API");
        if (kVarA != null) {
            com.google.android.libraries.navigation.internal.aad.p.f(f6956a, 3);
            hzVar = new hz(new ht(context, str, cif, cVar, dzVar), new hu(context, kVarA), com.google.android.libraries.navigation.internal.aad.ah.d("ula"), new hy());
        } else {
            hzVar = null;
        }
        return new hw(hzVar);
    }

    static void e(Context context) {
        AtomicReference atomicReference = f6958c;
        com.google.android.libraries.navigation.internal.lx.n nVar = new com.google.android.libraries.navigation.internal.lx.n(context, new com.google.android.libraries.navigation.internal.lx.t());
        while (!androidx.lifecycle.e.a(atomicReference, null, nVar)) {
            if (atomicReference.get() != null) {
                return;
            }
        }
        final com.google.android.libraries.navigation.internal.lx.w wVar = (com.google.android.libraries.navigation.internal.lx.w) f6958c.get();
        f6957b.set(wVar.a());
        wVar.b(new com.google.android.libraries.navigation.internal.lx.v() { // from class: com.google.android.libraries.navigation.internal.aaf.hv
            @Override // com.google.android.libraries.navigation.internal.lx.v
            public final void a() {
                hw.f6957b.set(wVar.a());
            }
        });
    }

    public final synchronized void c(com.google.android.libraries.navigation.internal.aav.b bVar) {
        com.google.android.libraries.navigation.internal.aad.p.f(f6956a, 3);
        com.google.android.libraries.navigation.internal.aeo.d.l();
        hz hzVar = this.f6959d;
        if (hzVar != null) {
            synchronized (hzVar) {
                try {
                    hzVar.f6960a.add(bVar);
                    if (!hzVar.f6961b) {
                        hzVar.f6961b = true;
                        hzVar.f6962c.execute(hzVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final synchronized void d() {
        if (this.f6959d != null) {
            com.google.android.libraries.navigation.internal.aeo.d.n();
        }
    }

    public final synchronized void f(int i7) {
        hz hzVar = this.f6959d;
        if (hzVar != null) {
            synchronized (hzVar) {
                hzVar.f6963d = i7;
            }
        }
    }
}
