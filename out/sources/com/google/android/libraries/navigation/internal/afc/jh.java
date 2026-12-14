package com.google.android.libraries.navigation.internal.afc;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class jh implements Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f20010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ jn f20011b;

    public jh(jn jnVar) {
        this.f20011b = jnVar;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return this.f20011b.f20027a[this.f20010a] == entry.getKey() && Objects.equals(this.f20011b.f20028b[this.f20010a], entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f20011b.f20027a[this.f20010a];
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f20011b.f20028b[this.f20010a];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        jn jnVar = this.f20011b;
        Object[] objArr = jnVar.f20027a;
        int i7 = this.f20010a;
        int iIdentityHashCode = System.identityHashCode(objArr[i7]);
        Object obj = jnVar.f20028b[i7];
        return (obj == null ? 0 : obj.hashCode()) ^ iIdentityHashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object[] objArr = this.f20011b.f20028b;
        int i7 = this.f20010a;
        Object obj2 = objArr[i7];
        objArr[i7] = obj;
        return obj2;
    }

    public final String toString() {
        jn jnVar = this.f20011b;
        Object[] objArr = jnVar.f20027a;
        int i7 = this.f20010a;
        return String.valueOf(objArr[i7]) + "=>" + String.valueOf(jnVar.f20028b[i7]);
    }

    public jh(jn jnVar, int i7) {
        this.f20011b = jnVar;
        this.f20010a = i7;
    }
}
