package com.google.android.libraries.navigation.internal.ze;

import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes4.dex */
final class p extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AtomicReferenceFieldUpdater f42404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final AtomicIntegerFieldUpdater f42405b;

    public p(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicIntegerFieldUpdater atomicIntegerFieldUpdater) {
        this.f42404a = atomicReferenceFieldUpdater;
        this.f42405b = atomicIntegerFieldUpdater;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.o
    public final int a(r rVar) {
        return this.f42405b.decrementAndGet(rVar);
    }

    @Override // com.google.android.libraries.navigation.internal.ze.o
    public final void b(r rVar, Set set) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f42404a;
            if (androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, rVar, null, set)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(rVar) == null);
    }
}
