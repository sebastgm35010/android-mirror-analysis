package com.google.android.libraries.navigation.internal.yc;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class eh extends aj implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f39854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object f39855b;

    public eh(Object obj, Object obj2) {
        this.f39854a = obj;
        this.f39855b = obj2;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.aj, java.util.Map.Entry
    public final Object getKey() {
        return this.f39854a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.aj, java.util.Map.Entry
    public final Object getValue() {
        return this.f39855b;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.aj, java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }
}
