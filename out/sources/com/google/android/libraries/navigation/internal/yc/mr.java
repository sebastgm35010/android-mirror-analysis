package com.google.android.libraries.navigation.internal.yc;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class mr extends di {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Map.Entry f40191a;

    public mr(Map.Entry entry) {
        this.f40191a = entry;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.di
    protected final Map.Entry a() {
        return this.f40191a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.di, com.google.android.libraries.navigation.internal.yc.dk
    protected final /* synthetic */ Object aF() {
        return this.f40191a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.di, java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return com.google.android.libraries.navigation.internal.ya.am.a(getKey(), entry.getKey()) && com.google.android.libraries.navigation.internal.ya.am.a(getValue(), entry.getValue());
    }

    @Override // com.google.android.libraries.navigation.internal.yc.di, java.util.Map.Entry
    public final Object setValue(Object obj) {
        com.google.android.libraries.navigation.internal.ya.ar.q(obj);
        return super.setValue(obj);
    }
}
