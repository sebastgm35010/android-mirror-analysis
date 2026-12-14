package com.google.android.libraries.navigation.internal.yz;

import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.di;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class g extends di {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Map.Entry f42160a;

    public g(Map.Entry entry) {
        this.f42160a = entry;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.di
    protected final Map.Entry a() {
        return this.f42160a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.di, com.google.android.libraries.navigation.internal.yc.dk
    protected final /* synthetic */ Object aF() {
        return this.f42160a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.di, java.util.Map.Entry
    public final Object setValue(Object obj) {
        ar.t(obj, "null value in entry (%s, %s)", getKey(), obj);
        return this.f42160a.setValue(obj);
    }
}
