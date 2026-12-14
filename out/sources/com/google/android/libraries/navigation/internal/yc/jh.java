package com.google.android.libraries.navigation.internal.yc;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class jh extends aj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Map.Entry f40081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ jo f40082b;

    public jh(Map.Entry entry, jo joVar) {
        this.f40081a = entry;
        this.f40082b = joVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.aj, java.util.Map.Entry
    public final Object getKey() {
        return this.f40081a.getKey();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.aj, java.util.Map.Entry
    public final Object getValue() {
        Map.Entry entry = this.f40081a;
        entry.getKey();
        return this.f40082b.a(entry.getValue());
    }
}
