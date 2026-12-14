package com.google.android.libraries.navigation.internal.gc;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final IntentFilter f24726a = new IntentFilter("android.intent.action.BATTERY_CHANGED");

    public static Intent a(Context context) {
        return context.registerReceiver(null, f24726a);
    }
}
