package com.google.android.libraries.navigation.internal.afb;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class bo implements Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ bu f19323b;

    public bo(bu buVar) {
        this.f19323b = buVar;
    }

    public final int a() {
        return this.f19323b.f19340b[this.f19322a];
    }

    public final long b() {
        return this.f19323b.f19339a[this.f19322a];
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return this.f19323b.f19339a[this.f19322a] == ((Long) entry.getKey()).longValue() && this.f19323b.f19340b[this.f19322a] == ((Integer) entry.getValue()).intValue();
    }

    @Override // java.util.Map.Entry
    @Deprecated
    public final /* bridge */ /* synthetic */ Object getKey() {
        return Long.valueOf(this.f19323b.f19339a[this.f19322a]);
    }

    @Override // java.util.Map.Entry
    @Deprecated
    public final /* bridge */ /* synthetic */ Object getValue() {
        return Integer.valueOf(this.f19323b.f19340b[this.f19322a]);
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        bu buVar = this.f19323b;
        long[] jArr = buVar.f19339a;
        int i7 = this.f19322a;
        return buVar.f19340b[i7] ^ com.google.android.libraries.navigation.internal.aew.e.c(jArr[i7]);
    }

    @Override // java.util.Map.Entry
    @Deprecated
    public final /* bridge */ /* synthetic */ Object setValue(Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        int[] iArr = this.f19323b.f19340b;
        int i7 = this.f19322a;
        int i8 = iArr[i7];
        iArr[i7] = iIntValue;
        return Integer.valueOf(i8);
    }

    public final String toString() {
        bu buVar = this.f19323b;
        long[] jArr = buVar.f19339a;
        int i7 = this.f19322a;
        return jArr[i7] + "=>" + buVar.f19340b[i7];
    }

    public bo(bu buVar, int i7) {
        this.f19323b = buVar;
        this.f19322a = i7;
    }
}
