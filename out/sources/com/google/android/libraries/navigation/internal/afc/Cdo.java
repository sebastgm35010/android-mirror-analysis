package com.google.android.libraries.navigation.internal.afc;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.libraries.navigation.internal.afc.do, reason: invalid class name */
/* JADX INFO: loaded from: classes4.dex */
final class Cdo implements Map.Entry, dc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ du f19746b;

    public Cdo(du duVar) {
        this.f19746b = duVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.dc
    public final long a() {
        return this.f19746b.f19763c[this.f19745a];
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return Objects.equals(this.f19746b.f19762b[this.f19745a], entry.getKey()) && this.f19746b.f19763c[this.f19745a] == ((Long) entry.getValue()).longValue();
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f19746b.f19762b[this.f19745a];
    }

    @Override // java.util.Map.Entry
    @Deprecated
    public final /* bridge */ /* synthetic */ Object getValue() {
        return Long.valueOf(this.f19746b.f19763c[this.f19745a]);
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.f19746b.f19762b[this.f19745a];
        return (obj == null ? 0 : obj.hashCode()) ^ com.google.android.libraries.navigation.internal.aew.e.c(this.f19746b.f19763c[this.f19745a]);
    }

    @Override // java.util.Map.Entry
    @Deprecated
    public final /* bridge */ /* synthetic */ Object setValue(Object obj) {
        long jLongValue = ((Long) obj).longValue();
        long[] jArr = this.f19746b.f19763c;
        int i7 = this.f19745a;
        long j7 = jArr[i7];
        jArr[i7] = jLongValue;
        return Long.valueOf(j7);
    }

    public final String toString() {
        du duVar = this.f19746b;
        Object[] objArr = duVar.f19762b;
        int i7 = this.f19745a;
        return String.valueOf(objArr[i7]) + "=>" + duVar.f19763c[i7];
    }

    public Cdo(du duVar, int i7) {
        this.f19746b = duVar;
        this.f19745a = i7;
    }
}
