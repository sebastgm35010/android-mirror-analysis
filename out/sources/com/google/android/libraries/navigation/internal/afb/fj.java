package com.google.android.libraries.navigation.internal.afb;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class fj implements Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ fp f19502b;

    public fj(fp fpVar) {
        this.f19502b = fpVar;
    }

    public final long a() {
        return this.f19502b.f19518a[this.f19501a];
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return this.f19502b.f19518a[this.f19501a] == ((Long) entry.getKey()).longValue() && this.f19502b.f19519b[this.f19501a] == entry.getValue();
    }

    @Override // java.util.Map.Entry
    @Deprecated
    public final /* bridge */ /* synthetic */ Object getKey() {
        return Long.valueOf(this.f19502b.f19518a[this.f19501a]);
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f19502b.f19519b[this.f19501a];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        fp fpVar = this.f19502b;
        long[] jArr = fpVar.f19518a;
        int i7 = this.f19501a;
        int iC = com.google.android.libraries.navigation.internal.aew.e.c(jArr[i7]);
        Object obj = fpVar.f19519b[i7];
        return (obj == null ? 0 : System.identityHashCode(obj)) ^ iC;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object[] objArr = this.f19502b.f19519b;
        int i7 = this.f19501a;
        Object obj2 = objArr[i7];
        objArr[i7] = obj;
        return obj2;
    }

    public final String toString() {
        fp fpVar = this.f19502b;
        long[] jArr = fpVar.f19518a;
        int i7 = this.f19501a;
        return jArr[i7] + "=>" + String.valueOf(fpVar.f19519b[i7]);
    }

    public fj(fp fpVar, int i7) {
        this.f19502b = fpVar;
        this.f19501a = i7;
    }
}
