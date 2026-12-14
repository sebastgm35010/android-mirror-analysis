package com.google.android.libraries.navigation.internal.sn;

import com.google.android.libraries.navigation.internal.aco.ix;
import com.google.android.libraries.navigation.internal.aco.je;
import com.google.android.libraries.navigation.internal.aco.ko;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.bs.be;

/* JADX INFO: loaded from: classes4.dex */
public class b extends a implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ko f35844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bd f35845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f35846c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ix f35847d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final be f35848e;

    public b(ko koVar, be beVar, bd bdVar, long j7) {
        this.f35844a = koVar;
        this.f35848e = beVar;
        this.f35845b = bdVar;
        this.f35846c = j7;
        je jeVar = koVar.f14384e;
        ix ixVar = (jeVar == null ? je.f14241a : jeVar).f14251j;
        this.f35847d = ixVar == null ? ix.f14207a : ixVar;
    }

    @Override // com.google.android.libraries.navigation.internal.sn.a, com.google.android.libraries.navigation.internal.sn.s
    public final long a() {
        return this.f35846c;
    }

    @Override // com.google.android.libraries.navigation.internal.sn.k
    public final bd f() {
        return this.f35845b;
    }

    @Override // com.google.android.libraries.navigation.internal.sn.k
    public final bd g() {
        return this.f35848e.f();
    }

    @Override // com.google.android.libraries.navigation.internal.sn.k
    public final be h() {
        return this.f35848e;
    }

    @Override // com.google.android.libraries.navigation.internal.sn.s
    public final r i() {
        return r.BETTER_ROUTE;
    }

    @Override // com.google.android.libraries.navigation.internal.sn.k
    public final ix j() {
        return this.f35847d;
    }

    @Override // com.google.android.libraries.navigation.internal.sn.k
    public final boolean k() {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.sn.s
    public final boolean l() {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.sn.s
    public final boolean m() {
        return false;
    }
}
