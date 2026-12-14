package com.google.android.libraries.navigation.internal.ya;

import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class bo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final boolean[] f39505a = new boolean[256];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Set f39506b;

    public bo(Set set) {
        this.f39506b = set;
        for (int i7 = 0; i7 < 256; i7++) {
            this.f39505a[i7] = this.f39506b.contains(Integer.valueOf(i7));
        }
    }
}
