package com.google.android.libraries.navigation.internal.afb;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class cp implements Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ cv f19368b;

    public cp(cv cvVar) {
        this.f19368b = cvVar;
    }

    public final long a() {
        return this.f19368b.f19384b[this.f19367a];
    }

    public final long b() {
        return this.f19368b.f19385c[this.f19367a];
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return this.f19368b.f19384b[this.f19367a] == ((Long) entry.getKey()).longValue() && this.f19368b.f19385c[this.f19367a] == ((Long) entry.getValue()).longValue();
    }

    @Override // java.util.Map.Entry
    @Deprecated
    public final /* bridge */ /* synthetic */ Object getKey() {
        return Long.valueOf(this.f19368b.f19384b[this.f19367a]);
    }

    @Override // java.util.Map.Entry
    @Deprecated
    public final /* bridge */ /* synthetic */ Object getValue() {
        return Long.valueOf(this.f19368b.f19385c[this.f19367a]);
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        cv cvVar = this.f19368b;
        long[] jArr = cvVar.f19384b;
        int i7 = this.f19367a;
        return com.google.android.libraries.navigation.internal.aew.e.c(cvVar.f19385c[i7]) ^ com.google.android.libraries.navigation.internal.aew.e.c(jArr[i7]);
    }

    @Override // java.util.Map.Entry
    @Deprecated
    public final /* bridge */ /* synthetic */ Object setValue(Object obj) {
        long jLongValue = ((Long) obj).longValue();
        long[] jArr = this.f19368b.f19385c;
        int i7 = this.f19367a;
        long j7 = jArr[i7];
        jArr[i7] = jLongValue;
        return Long.valueOf(j7);
    }

    public final String toString() {
        cv cvVar = this.f19368b;
        long[] jArr = cvVar.f19384b;
        int i7 = this.f19367a;
        return jArr[i7] + "=>" + cvVar.f19385c[i7];
    }

    public cp(cv cvVar, int i7) {
        this.f19368b = cvVar;
        this.f19367a = i7;
    }
}
