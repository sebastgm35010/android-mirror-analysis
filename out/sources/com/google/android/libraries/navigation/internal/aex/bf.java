package com.google.android.libraries.navigation.internal.aex;

import java.util.Comparator;
import java.util.Objects;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class bf implements bd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final byte[] f18925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f18926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f18927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f18928d;

    public bf(byte[] bArr, int i7, int i8) {
        this.f18925a = bArr;
        this.f18926b = i7;
        this.f18927c = i8;
    }

    @Override // java.util.Spliterator.OfPrimitive, java.util.Spliterator
    /* JADX INFO: renamed from: aK */
    public final bd trySplit() {
        int i7 = this.f18927c;
        int i8 = this.f18928d;
        int i9 = (i7 - i8) >> 1;
        if (i9 <= 1) {
            return null;
        }
        int i10 = this.f18926b + i8;
        this.f18928d = i8 + i9;
        return new bf(this.f18925a, i10, i9);
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return 16720;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.bd
    public final /* synthetic */ y d() {
        return bc.d();
    }

    @Override // java.util.Spliterator
    public final long estimateSize() {
        return this.f18927c - this.f18928d;
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        bc.b(this, consumer);
    }

    @Override // java.util.Spliterator
    public final /* bridge */ /* synthetic */ Comparator getComparator() {
        return d();
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return bc.c(this, consumer);
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final /* bridge */ /* synthetic */ void forEachRemaining(Object obj) {
        ah ahVar = (ah) obj;
        Objects.requireNonNull(ahVar);
        while (true) {
            int i7 = this.f18928d;
            if (i7 >= this.f18927c) {
                return;
            }
            ahVar.c(this.f18925a[this.f18926b + i7]);
            this.f18928d++;
        }
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final /* bridge */ /* synthetic */ boolean tryAdvance(Object obj) {
        ah ahVar = (ah) obj;
        if (this.f18928d >= this.f18927c) {
            return false;
        }
        Objects.requireNonNull(ahVar);
        byte[] bArr = this.f18925a;
        int i7 = this.f18926b;
        int i8 = this.f18928d;
        this.f18928d = i8 + 1;
        ahVar.c(bArr[i7 + i8]);
        return true;
    }
}
