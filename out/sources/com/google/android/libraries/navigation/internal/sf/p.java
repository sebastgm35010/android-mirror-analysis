package com.google.android.libraries.navigation.internal.sf;

import android.app.Application;
import android.content.Intent;
import com.google.android.libraries.geo.navcore.service.base.NavigationService;

/* JADX INFO: loaded from: classes4.dex */
public final class p implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f35390a;

    public p(com.google.android.libraries.navigation.internal.aff.a aVar) {
        this.f35390a = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        Intent intentPutExtra = new Intent((Application) ((com.google.android.libraries.navigation.internal.ael.g) this.f35390a).f18183a, (Class<?>) NavigationService.class).putExtra("abortcurrentsession", true);
        com.google.android.libraries.navigation.internal.ael.j.d(intentPutExtra);
        return intentPutExtra;
    }
}
