package com.google.android.libraries.navigation.internal.afb;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class ek implements Map.Entry, dy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ eq f19461b;

    public ek(eq eqVar) {
        this.f19461b = eqVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.dy
    public final long a() {
        return this.f19461b.f19477a[this.f19460a];
    }

    @Override // java.util.Map.Entry
    @Deprecated
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Long getKey() {
        return Long.valueOf(this.f19461b.f19477a[this.f19460a]);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return this.f19461b.f19477a[this.f19460a] == ((Long) entry.getKey()).longValue() && Objects.equals(this.f19461b.f19478b[this.f19460a], entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f19461b.f19478b[this.f19460a];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        eq eqVar = this.f19461b;
        long[] jArr = eqVar.f19477a;
        int i7 = this.f19460a;
        int iC = com.google.android.libraries.navigation.internal.aew.e.c(jArr[i7]);
        Object obj = eqVar.f19478b[i7];
        return (obj == null ? 0 : obj.hashCode()) ^ iC;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object[] objArr = this.f19461b.f19478b;
        int i7 = this.f19460a;
        Object obj2 = objArr[i7];
        objArr[i7] = obj;
        return obj2;
    }

    public final String toString() {
        eq eqVar = this.f19461b;
        long[] jArr = eqVar.f19477a;
        int i7 = this.f19460a;
        return jArr[i7] + "=>" + String.valueOf(eqVar.f19478b[i7]);
    }

    public ek(eq eqVar, int i7) {
        this.f19461b = eqVar;
        this.f19460a = i7;
    }
}
