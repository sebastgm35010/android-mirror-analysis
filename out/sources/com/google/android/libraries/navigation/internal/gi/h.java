package com.google.android.libraries.navigation.internal.gi;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes4.dex */
final class h extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f24982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ i f24983b;

    public h(i iVar) {
        this.f24983b = iVar;
    }

    @Override // android.content.BroadcastReceiver
    public final synchronized void onReceive(Context context, Intent intent) {
        if (i.g(context) && this.f24982a) {
            i iVar = this.f24983b;
            iVar.f25000p.c(iVar.f25002r);
            context.unregisterReceiver(this);
            this.f24982a = false;
        }
    }
}
