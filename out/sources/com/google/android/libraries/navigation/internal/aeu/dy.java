package com.google.android.libraries.navigation.internal.aeu;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
final class dy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f18797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f18798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final AtomicInteger f18799c;

    public dy(float f7, float f8) {
        AtomicInteger atomicInteger = new AtomicInteger();
        this.f18799c = atomicInteger;
        this.f18798b = (int) (f8 * 1000.0f);
        int i7 = (int) (f7 * 1000.0f);
        this.f18797a = i7;
        atomicInteger.set(i7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dy)) {
            return false;
        }
        dy dyVar = (dy) obj;
        return this.f18797a == dyVar.f18797a && this.f18798b == dyVar.f18798b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f18797a), Integer.valueOf(this.f18798b)});
    }
}
