package com.google.android.libraries.navigation.internal.yc;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class b extends di {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ g f39746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map.Entry f39747b;

    public b(g gVar, Map.Entry entry) {
        this.f39746a = gVar;
        this.f39747b = entry;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.di
    protected final Map.Entry a() {
        return this.f39747b;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.di, com.google.android.libraries.navigation.internal.yc.dk
    protected final /* synthetic */ Object aF() {
        return this.f39747b;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.di, java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f39746a.b(obj);
        com.google.android.libraries.navigation.internal.ya.ar.l(this.f39746a.entrySet().contains(this), "entry no longer in map");
        if (com.google.android.libraries.navigation.internal.ya.am.a(obj, getValue())) {
            return obj;
        }
        com.google.android.libraries.navigation.internal.ya.ar.f(!this.f39746a.containsValue(obj), "value already present: %s", obj);
        Object value = this.f39747b.setValue(obj);
        com.google.android.libraries.navigation.internal.ya.ar.l(com.google.android.libraries.navigation.internal.ya.am.a(obj, this.f39746a.get(getKey())), "entry no longer in map");
        this.f39746a.j(getKey(), true, value, obj);
        return value;
    }
}
