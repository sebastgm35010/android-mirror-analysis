package com.google.android.libraries.navigation.internal.aeu;

import com.google.android.libraries.navigation.internal.yc.fu;
import java.util.Arrays;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class dz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f18800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f18801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f18802c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final double f18803d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Long f18804e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final Set f18805f;

    public dz(int i7, long j7, long j8, double d7, Long l6, Set set) {
        this.f18800a = i7;
        this.f18801b = j7;
        this.f18802c = j8;
        this.f18803d = d7;
        this.f18804e = l6;
        this.f18805f = fu.n(set);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof dz)) {
            return false;
        }
        dz dzVar = (dz) obj;
        return this.f18800a == dzVar.f18800a && this.f18801b == dzVar.f18801b && this.f18802c == dzVar.f18802c && Double.compare(this.f18803d, dzVar.f18803d) == 0 && com.google.android.libraries.navigation.internal.ya.am.a(this.f18804e, dzVar.f18804e) && com.google.android.libraries.navigation.internal.ya.am.a(this.f18805f, dzVar.f18805f);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f18800a), Long.valueOf(this.f18801b), Long.valueOf(this.f18802c), Double.valueOf(this.f18803d), this.f18804e, this.f18805f});
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.ak akVarA = com.google.android.libraries.navigation.internal.ya.al.b(this).c("maxAttempts", this.f18800a).d("initialBackoffNanos", this.f18801b).d("maxBackoffNanos", this.f18802c).a("backoffMultiplier", this.f18803d);
        akVarA.g("perAttemptRecvTimeoutNanos", this.f18804e);
        akVarA.g("retryableStatusCodes", this.f18805f);
        return akVarA.toString();
    }
}
