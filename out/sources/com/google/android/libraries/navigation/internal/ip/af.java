package com.google.android.libraries.navigation.internal.ip;

import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.ze.bl;

/* JADX INFO: loaded from: classes4.dex */
public final class af implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26666b;

    public af(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2) {
        this.f26665a = aVar;
        this.f26666b = aVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        bl blVarA = ((com.google.android.libraries.navigation.internal.md.b) this.f26666b).a().a((bl) ((com.google.android.libraries.navigation.internal.io.ai) this.f26665a.a()).a(ap.BACKGROUND_THREADPOOL));
        com.google.android.libraries.navigation.internal.ael.j.d(blVarA);
        return blVarA;
    }
}
