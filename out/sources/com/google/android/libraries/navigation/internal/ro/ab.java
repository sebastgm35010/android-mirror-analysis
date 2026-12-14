package com.google.android.libraries.navigation.internal.ro;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
final class ab extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ae f34206a;

    public ab(ae aeVar) {
        this.f34206a = aeVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        ((dz) this.f34206a.f34223l.a()).c(Locale.getDefault());
        ((dy) this.f34206a.f34222k.a()).c(Locale.getDefault());
    }
}
