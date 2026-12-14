package com.google.android.libraries.navigation.internal.yc;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class fl extends eg {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final fo f39900a;

    public fl(fo foVar) {
        this.f39900a = foVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return this.f39900a.y(entry.getKey(), entry.getValue());
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: e */
    public final nj listIterator() {
        return new fi(this.f39900a);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg
    public final boolean f() {
        throw null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f39900a.size;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg
    public Object writeReplace() {
        return super.writeReplace();
    }
}
