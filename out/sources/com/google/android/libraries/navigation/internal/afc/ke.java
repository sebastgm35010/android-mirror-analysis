package com.google.android.libraries.navigation.internal.afc;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class ke implements Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f20050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ kk f20051b;

    public ke(kk kkVar) {
        this.f20051b = kkVar;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return this.f20051b.f20067a[this.f20050a] == entry.getKey() && this.f20051b.f20068b[this.f20050a] == entry.getValue();
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f20051b.f20067a[this.f20050a];
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f20051b.f20068b[this.f20050a];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        kk kkVar = this.f20051b;
        Object[] objArr = kkVar.f20067a;
        int i7 = this.f20050a;
        int iIdentityHashCode = System.identityHashCode(objArr[i7]);
        Object obj = kkVar.f20068b[i7];
        return (obj == null ? 0 : System.identityHashCode(obj)) ^ iIdentityHashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object[] objArr = this.f20051b.f20068b;
        int i7 = this.f20050a;
        Object obj2 = objArr[i7];
        objArr[i7] = obj;
        return obj2;
    }

    public final String toString() {
        kk kkVar = this.f20051b;
        Object[] objArr = kkVar.f20067a;
        int i7 = this.f20050a;
        return String.valueOf(objArr[i7]) + "=>" + String.valueOf(kkVar.f20068b[i7]);
    }

    public ke(kk kkVar, int i7) {
        this.f20051b = kkVar;
        this.f20050a = i7;
    }
}
