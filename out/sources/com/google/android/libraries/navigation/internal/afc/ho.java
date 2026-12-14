package com.google.android.libraries.navigation.internal.afc;

import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ho extends hk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f19946a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f19947c;

    protected ho(int i7) {
        super(i7);
        this.f19947c = -1;
        this.f19946a = false;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hk, com.google.android.libraries.navigation.internal.afc.hj
    /* JADX INFO: renamed from: b */
    public final hj trySplit() {
        hj hjVarTrySplit = super.trySplit();
        if (!this.f19946a && hjVarTrySplit != null) {
            this.f19947c = d();
            this.f19946a = true;
        }
        return hjVarTrySplit;
    }

    protected abstract int d();

    @Override // com.google.android.libraries.navigation.internal.afc.hk
    protected final int e() {
        return this.f19946a ? this.f19947c : d();
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hk, com.google.android.libraries.navigation.internal.afc.w, java.util.Spliterator
    public final /* bridge */ /* synthetic */ Spliterator trySplit() {
        return trySplit();
    }

    protected ho(int i7, int i8) {
        super(i7);
        this.f19947c = i8;
        this.f19946a = true;
    }
}
