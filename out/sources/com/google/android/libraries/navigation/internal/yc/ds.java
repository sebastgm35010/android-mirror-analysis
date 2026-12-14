package com.google.android.libraries.navigation.internal.yc;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class ds extends dy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ dz f39822a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ds(dz dzVar) {
        super(dzVar);
        this.f39822a = dzVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dy
    public final /* bridge */ /* synthetic */ Object a(int i7) {
        return new dq(this.f39822a, i7);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            int iB = this.f39822a.b(key);
            if (iB != -1 && com.google.android.libraries.navigation.internal.ya.am.a(value, this.f39822a.f39834b[iB])) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Object value = entry.getValue();
        int iB = ed.b(key);
        int iC = this.f39822a.c(key, iB);
        if (iC == -1 || !com.google.android.libraries.navigation.internal.ya.am.a(value, this.f39822a.f39834b[iC])) {
            return false;
        }
        this.f39822a.i(iC, iB);
        return true;
    }
}
