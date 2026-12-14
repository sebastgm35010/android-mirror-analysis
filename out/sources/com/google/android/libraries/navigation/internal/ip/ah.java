package com.google.android.libraries.navigation.internal.ip;

import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.ze.bl;

/* JADX INFO: loaded from: classes4.dex */
public final class ah implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26670b;

    public ah(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2) {
        this.f26669a = aVar;
        this.f26670b = aVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        bl blVarA = ((com.google.android.libraries.navigation.internal.md.b) this.f26670b).a().a((bl) ((com.google.android.libraries.navigation.internal.io.ai) this.f26669a.a()).a(ap.LIGHTWEIGHT_THREADPOOL));
        com.google.android.libraries.navigation.internal.ael.j.d(blVarA);
        return blVarA;
    }
}
