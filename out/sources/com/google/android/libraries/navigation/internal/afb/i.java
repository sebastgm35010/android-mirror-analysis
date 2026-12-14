package com.google.android.libraries.navigation.internal.afb;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class i implements dy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected long f19602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Object f19603b;

    public i() {
    }

    public i(long j7, Object obj) {
        this.f19602a = j7;
        this.f19603b = obj;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.dy
    public final long a() {
        return this.f19602a;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.dy
    public final /* synthetic */ Long b() {
        throw null;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        if (obj instanceof dy) {
            dy dyVar = (dy) obj;
            return this.f19602a == dyVar.a() && Objects.equals(this.f19603b, dyVar.getValue());
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        if (key != null && (key instanceof Long)) {
            Object value = entry.getValue();
            if (this.f19602a == ((Long) key).longValue() && Objects.equals(this.f19603b, value)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final /* bridge */ /* synthetic */ Object getKey() {
        return dx.a(this);
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f19603b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        int iC = com.google.android.libraries.navigation.internal.aew.e.c(this.f19602a);
        Object obj = this.f19603b;
        return iC ^ (obj == null ? 0 : obj.hashCode());
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        return this.f19602a + "->" + String.valueOf(this.f19603b);
    }
}
