package com.google.android.libraries.navigation.internal.di;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class ar implements aq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ado.h f22634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f22635b;

    public ar(com.google.android.libraries.navigation.internal.ado.h hVar) {
        this.f22634a = hVar;
        com.google.android.libraries.navigation.internal.ado.d dVar = hVar.f15465f;
        int i7 = (dVar == null ? com.google.android.libraries.navigation.internal.ado.d.f15449a : dVar).f15452c;
        int i8 = (dVar == null ? com.google.android.libraries.navigation.internal.ado.d.f15449a : dVar).f15453d;
        this.f22635b = (hVar.f15461b & 4) != 0 ? TimeUnit.MICROSECONDS.toMillis(hVar.f15464e) : -1L;
    }

    @Override // com.google.android.libraries.navigation.internal.di.aq
    public final boolean A() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.di.aq
    public final double b() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.di.aq
    public final double c() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.di.aq
    public final long k() {
        return 0L;
    }

    @Override // com.google.android.libraries.navigation.internal.di.aq
    public final long l() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.di.aq
    public final com.google.android.libraries.navigation.internal.ado.h r() {
        return this.f22634a;
    }
}
