package com.google.android.libraries.navigation.internal.yc;

/* JADX INFO: loaded from: classes4.dex */
public final class mm extends fu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final transient Object f40184a;

    public mm(Object obj) {
        com.google.android.libraries.navigation.internal.ya.ar.q(obj);
        this.f40184a = obj;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg
    public final int a(Object[] objArr, int i7) {
        objArr[i7] = this.f40184a;
        return i7 + 1;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f40184a.equals(obj);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.fu, com.google.android.libraries.navigation.internal.yc.eg
    public final er d() {
        return er.q(this.f40184a);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.fu, com.google.android.libraries.navigation.internal.yc.eg, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: e */
    public final nj listIterator() {
        return new gw(this.f40184a);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg
    public final boolean f() {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.fu, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f40184a.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return "[" + this.f40184a.toString() + "]";
    }

    @Override // com.google.android.libraries.navigation.internal.yc.fu, com.google.android.libraries.navigation.internal.yc.eg
    public Object writeReplace() {
        return super.writeReplace();
    }
}
