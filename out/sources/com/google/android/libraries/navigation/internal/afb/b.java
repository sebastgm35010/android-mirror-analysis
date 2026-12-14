package com.google.android.libraries.navigation.internal.afb;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected long f19309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected double f19310b;

    public b() {
    }

    public b(long j7, double d7) {
        this.f19309a = j7;
        this.f19310b = d7;
    }

    public final double a() {
        return this.f19310b;
    }

    public final long b() {
        return this.f19309a;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        Object value;
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            return this.f19309a == bVar.b() && Double.doubleToLongBits(this.f19310b) == Double.doubleToLongBits(bVar.a());
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        return key != null && (key instanceof Long) && (value = entry.getValue()) != null && (value instanceof Double) && this.f19309a == ((Long) key).longValue() && Double.doubleToLongBits(this.f19310b) == Double.doubleToLongBits(((Double) value).doubleValue());
    }

    @Override // java.util.Map.Entry
    public final /* bridge */ /* synthetic */ Object getKey() {
        return Long.valueOf(this.f19309a);
    }

    @Override // java.util.Map.Entry
    public final /* bridge */ /* synthetic */ Object getValue() {
        return Double.valueOf(this.f19310b);
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return com.google.android.libraries.navigation.internal.aew.e.c(this.f19309a) ^ com.google.android.libraries.navigation.internal.aew.e.b(this.f19310b);
    }

    @Override // java.util.Map.Entry
    public final /* bridge */ /* synthetic */ Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        return this.f19309a + "->" + this.f19310b;
    }
}
