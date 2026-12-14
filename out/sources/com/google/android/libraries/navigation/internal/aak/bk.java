package com.google.android.libraries.navigation.internal.aak;

import android.content.Context;
import android.content.ContextWrapper;

/* JADX INFO: loaded from: classes4.dex */
public final class bk implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f7336a;

    public bk(com.google.android.libraries.navigation.internal.aff.a aVar) {
        this.f7336a = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        Context baseContext = ((com.google.android.libraries.navigation.internal.aaf.be) ((com.google.android.libraries.navigation.internal.ael.g) this.f7336a).f18183a).f6308a;
        while (baseContext instanceof ContextWrapper) {
            baseContext = ((ContextWrapper) baseContext).getBaseContext();
        }
        Context applicationContext = baseContext.getApplicationContext();
        com.google.android.libraries.navigation.internal.ael.j.d(applicationContext);
        return applicationContext;
    }
}
