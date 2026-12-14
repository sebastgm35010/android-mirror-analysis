package com.google.android.libraries.navigation.internal.adh;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
final class dm extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Cdo f15223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    s f15224b = b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ dq f15225c;

    public dm(dq dqVar) {
        this.f15225c = dqVar;
        this.f15223a = new Cdo(dqVar);
    }

    private final s b() {
        Cdo cdo = this.f15223a;
        if (cdo.hasNext()) {
            return cdo.next().iterator();
        }
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.s
    public final byte a() {
        s sVar = this.f15224b;
        if (sVar == null) {
            throw new NoSuchElementException();
        }
        byte bA = sVar.a();
        if (!this.f15224b.hasNext()) {
            this.f15224b = b();
        }
        return bA;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f15224b != null;
    }
}
