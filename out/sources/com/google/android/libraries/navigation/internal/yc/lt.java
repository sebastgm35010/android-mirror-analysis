package com.google.android.libraries.navigation.internal.yc;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class lt extends fu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient Object[] f40146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final transient int f40147b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient int f40148c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient ez f40149d;

    public lt(ez ezVar, Object[] objArr, int i7, int i8) {
        this.f40149d = ezVar;
        this.f40146a = objArr;
        this.f40148c = i8;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg
    public final int a(Object[] objArr, int i7) {
        return d().a(objArr, i7);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f40149d.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.fu, com.google.android.libraries.navigation.internal.yc.eg, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: e */
    public final nj listIterator() {
        return d().iterator();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg
    public final boolean f() {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.fu
    public final er k() {
        return new ls(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f40148c;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.fu, com.google.android.libraries.navigation.internal.yc.eg
    public Object writeReplace() {
        return super.writeReplace();
    }
}
