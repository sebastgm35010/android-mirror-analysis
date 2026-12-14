package com.google.android.libraries.navigation.internal.yc;

/* JADX INFO: loaded from: classes4.dex */
final class lu extends fu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient ez f40150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient er f40151b;

    public lu(ez ezVar, er erVar) {
        this.f40150a = ezVar;
        this.f40151b = erVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg
    public final int a(Object[] objArr, int i7) {
        return this.f40151b.a(objArr, i7);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f40150a.get(obj) != null;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.fu, com.google.android.libraries.navigation.internal.yc.eg
    public final er d() {
        return this.f40151b;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.fu, com.google.android.libraries.navigation.internal.yc.eg, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: e */
    public final nj listIterator() {
        return this.f40151b.iterator();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg
    public final boolean f() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f40150a.size();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.fu, com.google.android.libraries.navigation.internal.yc.eg
    public Object writeReplace() {
        return super.writeReplace();
    }
}
