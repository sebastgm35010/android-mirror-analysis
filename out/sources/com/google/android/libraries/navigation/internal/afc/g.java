package com.google.android.libraries.navigation.internal.afc;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements dc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Object f19880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected long f19881b;

    public g() {
    }

    public g(Object obj, long j7) {
        this.f19880a = obj;
        this.f19881b = j7;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.dc
    public final long a() {
        return this.f19881b;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        if (obj instanceof dc) {
            dc dcVar = (dc) obj;
            return Objects.equals(this.f19880a, dcVar.getKey()) && this.f19881b == dcVar.a();
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Object value = entry.getValue();
        return value != null && (value instanceof Long) && Objects.equals(this.f19880a, key) && this.f19881b == ((Long) value).longValue();
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f19880a;
    }

    @Override // java.util.Map.Entry
    public final /* bridge */ /* synthetic */ Object getValue() {
        return Long.valueOf(this.f19881b);
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.f19880a;
        return (obj == null ? 0 : obj.hashCode()) ^ com.google.android.libraries.navigation.internal.aew.e.c(this.f19881b);
    }

    @Override // java.util.Map.Entry
    public final /* bridge */ /* synthetic */ Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        return String.valueOf(this.f19880a) + "->" + this.f19881b;
    }
}
