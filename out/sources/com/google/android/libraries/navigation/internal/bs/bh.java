package com.google.android.libraries.navigation.internal.bs;

import android.util.LongSparseArray;

/* JADX INFO: loaded from: classes4.dex */
@com.google.android.libraries.navigation.internal.is.a
public class bh implements com.google.android.libraries.navigation.internal.it.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LongSparseArray f21001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LongSparseArray f21002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final LongSparseArray f21003c;

    public bh(LongSparseArray longSparseArray, LongSparseArray longSparseArray2, LongSparseArray longSparseArray3) {
        this.f21001a = longSparseArray;
        this.f21002b = longSparseArray2;
        this.f21003c = longSparseArray3;
    }

    @Override // com.google.android.libraries.navigation.internal.it.a
    public final /* synthetic */ boolean a() {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.it.a
    public final /* synthetic */ boolean ag() {
        return false;
    }

    public final Double c(long j7) {
        return (Double) this.f21003c.get(j7);
    }

    public final Double d(long j7) {
        return (Double) this.f21002b.get(j7);
    }
}
