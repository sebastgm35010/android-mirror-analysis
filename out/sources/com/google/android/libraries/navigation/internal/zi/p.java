package com.google.android.libraries.navigation.internal.zi;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class p implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f42465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f42466b;

    public p(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2) {
        this.f42465a = aVar;
        this.f42466b = aVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        e6.e eVar = (e6.e) this.f42465a.a();
        Iterator it = ((com.google.android.libraries.navigation.internal.ael.p) this.f42466b).a().iterator();
        while (it.hasNext()) {
            eVar.a((e6.m.a) it.next());
        }
        com.google.android.libraries.navigation.internal.ael.j.d(eVar);
        return eVar;
    }
}
