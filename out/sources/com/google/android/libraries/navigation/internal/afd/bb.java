package com.google.android.libraries.navigation.internal.afd;

import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class bb extends az {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f20129a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f20130c;

    protected bb(int i7) {
        super(i7);
        this.f20130c = -1;
        this.f20129a = false;
    }

    protected abstract int a();

    @Override // com.google.android.libraries.navigation.internal.afd.az, com.google.android.libraries.navigation.internal.afd.ay
    /* JADX INFO: renamed from: aU */
    public final ay trySplit() {
        int iG = g();
        int i7 = this.f20124b;
        int iG2 = g();
        int i8 = this.f20124b;
        int i9 = ((iG2 - i8) / 2) + i7;
        ay ayVarB = null;
        if (i9 != i8 && i9 != iG) {
            if (i9 < i8 || i9 > iG) {
                throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.m(iG, i8, i9, "splitPoint ", " outside of range of current position ", " and range end "));
            }
            ayVarB = b(i8, i9);
            this.f20124b = i9;
        }
        if (!this.f20129a && ayVarB != null) {
            this.f20130c = a();
            this.f20129a = true;
        }
        return ayVarB;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.az
    protected final int g() {
        return this.f20129a ? this.f20130c : a();
    }

    @Override // com.google.android.libraries.navigation.internal.afd.az, com.google.android.libraries.navigation.internal.afd.i, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* bridge */ /* synthetic */ Spliterator.OfPrimitive trySplit() {
        return trySplit();
    }

    protected bb(int i7, int i8) {
        super(i7);
        this.f20130c = i8;
        this.f20129a = true;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.az, com.google.android.libraries.navigation.internal.afd.i, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* bridge */ /* synthetic */ Spliterator trySplit() {
        return trySplit();
    }
}
