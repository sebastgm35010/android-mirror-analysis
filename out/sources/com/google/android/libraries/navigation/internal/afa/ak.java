package com.google.android.libraries.navigation.internal.afa;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class ak implements Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ aq f19031b;

    public ak(aq aqVar) {
        this.f19031b = aqVar;
    }

    public final int a() {
        return this.f19031b.f19047a[this.f19030a];
    }

    public final int b() {
        return this.f19031b.f19048b[this.f19030a];
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return this.f19031b.f19047a[this.f19030a] == ((Integer) entry.getKey()).intValue() && this.f19031b.f19048b[this.f19030a] == ((Integer) entry.getValue()).intValue();
    }

    @Override // java.util.Map.Entry
    @Deprecated
    public final /* bridge */ /* synthetic */ Object getKey() {
        return Integer.valueOf(this.f19031b.f19047a[this.f19030a]);
    }

    @Override // java.util.Map.Entry
    @Deprecated
    public final /* bridge */ /* synthetic */ Object getValue() {
        return Integer.valueOf(this.f19031b.f19048b[this.f19030a]);
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        aq aqVar = this.f19031b;
        int[] iArr = aqVar.f19047a;
        int i7 = this.f19030a;
        return aqVar.f19048b[i7] ^ iArr[i7];
    }

    @Override // java.util.Map.Entry
    @Deprecated
    public final /* bridge */ /* synthetic */ Object setValue(Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        int[] iArr = this.f19031b.f19048b;
        int i7 = this.f19030a;
        int i8 = iArr[i7];
        iArr[i7] = iIntValue;
        return Integer.valueOf(i8);
    }

    public final String toString() {
        aq aqVar = this.f19031b;
        int[] iArr = aqVar.f19047a;
        int i7 = this.f19030a;
        return iArr[i7] + "=>" + aqVar.f19048b[i7];
    }

    public ak(aq aqVar, int i7) {
        this.f19031b = aqVar;
        this.f19030a = i7;
    }
}
