package com.google.android.libraries.navigation.internal.sn;

import com.google.android.libraries.navigation.internal.aco.iu;
import com.google.android.libraries.navigation.internal.aco.ix;
import com.google.android.libraries.navigation.internal.aco.iz;
import com.google.android.libraries.navigation.internal.aco.je;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.bs.be;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class y extends a implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final je f35926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f35927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f35928c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final be f35929d;

    public y(je jeVar, be beVar, long j7) {
        this.f35926a = jeVar;
        this.f35929d = beVar;
        this.f35927b = j7;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        iz izVar = jeVar.f14252k;
        this.f35928c = j7 + timeUnit.toMillis((izVar == null ? iz.f14214a : izVar).f14217c);
    }

    @Override // com.google.android.libraries.navigation.internal.sn.a, com.google.android.libraries.navigation.internal.sn.s
    public final long a() {
        return this.f35928c;
    }

    @Override // com.google.android.libraries.navigation.internal.sn.a, com.google.android.libraries.navigation.internal.sn.s
    public final boolean d() {
        int iA = iu.a(this.f35926a.f14253l);
        if (iA == 0) {
            iA = iu.f14203a;
        }
        return iA == iu.f14205c;
    }

    @Override // com.google.android.libraries.navigation.internal.sn.k
    public final bd f() {
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.sn.k
    public final bd g() {
        if (this.f35929d.k()) {
            return this.f35929d.f();
        }
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.sn.k
    public final be h() {
        return this.f35929d;
    }

    @Override // com.google.android.libraries.navigation.internal.sn.s
    public final r i() {
        return r.TRAFFIC_REPORT;
    }

    @Override // com.google.android.libraries.navigation.internal.sn.k
    public final ix j() {
        ix ixVar = this.f35926a.f14251j;
        return ixVar == null ? ix.f14207a : ixVar;
    }

    @Override // com.google.android.libraries.navigation.internal.sn.k
    public final boolean k() {
        return false;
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
