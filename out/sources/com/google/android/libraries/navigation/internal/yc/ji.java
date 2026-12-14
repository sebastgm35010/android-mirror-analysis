package com.google.android.libraries.navigation.internal.yc;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class ji implements com.google.android.libraries.navigation.internal.ya.aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ jo f40083a;

    public ji(jo joVar) {
        this.f40083a = joVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ya.aa
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        jo joVar = this.f40083a;
        com.google.android.libraries.navigation.internal.ya.ar.q(joVar);
        com.google.android.libraries.navigation.internal.ya.ar.q(entry);
        return new jh(entry, joVar);
    }
}
