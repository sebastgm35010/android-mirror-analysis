package com.google.android.libraries.navigation.internal.adh;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class cf implements Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map.Entry f15167a;

    public cf(Map.Entry entry) {
        this.f15167a = entry;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f15167a.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (((ch) this.f15167a.getValue()) == null) {
            return null;
        }
        throw null;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (!(obj instanceof cy)) {
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }
        ch chVar = (ch) this.f15167a.getValue();
        cy cyVar = chVar.f15169a;
        chVar.f15170b = null;
        chVar.f15169a = (cy) obj;
        return cyVar;
    }
}
