package com.google.android.libraries.navigation.internal.afb;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes4.dex */
public final class dq implements Map.Entry, dy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ du f19427b;

    public dq(du duVar) {
        this.f19427b = duVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.dy
    public final long a() {
        return this.f19427b.f19435a[this.f19426a];
    }

    @Override // java.util.Map.Entry
    @Deprecated
    /* JADX INFO: renamed from: b */
    public final Long getKey() {
        return Long.valueOf(this.f19427b.f19435a[this.f19426a]);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return this.f19427b.f19435a[this.f19426a] == ((Long) entry.getKey()).longValue() && Objects.equals(this.f19427b.f19436b[this.f19426a], entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f19427b.f19436b[this.f19426a];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        du duVar = this.f19427b;
        long[] jArr = duVar.f19435a;
        int i7 = this.f19426a;
        int iC = com.google.android.libraries.navigation.internal.aew.e.c(jArr[i7]);
        Object obj = duVar.f19436b[i7];
        return (obj == null ? 0 : obj.hashCode()) ^ iC;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object[] objArr = this.f19427b.f19436b;
        int i7 = this.f19426a;
        Object obj2 = objArr[i7];
        objArr[i7] = obj;
        return obj2;
    }

    public final String toString() {
        du duVar = this.f19427b;
        long[] jArr = duVar.f19435a;
        int i7 = this.f19426a;
        return jArr[i7] + "=>" + String.valueOf(duVar.f19436b[i7]);
    }

    public dq(du duVar, int i7) {
        this.f19427b = duVar;
        this.f19426a = i7;
    }
}
