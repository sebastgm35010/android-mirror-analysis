package com.google.android.libraries.navigation.internal.mp;

import com.google.android.libraries.navigation.internal.mk.bw;
import com.google.android.libraries.navigation.internal.mk.ck;
import com.google.android.libraries.navigation.internal.mk.dd;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
public final class r extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final dd f28983c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w f28984d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final w f28985f;

    public r(dd ddVar, w wVar, w wVar2) {
        super(wVar.a());
        ar.b(wVar.a() == wVar2.a(), "thenProperty and elseProperty should have the same ViewProperty");
        this.f28983c = ddVar;
        ar.r(wVar, "ifThenElse thenProperty cannot be null");
        this.f28984d = wVar;
        ar.r(wVar2, "ifThenElse elseProperty cannot be null");
        this.f28985f = wVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.mp.d, com.google.android.libraries.navigation.internal.mp.w
    public final boolean c() {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.mp.w
    public final bw d(ck ckVar) {
        return new q(this.f28962a, ckVar, this.f28963b, this.f28983c, this.f28984d, this.f28985f);
    }
}
