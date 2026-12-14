package com.google.android.libraries.navigation.internal.sa;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes4.dex */
final class z extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ag f35114a;

    public z(ag agVar) {
        this.f35114a = agVar;
    }

    final /* synthetic */ void a() {
        ag agVar = this.f35114a;
        agVar.f34919w = ag.e(agVar.f34911o, agVar.f34903g);
        ag agVar2 = this.f35114a;
        if (agVar2.f34922z != null) {
            agVar2.n();
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        com.google.android.libraries.navigation.internal.ye.j jVar = ag.f34897a;
        if (((com.google.android.libraries.navigation.internal.gc.d) this.f35114a.f34905i.a()).e()) {
            ag agVar = this.f35114a;
            agVar.C.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.sa.y
                @Override // java.lang.Runnable
                public final void run() {
                    this.f35113a.a();
                }
            });
        }
    }
}
