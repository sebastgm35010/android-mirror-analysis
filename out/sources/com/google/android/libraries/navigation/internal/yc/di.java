package com.google.android.libraries.navigation.internal.yc;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class di extends dk implements Map.Entry {
    protected di() {
    }

    protected abstract Map.Entry a();

    @Override // com.google.android.libraries.navigation.internal.yc.dk
    protected /* bridge */ /* synthetic */ Object aF() {
        throw null;
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        return a().equals(obj);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return a().getKey();
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return a().getValue();
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return a().hashCode();
    }

    public Object setValue(Object obj) {
        return a().setValue(obj);
    }
}
