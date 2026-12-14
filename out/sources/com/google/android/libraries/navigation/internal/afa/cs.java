package com.google.android.libraries.navigation.internal.afa;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class cs implements Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ cy f19141b;

    public cs(cy cyVar) {
        this.f19141b = cyVar;
    }

    public final int a() {
        return this.f19141b.f19157a[this.f19140a];
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return this.f19141b.f19157a[this.f19140a] == ((Integer) entry.getKey()).intValue() && this.f19141b.f19158b[this.f19140a] == entry.getValue();
    }

    @Override // java.util.Map.Entry
    @Deprecated
    public final /* bridge */ /* synthetic */ Object getKey() {
        return Integer.valueOf(this.f19141b.f19157a[this.f19140a]);
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f19141b.f19158b[this.f19140a];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        cy cyVar = this.f19141b;
        int[] iArr = cyVar.f19157a;
        int i7 = this.f19140a;
        int i8 = iArr[i7];
        Object obj = cyVar.f19158b[i7];
        return (obj == null ? 0 : System.identityHashCode(obj)) ^ i8;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object[] objArr = this.f19141b.f19158b;
        int i7 = this.f19140a;
        Object obj2 = objArr[i7];
        objArr[i7] = obj;
        return obj2;
    }

    public final String toString() {
        cy cyVar = this.f19141b;
        int[] iArr = cyVar.f19157a;
        int i7 = this.f19140a;
        return iArr[i7] + "=>" + String.valueOf(cyVar.f19158b[i7]);
    }

    public cs(cy cyVar, int i7) {
        this.f19141b = cyVar;
        this.f19140a = i7;
    }
}
