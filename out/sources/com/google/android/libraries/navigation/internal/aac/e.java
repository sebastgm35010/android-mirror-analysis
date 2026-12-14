package com.google.android.libraries.navigation.internal.aac;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes4.dex */
final class e extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f6043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ f f6044b;

    public e(f fVar) {
        this.f6044b = fVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (f.g(context) && this.f6043a) {
            f fVar = this.f6044b;
            fVar.f6055j.b(fVar);
            context.unregisterReceiver(this);
            this.f6043a = false;
        }
    }
}
