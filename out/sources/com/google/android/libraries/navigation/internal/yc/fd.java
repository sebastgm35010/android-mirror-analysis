package com.google.android.libraries.navigation.internal.yc;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class fd extends gj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ez f39886a;

    public fd(ez ezVar) {
        this.f39886a = ezVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f39886a.containsKey(obj);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.gj, com.google.android.libraries.navigation.internal.yc.fu, com.google.android.libraries.navigation.internal.yc.eg
    /* JADX INFO: renamed from: e */
    public final nj listIterator() {
        return this.f39886a.b();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg
    public final boolean f() {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.gj
    public final Object h(int i7) {
        return ((Map.Entry) this.f39886a.entrySet().d().get(i7)).getKey();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.gj, com.google.android.libraries.navigation.internal.yc.fu, com.google.android.libraries.navigation.internal.yc.eg, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: iterator */
    public final /* bridge */ /* synthetic */ Iterator listIterator() {
        return listIterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f39886a.size();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.gj, com.google.android.libraries.navigation.internal.yc.fu, com.google.android.libraries.navigation.internal.yc.eg
    public Object writeReplace() {
        return new fc(this.f39886a);
    }
}
