package com.google.android.libraries.navigation.internal.yr;

import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ya.bq;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
class d extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f40614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f40615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final double f40616c;

    public d(long j7, int i7) {
        this.f40614a = g.d(i7);
        if (j7 <= 0) {
            throw new IllegalArgumentException(bq.a("%s (%s) must be > 0", "firstDelayMillis", Long.valueOf(j7)));
        }
        this.f40615b = j7;
        ar.i(true, "%s (%s) must be > 0", "multiplier", Double.valueOf(2.0d));
        this.f40616c = 2.0d;
    }

    @Override // com.google.android.libraries.navigation.internal.yr.g
    public final long a(int i7) {
        if (i7 == 0) {
            return 0L;
        }
        if (b(i7)) {
            return (long) (this.f40615b * Math.pow(2.0d, i7 - 1));
        }
        return -1L;
    }

    /* JADX WARN: Failed to inline method: com.google.android.libraries.navigation.internal.yr.g.e(int):void */
    /* JADX WARN: Not passed register '(r2v0 'i7' int)' in method call: com.google.android.libraries.navigation.internal.yr.g.e(int):void */
    @Override // com.google.android.libraries.navigation.internal.yr.g
    public final boolean b(int i7) {
        g.e(i7);
        return i7 < this.f40614a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f40615b == dVar.f40615b && this.f40614a == dVar.f40614a) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f40614a), Long.valueOf(this.f40615b), Double.valueOf(2.0d)});
    }
}
