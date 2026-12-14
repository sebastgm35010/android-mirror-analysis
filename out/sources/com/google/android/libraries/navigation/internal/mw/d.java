package com.google.android.libraries.navigation.internal.mw;

import android.content.Context;
import android.content.IntentFilter;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f29114a = false;

    public static synchronized void a(Context context) {
        if (f29114a) {
            return;
        }
        context.getApplicationContext().registerReceiver(new e(), new IntentFilter("android.intent.action.TIMEZONE_CHANGED"));
        f29114a = true;
    }
}
