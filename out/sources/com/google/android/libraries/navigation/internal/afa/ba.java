package com.google.android.libraries.navigation.internal.afa;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes4.dex */
public final class ba implements Map.Entry, bh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ be f19067b;

    public ba(be beVar) {
        this.f19067b = beVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.bh
    public final int a() {
        return this.f19067b.f19075a[this.f19066a];
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return this.f19067b.f19075a[this.f19066a] == ((Integer) entry.getKey()).intValue() && Objects.equals(this.f19067b.f19076b[this.f19066a], entry.getValue());
    }

    @Override // java.util.Map.Entry
    @Deprecated
    public final /* bridge */ /* synthetic */ Object getKey() {
        return Integer.valueOf(this.f19067b.f19075a[this.f19066a]);
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f19067b.f19076b[this.f19066a];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        be beVar = this.f19067b;
        int[] iArr = beVar.f19075a;
        int i7 = this.f19066a;
        int i8 = iArr[i7];
        Object obj = beVar.f19076b[i7];
        return (obj == null ? 0 : obj.hashCode()) ^ i8;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object[] objArr = this.f19067b.f19076b;
        int i7 = this.f19066a;
        Object obj2 = objArr[i7];
        objArr[i7] = obj;
        return obj2;
    }

    public final String toString() {
        be beVar = this.f19067b;
        int[] iArr = beVar.f19075a;
        int i7 = this.f19066a;
        return iArr[i7] + "=>" + String.valueOf(beVar.f19076b[i7]);
    }

    public ba(be beVar, int i7) {
        this.f19067b = beVar;
        this.f19066a = i7;
    }
}
