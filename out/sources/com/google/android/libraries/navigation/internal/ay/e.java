package com.google.android.libraries.navigation.internal.ay;

import com.google.android.libraries.navigation.internal.ael.f;
import com.google.android.libraries.navigation.internal.ael.g;
import com.google.android.libraries.navigation.internal.ael.j;
import com.google.android.libraries.navigation.internal.ya.an;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f20361a;

    public e(com.google.android.libraries.navigation.internal.aff.a aVar) {
        this.f20361a = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final c a() {
        an anVar = (an) ((g) this.f20361a).f18183a;
        c cVarB = anVar.g() ? ((a) anVar.c()).b() : new c();
        j.d(cVarB);
        return cVarB;
    }
}
