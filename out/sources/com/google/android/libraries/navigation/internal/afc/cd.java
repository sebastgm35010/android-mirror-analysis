package com.google.android.libraries.navigation.internal.afc;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class cd implements Map.Entry, br {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ cj f19682b;

    public cd(cj cjVar) {
        this.f19682b = cjVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.br
    public final int a() {
        return this.f19682b.f19699b[this.f19681a];
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return Objects.equals(this.f19682b.f19698a[this.f19681a], entry.getKey()) && this.f19682b.f19699b[this.f19681a] == ((Integer) entry.getValue()).intValue();
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f19682b.f19698a[this.f19681a];
    }

    @Override // java.util.Map.Entry
    @Deprecated
    public final /* bridge */ /* synthetic */ Object getValue() {
        return Integer.valueOf(this.f19682b.f19699b[this.f19681a]);
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.f19682b.f19698a[this.f19681a];
        return (obj == null ? 0 : obj.hashCode()) ^ this.f19682b.f19699b[this.f19681a];
    }

    @Override // java.util.Map.Entry
    @Deprecated
    public final /* bridge */ /* synthetic */ Object setValue(Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        int[] iArr = this.f19682b.f19699b;
        int i7 = this.f19681a;
        int i8 = iArr[i7];
        iArr[i7] = iIntValue;
        return Integer.valueOf(i8);
    }

    public final String toString() {
        cj cjVar = this.f19682b;
        Object[] objArr = cjVar.f19698a;
        int i7 = this.f19681a;
        return String.valueOf(objArr[i7]) + "=>" + cjVar.f19699b[i7];
    }

    public cd(cj cjVar, int i7) {
        this.f19682b = cjVar;
        this.f19681a = i7;
    }
}
