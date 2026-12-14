package com.google.android.libraries.navigation.internal.sa;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes4.dex */
final class x extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ag f35112a;

    public x(ag agVar) {
        this.f35112a = agVar;
    }

    final /* synthetic */ void a() {
        this.f35112a.G(null, false, false);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        ((com.google.android.libraries.navigation.internal.kb.i) this.f35112a.f34899c.a(com.google.android.libraries.navigation.internal.kd.ag.f27354x)).a();
        this.f35112a.C.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.sa.w
            @Override // java.lang.Runnable
            public final void run() {
                this.f35111a.a();
            }
        });
    }
}
