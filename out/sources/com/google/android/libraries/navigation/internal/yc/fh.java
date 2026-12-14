package com.google.android.libraries.navigation.internal.yc;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class fh extends eg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ez f39891a;

    public fh(ez ezVar) {
        this.f39891a = ezVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return obj != null && gx.g(new fe(this), obj);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg
    public final er d() {
        return new ff(this.f39891a.entrySet().d());
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg
    /* JADX INFO: renamed from: e */
    public final nj listIterator() {
        return new fe(this);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg
    public final boolean f() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: iterator */
    public final /* synthetic */ Iterator listIterator() {
        return new fe(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f39891a.size();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg
    public Object writeReplace() {
        return new fg(this.f39891a);
    }
}
