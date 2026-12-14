package com.google.android.libraries.navigation.internal.yr;

import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
class e extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f40617a = g.d(3);

    @Override // com.google.android.libraries.navigation.internal.yr.g
    public final long a(int i7) {
        return b(i7) ? 0L : -1L;
    }

    @Override // com.google.android.libraries.navigation.internal.yr.g
    public final boolean b(int i7) {
        ar.h(i7 >= 0, "%s (%s) must be >= 0", "tries", i7);
        return i7 < this.f40617a;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof e) && this.f40617a == ((e) obj).f40617a;
    }

    public final int hashCode() {
        return this.f40617a;
    }
}
