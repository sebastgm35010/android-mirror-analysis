package com.google.android.libraries.navigation.internal.afa;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class bt implements Map.Entry, bh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ bz f19101b;

    public bt(bz bzVar) {
        this.f19101b = bzVar;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.bh
    public final int a() {
        return this.f19101b.f19117a[this.f19100a];
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return this.f19101b.f19117a[this.f19100a] == ((Integer) entry.getKey()).intValue() && Objects.equals(this.f19101b.f19118b[this.f19100a], entry.getValue());
    }

    @Override // java.util.Map.Entry
    @Deprecated
    public final /* bridge */ /* synthetic */ Object getKey() {
        return Integer.valueOf(this.f19101b.f19117a[this.f19100a]);
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f19101b.f19118b[this.f19100a];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        bz bzVar = this.f19101b;
        int[] iArr = bzVar.f19117a;
        int i7 = this.f19100a;
        int i8 = iArr[i7];
        Object obj = bzVar.f19118b[i7];
        return (obj == null ? 0 : obj.hashCode()) ^ i8;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object[] objArr = this.f19101b.f19118b;
        int i7 = this.f19100a;
        Object obj2 = objArr[i7];
        objArr[i7] = obj;
        return obj2;
    }

    public final String toString() {
        bz bzVar = this.f19101b;
        int[] iArr = bzVar.f19117a;
        int i7 = this.f19100a;
        return iArr[i7] + "=>" + String.valueOf(bzVar.f19118b[i7]);
    }

    public bt(bz bzVar, int i7) {
        this.f19101b = bzVar;
        this.f19100a = i7;
    }
}
