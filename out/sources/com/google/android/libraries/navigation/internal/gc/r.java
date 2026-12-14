package com.google.android.libraries.navigation.internal.gc;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes4.dex */
public class r extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f24791a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.gc.r");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f24792b;

    public r(e eVar) {
        this.f24792b = eVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if (action.equals("android.intent.action.ACTION_POWER_CONNECTED")) {
            this.f24792b.h(3);
        } else if (action.equals("android.intent.action.ACTION_POWER_DISCONNECTED")) {
            this.f24792b.h(2);
        } else {
            ((com.google.android.libraries.navigation.internal.ye.h) f24791a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 489)).p("PowerConnectionReceiver should be only registered to ACTION_POWER_CONNECTED and ACTION_POWER_DISCONNECTED!");
        }
    }
}
