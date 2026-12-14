package com.google.android.libraries.navigation.internal.adh;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
final class o extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ x f15330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f15331b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f15332c;

    public o(x xVar) {
        this.f15330a = xVar;
        this.f15332c = xVar.d();
    }

    @Override // com.google.android.libraries.navigation.internal.adh.s
    public final byte a() {
        int i7 = this.f15331b;
        if (i7 >= this.f15332c) {
            throw new NoSuchElementException();
        }
        this.f15331b = i7 + 1;
        return this.f15330a.b(i7);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f15331b < this.f15332c;
    }
}
