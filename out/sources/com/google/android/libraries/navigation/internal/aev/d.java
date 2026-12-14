package com.google.android.libraries.navigation.internal.aev;

import com.google.android.libraries.navigation.internal.aer.ap;
import com.google.android.libraries.navigation.internal.aer.ax;
import com.google.android.libraries.navigation.internal.aer.az;
import com.google.android.libraries.navigation.internal.aer.r;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f18870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final az f18871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public r f18872c = r.CONNECTING;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ax f18873d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ f f18874e;

    public d(f fVar, Object obj, ap apVar, ax axVar) {
        this.f18874e = fVar;
        this.f18870a = obj;
        this.f18873d = axVar;
        this.f18871b = apVar.a(new c(this));
    }

    protected final void a() {
        this.f18871b.e();
        this.f18872c = r.SHUTDOWN;
        f.f18877e.logp(Level.FINE, "io.grpc.util.MultiChildLoadBalancer$ChildLbState", "shutdown", "Child balancer {0} deleted", this.f18870a);
    }

    public final String toString() {
        return "Address = " + this.f18870a.toString() + ", state = " + String.valueOf(this.f18872c) + ", picker type: " + String.valueOf(this.f18873d.getClass()) + ", lb: " + String.valueOf(this.f18871b);
    }
}
