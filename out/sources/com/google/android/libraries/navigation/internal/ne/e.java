package com.google.android.libraries.navigation.internal.ne;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.google.android.libraries.navigation.internal.nh.ac;

/* JADX INFO: loaded from: classes4.dex */
final class e extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ac f29240a;

    public e(ac acVar) {
        this.f29240a = acVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        this.f29240a.a();
    }
}
