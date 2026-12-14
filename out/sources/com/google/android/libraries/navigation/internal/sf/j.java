package com.google.android.libraries.navigation.internal.sf;

import com.google.android.libraries.navigation.internal.yc.er;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class j implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f35369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f35370b;

    public j(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2) {
        this.f35369a = aVar;
        this.f35370b = aVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        Set setA = ((com.google.android.libraries.navigation.internal.ael.p) this.f35369a).a();
        return new o(er.o(setA), (com.google.android.libraries.navigation.internal.rt.e) this.f35370b.a());
    }
}
