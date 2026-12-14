package com.google.android.libraries.navigation.internal.sn;

import com.google.android.libraries.navigation.internal.acv.al;
import com.google.android.libraries.navigation.internal.bs.be;
import com.google.android.libraries.navigation.internal.ya.ak;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final al f35860e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final er f35861f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final er f35862g;

    /* JADX WARN: Multi-variable type inference failed */
    public f(e eVar) {
        super(eVar);
        this.f35860e = eVar.f35857e;
        er erVar = eVar.f35858f;
        this.f35861f = erVar;
        this.f35862g = eVar.f35859g;
        if (erVar.isEmpty()) {
            com.google.android.libraries.navigation.internal.ye.j jVar = be.f20999b;
            return;
        }
        em emVar = new em();
        if (((lr) erVar).f40144c <= 0) {
            be.h(0, emVar.g());
        } else {
            throw null;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.sn.d
    public final String toString() {
        ak akVarA = a();
        akVarA.g("requestedTravelMode", this.f35860e);
        return akVarA.c("numImplicitDestinations", ((lr) this.f35861f).f40144c).c("numOverviewImplicitDestinations", ((lr) this.f35862g).f40144c).toString();
    }
}
