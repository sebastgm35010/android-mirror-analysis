package com.google.android.libraries.navigation.internal.ip;

import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.ze.bl;

/* JADX INFO: loaded from: classes4.dex */
public final class ac implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26663a;

    public ac(com.google.android.libraries.navigation.internal.aff.a aVar) {
        this.f26663a = aVar;
    }

    public static bl c(com.google.android.libraries.navigation.internal.io.ai aiVar) {
        bl blVar = (bl) aiVar.a(ap.TILE_PREP_THREADPOOL);
        com.google.android.libraries.navigation.internal.ael.j.d(blVar);
        return blVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final bl a() {
        return c((com.google.android.libraries.navigation.internal.io.ai) this.f26663a.a());
    }
}
