package com.google.android.libraries.navigation.internal.afb;

import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class hq extends hm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f19594a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f19595c;

    protected hq(int i7) {
        super(i7);
        this.f19595c = -1;
        this.f19594a = false;
    }

    protected abstract int a();

    @Override // com.google.android.libraries.navigation.internal.afb.hm, com.google.android.libraries.navigation.internal.afb.hl
    /* JADX INFO: renamed from: aO */
    public final hl trySplit() {
        hl hlVarTrySplit = super.trySplit();
        if (!this.f19594a && hlVarTrySplit != null) {
            this.f19595c = a();
            this.f19594a = true;
        }
        return hlVarTrySplit;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.hm
    protected final int e() {
        return this.f19594a ? this.f19595c : a();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.hm, com.google.android.libraries.navigation.internal.afb.x, java.util.Spliterator.OfLong, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* bridge */ /* synthetic */ Spliterator.OfLong trySplit() {
        return trySplit();
    }

    protected hq(int i7, int i8) {
        super(i7);
        this.f19595c = i8;
        this.f19594a = true;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.hm, com.google.android.libraries.navigation.internal.afb.x, java.util.Spliterator.OfLong, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* bridge */ /* synthetic */ Spliterator.OfPrimitive trySplit() {
        return trySplit();
    }

    @Override // com.google.android.libraries.navigation.internal.afb.hm, com.google.android.libraries.navigation.internal.afb.x, java.util.Spliterator.OfLong, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* bridge */ /* synthetic */ Spliterator trySplit() {
        return trySplit();
    }
}
