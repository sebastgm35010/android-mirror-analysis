package com.google.android.libraries.navigation.internal.yc;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class kx extends di {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Map.Entry f40115a;

    public kx(Map.Entry entry) {
        this.f40115a = entry;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.di
    protected final Map.Entry a() {
        return this.f40115a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.di, com.google.android.libraries.navigation.internal.yc.dk
    protected final /* synthetic */ Object aF() {
        return this.f40115a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.di, java.util.Map.Entry
    public final Object setValue(Object obj) {
        lb.b((Class) getKey(), obj);
        return super.setValue(obj);
    }
}
