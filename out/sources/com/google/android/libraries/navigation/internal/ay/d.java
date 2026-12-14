package com.google.android.libraries.navigation.internal.ay;

import com.google.android.libraries.navigation.internal.ael.f;
import com.google.android.libraries.navigation.internal.ael.g;
import com.google.android.libraries.navigation.internal.ael.j;
import com.google.android.libraries.navigation.internal.ya.an;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f20360a;

    public d(com.google.android.libraries.navigation.internal.aff.a aVar) {
        this.f20360a = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final b a() {
        an anVar = (an) ((g) this.f20360a).f18183a;
        b bVarA = anVar.g() ? ((a) anVar.c()).a() : new b();
        j.d(bVarA);
        return bVarA;
    }
}
