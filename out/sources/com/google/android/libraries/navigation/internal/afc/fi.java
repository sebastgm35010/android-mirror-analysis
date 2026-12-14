package com.google.android.libraries.navigation.internal.afc;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class fi implements Map.Entry, ew {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ fo f19840b;

    public fi(fo foVar) {
        this.f19840b = foVar;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return Objects.equals(this.f19840b.f19856a[this.f19839a], entry.getKey()) && Objects.equals(this.f19840b.f19857b[this.f19839a], entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f19840b.f19856a[this.f19839a];
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f19840b.f19857b[this.f19839a];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.f19840b.f19856a[this.f19839a];
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f19840b.f19857b[this.f19839a];
        return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object[] objArr = this.f19840b.f19857b;
        int i7 = this.f19839a;
        Object obj2 = objArr[i7];
        objArr[i7] = obj;
        return obj2;
    }

    public final String toString() {
        fo foVar = this.f19840b;
        Object[] objArr = foVar.f19856a;
        int i7 = this.f19839a;
        return String.valueOf(objArr[i7]) + "=>" + String.valueOf(foVar.f19857b[i7]);
    }

    public fi(fo foVar, int i7) {
        this.f19840b = foVar;
        this.f19839a = i7;
    }
}
