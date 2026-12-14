package com.google.android.libraries.navigation.internal.gl;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes4.dex */
final class d extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ e f25042a;

    public d(e eVar) {
        this.f25042a = eVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        e eVar = this.f25042a;
        if (eVar.d()) {
            if (eVar.f25048f) {
                eVar.c();
            }
        } else {
            if (eVar.f25048f) {
                return;
            }
            eVar.b();
        }
    }
}
