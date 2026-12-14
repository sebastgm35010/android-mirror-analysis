package com.google.android.libraries.navigation.internal.aeu;

import java.util.logging.Level;

/* JADX INFO: loaded from: classes4.dex */
final class de implements com.google.android.libraries.navigation.internal.aer.ay {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.aer.s f18740a = com.google.android.libraries.navigation.internal.aer.s.a(com.google.android.libraries.navigation.internal.aer.r.IDLE);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public dj f18741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ dk f18742c;

    public de(dk dkVar) {
        this.f18742c = dkVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aer.ay
    public final void a(com.google.android.libraries.navigation.internal.aer.s sVar) {
        dk.f18756e.logp(Level.FINE, "io.grpc.internal.PickFirstLeafLoadBalancer$HealthListener", "onSubchannelState", "Received health status {0} for subchannel {1}", new Object[]{sVar, this.f18741b.f18752a});
        this.f18740a = sVar;
        try {
            dk dkVar = this.f18742c;
            dj djVar = (dj) dkVar.f18758g.get(dkVar.f18759h.c());
            if (djVar == null || djVar.f18754c != this) {
                return;
            }
            this.f18742c.g(this.f18741b);
        } catch (IllegalStateException unused) {
            dk.f18756e.logp(Level.FINE, "io.grpc.internal.PickFirstLeafLoadBalancer$HealthListener", "onSubchannelState", "Health listener received state change after subchannel was removed");
        }
    }
}
