package com.google.android.libraries.navigation.internal.afa;

import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class fl extends fh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f19269a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f19270c;

    protected fl(int i7) {
        super(i7);
        this.f19270c = -1;
        this.f19269a = false;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.fh, com.google.android.libraries.navigation.internal.afa.fg
    /* JADX INFO: renamed from: aL */
    public final fg trySplit() {
        fg fgVarTrySplit = super.trySplit();
        if (!this.f19269a && fgVarTrySplit != null) {
            this.f19270c = b();
            this.f19269a = true;
        }
        return fgVarTrySplit;
    }

    protected abstract int b();

    @Override // com.google.android.libraries.navigation.internal.afa.fh
    protected final int e() {
        return this.f19269a ? this.f19270c : b();
    }

    @Override // com.google.android.libraries.navigation.internal.afa.fh, com.google.android.libraries.navigation.internal.afa.r, java.util.Spliterator.OfInt, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* bridge */ /* synthetic */ Spliterator.OfInt trySplit() {
        return trySplit();
    }

    protected fl(int i7, int i8) {
        super(i7);
        this.f19270c = i8;
        this.f19269a = true;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.fh, com.google.android.libraries.navigation.internal.afa.r, java.util.Spliterator.OfInt, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* bridge */ /* synthetic */ Spliterator.OfPrimitive trySplit() {
        return trySplit();
    }

    @Override // com.google.android.libraries.navigation.internal.afa.fh, com.google.android.libraries.navigation.internal.afa.r, java.util.Spliterator.OfInt, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* bridge */ /* synthetic */ Spliterator trySplit() {
        return trySplit();
    }
}
