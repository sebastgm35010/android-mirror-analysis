package com.google.android.libraries.navigation.internal.aeu;

import com.google.android.libraries.navigation.internal.yc.fu;
import java.util.Arrays;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class aw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f18555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f18556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Set f18557c;

    public aw(int i7, long j7, Set set) {
        this.f18555a = i7;
        this.f18556b = j7;
        this.f18557c = fu.n(set);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && aw.class == obj.getClass()) {
            aw awVar = (aw) obj;
            if (this.f18555a == awVar.f18555a && this.f18556b == awVar.f18556b && com.google.android.libraries.navigation.internal.ya.am.a(this.f18557c, awVar.f18557c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f18555a), Long.valueOf(this.f18556b), this.f18557c});
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.ak akVarD = com.google.android.libraries.navigation.internal.ya.al.b(this).c("maxAttempts", this.f18555a).d("hedgingDelayNanos", this.f18556b);
        akVarD.g("nonFatalStatusCodes", this.f18557c);
        return akVarD.toString();
    }
}
