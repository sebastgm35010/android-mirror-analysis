package com.google.android.libraries.navigation.internal.yz;

import com.google.android.libraries.navigation.internal.yc.di;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class b extends di {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Map.Entry f42154a;

    public b(Map.Entry entry) {
        this.f42154a = entry;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.di
    protected final Map.Entry a() {
        return this.f42154a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.di, com.google.android.libraries.navigation.internal.yc.dk
    protected final /* synthetic */ Object aF() {
        return this.f42154a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.di, java.util.Map.Entry
    public final /* bridge */ /* synthetic */ Object getValue() {
        return new i((List) this.f42154a.getValue());
    }
}
