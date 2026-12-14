package com.google.android.libraries.navigation.internal.adh;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class bv implements Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ by f15134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map.Entry f15135b;

    public bv(by byVar, Map.Entry entry) {
        this.f15134a = byVar;
        this.f15135b = entry;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof Map.Entry) && getKey().equals(((Map.Entry) obj).getKey()) && getValue().equals(getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f15135b.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f15134a.f15140a.a(this.f15135b.getValue());
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f15135b.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object value = this.f15135b.setValue(Integer.valueOf(((bm) obj).a()));
        if (value == null) {
            return null;
        }
        return this.f15134a.f15140a.a(value);
    }
}
