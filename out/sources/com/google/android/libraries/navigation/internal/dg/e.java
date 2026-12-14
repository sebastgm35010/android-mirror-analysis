package com.google.android.libraries.navigation.internal.dg;

import com.google.android.libraries.navigation.internal.ael.f;
import com.google.android.libraries.navigation.internal.ya.an;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f22559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f22560b;

    public e(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2) {
        this.f22559a = aVar;
        this.f22560b = aVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        com.google.android.libraries.navigation.internal.mb.b bVar = (com.google.android.libraries.navigation.internal.mb.b) this.f22559a.a();
        com.google.android.libraries.navigation.internal.jt.a aVar = (com.google.android.libraries.navigation.internal.jt.a) this.f22560b.a();
        return aVar == null ? com.google.android.libraries.navigation.internal.ya.a.f39427a : an.i(new d(aVar, bVar));
    }
}
