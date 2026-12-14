package com.google.android.libraries.navigation.internal.yc;

/* JADX INFO: loaded from: classes4.dex */
final class fn extends eg {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient fo f39903a;

    public fn(fo foVar) {
        this.f39903a = foVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg
    public final int a(Object[] objArr, int i7) {
        nj njVarListIterator = this.f39903a.map.values().listIterator();
        while (njVarListIterator.hasNext()) {
            i7 = ((eg) njVarListIterator.next()).a(objArr, i7);
        }
        return i7;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f39903a.z(obj);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: e */
    public final nj listIterator() {
        return new fj(this.f39903a);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg
    public final boolean f() {
        throw null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f39903a.size;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg
    public Object writeReplace() {
        return super.writeReplace();
    }
}
