package com.google.android.libraries.navigation.internal.aex;

import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class bg extends be {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f18929a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f18930c;

    protected bg(int i7) {
        super(i7);
        this.f18930c = -1;
        this.f18929a = false;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.be, com.google.android.libraries.navigation.internal.aex.bd
    /* JADX INFO: renamed from: aK */
    public final bd trySplit() {
        int iG = g();
        int i7 = this.f18924b;
        int iG2 = g();
        int i8 = this.f18924b;
        int i9 = ((iG2 - i8) / 2) + i7;
        bd bdVarC = null;
        if (i9 != i8 && i9 != iG) {
            if (i9 < i8 || i9 > iG) {
                throw new IndexOutOfBoundsException(com.google.android.libraries.navigation.internal.b.b.m(iG, i8, i9, "splitPoint ", " outside of range of current position ", " and range end "));
            }
            bdVarC = c(i8, i9);
            this.f18924b = i9;
        }
        if (!this.f18929a && bdVarC != null) {
            this.f18930c = b();
            this.f18929a = true;
        }
        return bdVarC;
    }

    protected abstract int b();

    @Override // com.google.android.libraries.navigation.internal.aex.be
    protected final int g() {
        return this.f18929a ? this.f18930c : b();
    }

    @Override // com.google.android.libraries.navigation.internal.aex.be, com.google.android.libraries.navigation.internal.aex.j, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* bridge */ /* synthetic */ Spliterator.OfPrimitive trySplit() {
        return trySplit();
    }

    protected bg(int i7, int i8) {
        super(i7);
        this.f18930c = i8;
        this.f18929a = true;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.be, com.google.android.libraries.navigation.internal.aex.j, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* bridge */ /* synthetic */ Spliterator trySplit() {
        return trySplit();
    }
}
