package com.google.android.libraries.navigation.internal.gh;

import android.app.Application;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.Random;

/* JADX INFO: loaded from: classes4.dex */
public final class x implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f24953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f24954b;

    public x(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2) {
        this.f24953a = aVar;
        this.f24954b = aVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        Application application = (Application) ((com.google.android.libraries.navigation.internal.ael.g) this.f24953a).f18183a;
        bl blVarA = ((com.google.android.libraries.navigation.internal.ip.y) this.f24954b).a();
        String packageName = application.getPackageName();
        com.google.android.libraries.navigation.internal.mc.b bVar = new com.google.android.libraries.navigation.internal.mc.b();
        Random random = new Random();
        String strC = com.google.android.libraries.navigation.internal.gi.j.f25006a.c(application, packageName);
        return an.i(new com.google.android.libraries.navigation.internal.gi.i(application, strC, bVar, random, blVarA, new com.google.android.libraries.navigation.internal.gi.k(application), new com.google.android.libraries.navigation.internal.gi.e(application, strC, packageName, blVarA)));
    }
}
