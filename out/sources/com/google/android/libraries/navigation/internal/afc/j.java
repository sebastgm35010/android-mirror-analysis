package com.google.android.libraries.navigation.internal.afc;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class j implements ew {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Object f19999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Object f20000b;

    public j() {
    }

    public j(Object obj, Object obj2) {
        this.f19999a = obj;
        this.f20000b = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        if (obj instanceof ew) {
            ew ewVar = (ew) obj;
            return Objects.equals(this.f19999a, ewVar.getKey()) && Objects.equals(this.f20000b, ewVar.getValue());
        }
        Map.Entry entry = (Map.Entry) obj;
        return Objects.equals(this.f19999a, entry.getKey()) && Objects.equals(this.f20000b, entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f19999a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f20000b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.f19999a;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f20000b;
        return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        return String.valueOf(this.f19999a) + "->" + String.valueOf(this.f20000b);
    }
}
