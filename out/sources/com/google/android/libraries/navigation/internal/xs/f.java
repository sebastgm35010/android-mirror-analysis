package com.google.android.libraries.navigation.internal.xs;

import com.google.android.libraries.navigation.internal.ze.bh;
import com.google.android.libraries.navigation.internal.ze.s;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
final class f extends com.google.android.libraries.navigation.internal.ze.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private h f39314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f39315b;

    public f(h hVar, int i7) {
        this.f39314a = hVar;
        this.f39315b = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.d
    public final boolean aC(bh bhVar) {
        return super.aC(bhVar);
    }

    @Override // com.google.android.libraries.navigation.internal.ze.d
    protected final String am() {
        s sVar;
        h hVar = this.f39314a;
        if (hVar == null || (sVar = hVar.f39317a.f39312a) == null) {
            return null;
        }
        String strN = com.google.android.libraries.navigation.internal.b.b.n(sVar, "callable=[", "]");
        g gVar = (g) this.f39314a.f39319c.get();
        if (gVar == null) {
            return strN;
        }
        return strN + ", trial=[" + gVar.toString() + "]";
    }

    @Override // com.google.android.libraries.navigation.internal.ze.d
    protected final void b() {
        long j7;
        int i7;
        int iA;
        boolean z6;
        h hVar = this.f39314a;
        this.f39314a = null;
        if (hVar == null) {
            return;
        }
        do {
            j7 = hVar.f39318b.get();
            i7 = (int) j7;
            iA = h.a(j7);
            if (i7 == Integer.MIN_VALUE) {
                throw new AssertionError("Refcount is: " + j7);
            }
            z6 = i7 == -2147483647;
            if (z6) {
                iA++;
            }
        } while (!hVar.f39318b.compareAndSet(j7, h.b(iA, i7 - 1)));
        if (z6) {
            while (true) {
                g gVar = (g) hVar.f39319c.get();
                if (gVar != null) {
                    if (gVar.f39316a <= this.f39315b) {
                        gVar.cancel(true);
                        AtomicReference atomicReference = hVar.f39319c;
                        while (!androidx.lifecycle.e.a(atomicReference, gVar, null)) {
                            if (atomicReference.get() != gVar) {
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            }
        }
    }
}
