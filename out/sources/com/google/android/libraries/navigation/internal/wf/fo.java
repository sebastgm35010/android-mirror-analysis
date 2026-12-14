package com.google.android.libraries.navigation.internal.wf;

import androidx.annotation.GuardedBy;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes4.dex */
final class fo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @GuardedBy("this")
    private ft f38522a = null;

    public final /* bridge */ /* synthetic */ fj a(com.google.android.libraries.navigation.internal.hc.b bVar, Executor executor, ScheduledExecutorService scheduledExecutorService, Executor executor2, com.google.android.libraries.navigation.internal.xi.k kVar) {
        ft ftVar;
        synchronized (this) {
            try {
                if (this.f38522a == null) {
                    final ft ftVar2 = new ft(bVar, executor, scheduledExecutorService, executor2, kVar, new com.google.android.libraries.navigation.internal.ze.al());
                    this.f38522a = ftVar2;
                    if (ftVar2.f38533e != null && com.google.android.libraries.navigation.internal.aeq.g.c()) {
                        com.google.android.libraries.navigation.internal.ze.ax.m(ftVar2.f38532d.a(new com.google.android.libraries.navigation.internal.ze.s() { // from class: com.google.android.libraries.navigation.internal.wf.fl
                            @Override // com.google.android.libraries.navigation.internal.ze.s
                            public final com.google.android.libraries.navigation.internal.ze.bh a() {
                                final ft ftVar3 = ftVar2;
                                return com.google.android.libraries.navigation.internal.ze.j.h(ftVar3.f38533e.a(), new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.wf.fk
                                    @Override // com.google.android.libraries.navigation.internal.ya.aa
                                    public final Object a(Object obj) {
                                        com.google.android.libraries.navigation.internal.wj.b bVar2 = (com.google.android.libraries.navigation.internal.wj.b) obj;
                                        int i7 = bVar2.f38700b & 1;
                                        ft ftVar4 = ftVar3;
                                        if (i7 != 0) {
                                            ftVar4.f38531c.put(com.google.android.libraries.navigation.internal.aeg.d.NAVIGATION_SET_WAYPOINTS, Boolean.valueOf(bVar2.f38701c));
                                        }
                                        if ((bVar2.f38700b & 2) != 0) {
                                            ftVar4.f38531c.put(com.google.android.libraries.navigation.internal.aeg.d.NAVIGATION_SET_WAYPOINTS_WITH_ROUTE_TOKEN, Boolean.valueOf(bVar2.f38702d));
                                        }
                                        return bVar2;
                                    }
                                }, ftVar3.f38529a);
                            }
                        }, ftVar2.f38529a), new fp(), ftVar2.f38529a);
                    }
                }
                ftVar = this.f38522a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ftVar;
    }
}
