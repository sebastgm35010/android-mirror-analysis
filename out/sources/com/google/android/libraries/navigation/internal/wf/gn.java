package com.google.android.libraries.navigation.internal.wf;

import com.google.android.libraries.navigation.ArrivalEvent;
import com.google.android.libraries.navigation.Navigator;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public class gn implements Navigator.ArrivalListener, Navigator.NavigationSessionListener, Navigator.ReroutingListener, Navigator.RemainingTimeOrDistanceChangedListener, Navigator.TrafficUpdatedListener, ey {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f38603d = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.wf.gn");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final fg f38604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final gt f38605b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ExecutorService f38606c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f38607e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ze.al f38608f = new com.google.android.libraries.navigation.internal.ze.al();

    public gn(fg fgVar, gt gtVar, Executor executor, ExecutorService executorService) {
        this.f38604a = fgVar;
        this.f38605b = gtVar;
        this.f38607e = executor;
        this.f38606c = executorService;
    }

    @Override // com.google.android.libraries.navigation.internal.wf.ey
    public final void a(com.google.android.libraries.navigation.internal.bs.bd bdVar) {
        this.f38605b.h(bdVar);
    }

    @Override // com.google.android.libraries.navigation.Navigator.ArrivalListener
    public final void onArrival(ArrivalEvent arrivalEvent) {
        if (arrivalEvent.isFinalDestination()) {
            this.f38605b.f(Boolean.TRUE);
        }
    }

    @Override // com.google.android.libraries.navigation.Navigator.NavigationSessionListener
    public final void onNewNavigationSession() {
        this.f38605b.f(Boolean.FALSE);
    }

    @Override // com.google.android.libraries.navigation.Navigator.RemainingTimeOrDistanceChangedListener
    public final void onRemainingTimeOrDistanceChanged() {
        com.google.android.libraries.navigation.internal.ze.ax.m(this.f38608f.a(new com.google.android.libraries.navigation.internal.ze.s() { // from class: com.google.android.libraries.navigation.internal.wf.gk
            /* JADX WARN: Type inference failed for: r0v1, types: [com.google.android.libraries.navigation.internal.ze.bk, java.util.concurrent.ExecutorService] */
            @Override // com.google.android.libraries.navigation.internal.ze.s
            public final com.google.android.libraries.navigation.internal.ze.bh a() {
                gn gnVar = this.f38600a;
                final fg fgVar = gnVar.f38604a;
                Objects.requireNonNull(fgVar);
                return gnVar.f38606c.submit(new Callable() { // from class: com.google.android.libraries.navigation.internal.wf.gl
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return fgVar.getTimeAndDistanceList();
                    }
                });
            }
        }, this.f38606c), new gm(this), this.f38607e);
    }

    @Override // com.google.android.libraries.navigation.Navigator.ReroutingListener
    public final void onReroutingRequestedByOffRoute() {
        this.f38605b.h(this.f38604a.c().f34124e);
    }

    @Override // com.google.android.libraries.navigation.Navigator.TrafficUpdatedListener
    public final void onTrafficUpdated() {
        this.f38605b.h(this.f38604a.c().f34124e);
    }
}
