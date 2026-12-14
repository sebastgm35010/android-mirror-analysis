package com.google.android.libraries.navigation.internal.ro;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
final class k extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ l f34615a;

    public k(l lVar) {
        this.f34615a = lVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        ((dz) this.f34615a.f34626i.a()).c(Locale.getDefault());
        ((dy) this.f34615a.f34625h.a()).c(Locale.getDefault());
    }
}
