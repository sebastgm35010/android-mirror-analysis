package com.google.android.libraries.navigation.internal.hv;

import android.app.Application;
import com.google.android.libraries.navigation.internal.ael.g;
import com.google.android.libraries.navigation.internal.il.s;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26067c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26068d;

    public f(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, com.google.android.libraries.navigation.internal.aff.a aVar3, com.google.android.libraries.navigation.internal.aff.a aVar4) {
        this.f26065a = aVar;
        this.f26066b = aVar2;
        this.f26067c = aVar3;
        this.f26068d = aVar4;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        Application application = (Application) ((g) this.f26065a).f18183a;
        com.google.android.libraries.navigation.internal.gk.d dVarA = ((s) this.f26066b).a();
        com.google.android.libraries.navigation.internal.ir.e eVar = (com.google.android.libraries.navigation.internal.ir.e) this.f26067c.a();
        ((com.google.android.libraries.navigation.internal.mz.g) this.f26068d).a();
        return new d(application, dVarA, eVar);
    }
}
