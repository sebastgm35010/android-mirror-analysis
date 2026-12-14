package com.google.android.libraries.navigation.internal.aeu;

/* JADX INFO: loaded from: classes4.dex */
final class dl implements com.google.android.libraries.navigation.internal.aer.ay {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.aer.aw f18766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ dp f18767b;

    public dl(dp dpVar, com.google.android.libraries.navigation.internal.aer.aw awVar) {
        this.f18766a = awVar;
        this.f18767b = dpVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aer.ay
    public final void a(com.google.android.libraries.navigation.internal.aer.s sVar) {
        com.google.android.libraries.navigation.internal.aer.ax dnVar;
        com.google.android.libraries.navigation.internal.aer.r rVar = sVar.f18461a;
        if (rVar == com.google.android.libraries.navigation.internal.aer.r.SHUTDOWN) {
            return;
        }
        dp dpVar = this.f18767b;
        com.google.android.libraries.navigation.internal.aer.r rVar2 = com.google.android.libraries.navigation.internal.aer.r.TRANSIENT_FAILURE;
        if (rVar == rVar2 || rVar == com.google.android.libraries.navigation.internal.aer.r.IDLE) {
            dpVar.f18774e.e();
        }
        if (dpVar.f18775f == rVar2) {
            if (rVar == com.google.android.libraries.navigation.internal.aer.r.CONNECTING) {
                return;
            }
            if (rVar == com.google.android.libraries.navigation.internal.aer.r.IDLE) {
                dpVar.d();
                return;
            }
        }
        com.google.android.libraries.navigation.internal.aer.aw awVar = this.f18766a;
        int iOrdinal = rVar.ordinal();
        if (iOrdinal == 0) {
            dnVar = new dn(com.google.android.libraries.navigation.internal.aer.as.f18344a);
        } else if (iOrdinal == 1) {
            dnVar = new dn(com.google.android.libraries.navigation.internal.aer.as.b(awVar));
        } else if (iOrdinal == 2) {
            dnVar = new dn(com.google.android.libraries.navigation.internal.aer.as.a(sVar.f18462b));
        } else {
            if (iOrdinal != 3) {
                throw new IllegalArgumentException("Unsupported state:".concat(String.valueOf(rVar)));
            }
            dnVar = new Cdo(dpVar, awVar);
        }
        dpVar.f(rVar, dnVar);
    }
}
