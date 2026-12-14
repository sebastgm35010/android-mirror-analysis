package com.google.android.libraries.navigation.internal.ir;

import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.mapbox.search.result.SearchAddress;

/* JADX INFO: loaded from: classes4.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ap f26732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Object f26733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Class f26734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f26735d = false;

    public l(Class cls, Object obj, ap apVar) {
        ar.r(obj, "GmmEventHandler target cannot be null.");
        this.f26732a = apVar == ap.DANGEROUS_PUBLISHER_THREAD ? ap.CURRENT : apVar;
        this.f26733b = obj;
        this.f26734c = cls;
    }

    protected void a(com.google.android.libraries.navigation.internal.it.a aVar) {
        throw null;
    }

    public final synchronized void b(final com.google.android.libraries.navigation.internal.it.a aVar) {
        ar.q(aVar);
        try {
            com.google.android.libraries.navigation.internal.nk.d dVarA = com.google.android.libraries.navigation.internal.nk.e.a(new com.google.android.libraries.navigation.internal.nk.c() { // from class: com.google.android.libraries.navigation.internal.ir.k
                @Override // com.google.android.libraries.navigation.internal.nk.c
                public final com.google.android.libraries.navigation.internal.wo.b a() {
                    return com.google.android.libraries.navigation.internal.wo.b.a(com.google.android.libraries.navigation.internal.wo.b.b(this.f26730a.f26733b.getClass()), com.google.android.libraries.navigation.internal.wo.b.c("-", aVar.getClass()));
                }
            });
            try {
                a(aVar);
                if (dVarA != null) {
                    Trace.endSection();
                }
            } catch (Throwable th) {
                if (dVarA != null) {
                    try {
                        Trace.endSection();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (IllegalArgumentException e7) {
            throw new Error("Method rejected target/argument: " + String.valueOf(this.f26733b) + SearchAddress.SEPARATOR + String.valueOf(aVar), e7);
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof l) && this.f26733b == ((l) obj).f26733b;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f26733b);
    }
}
