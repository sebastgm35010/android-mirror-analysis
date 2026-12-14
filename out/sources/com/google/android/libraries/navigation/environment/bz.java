package com.google.android.libraries.navigation.environment;

import android.content.Context;
import android.content.res.Resources;

/* JADX INFO: loaded from: classes4.dex */
public final class bz implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f5831a;

    public bz(com.google.android.libraries.navigation.internal.aff.a aVar) {
        this.f5831a = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        Resources resources = ((Context) ((com.google.android.libraries.navigation.internal.ael.g) this.f5831a).f18183a).getResources();
        com.google.android.libraries.navigation.internal.ael.j.d(resources);
        return resources;
    }
}
