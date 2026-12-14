package com.google.android.libraries.navigation.internal.afc;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class ik implements Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ iq f19969b;

    public ik(iq iqVar) {
        this.f19969b = iqVar;
    }

    public final int a() {
        return this.f19969b.f19986b[this.f19968a];
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return this.f19969b.f19985a[this.f19968a] == entry.getKey() && this.f19969b.f19986b[this.f19968a] == ((Integer) entry.getValue()).intValue();
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f19969b.f19985a[this.f19968a];
    }

    @Override // java.util.Map.Entry
    @Deprecated
    public final /* bridge */ /* synthetic */ Object getValue() {
        return Integer.valueOf(this.f19969b.f19986b[this.f19968a]);
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        iq iqVar = this.f19969b;
        Object[] objArr = iqVar.f19985a;
        int i7 = this.f19968a;
        return iqVar.f19986b[i7] ^ System.identityHashCode(objArr[i7]);
    }

    @Override // java.util.Map.Entry
    @Deprecated
    public final /* bridge */ /* synthetic */ Object setValue(Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        int[] iArr = this.f19969b.f19986b;
        int i7 = this.f19968a;
        int i8 = iArr[i7];
        iArr[i7] = iIntValue;
        return Integer.valueOf(i8);
    }

    public final String toString() {
        iq iqVar = this.f19969b;
        Object[] objArr = iqVar.f19985a;
        int i7 = this.f19968a;
        return String.valueOf(objArr[i7]) + "=>" + iqVar.f19986b[i7];
    }

    public ik(iq iqVar, int i7) {
        this.f19969b = iqVar;
        this.f19968a = i7;
    }
}
