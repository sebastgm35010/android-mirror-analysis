package com.google.android.libraries.navigation.internal.afc;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes4.dex */
public final class ep implements Map.Entry, ew {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ et f19805b;

    public ep(et etVar) {
        this.f19805b = etVar;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return Objects.equals(this.f19805b.f19813a[this.f19804a], entry.getKey()) && Objects.equals(this.f19805b.f19814b[this.f19804a], entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f19805b.f19813a[this.f19804a];
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f19805b.f19814b[this.f19804a];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.f19805b.f19813a[this.f19804a];
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f19805b.f19814b[this.f19804a];
        return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object[] objArr = this.f19805b.f19814b;
        int i7 = this.f19804a;
        Object obj2 = objArr[i7];
        objArr[i7] = obj;
        return obj2;
    }

    public final String toString() {
        et etVar = this.f19805b;
        Object[] objArr = etVar.f19813a;
        int i7 = this.f19804a;
        return String.valueOf(objArr[i7]) + "=>" + String.valueOf(etVar.f19814b[i7]);
    }

    public ep(et etVar, int i7) {
        this.f19805b = etVar;
        this.f19804a = i7;
    }
}
