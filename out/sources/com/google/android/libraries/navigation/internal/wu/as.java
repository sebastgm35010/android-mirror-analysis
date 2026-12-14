package com.google.android.libraries.navigation.internal.wu;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes4.dex */
public final class as extends BroadcastReceiver {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f39006b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f39005a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final ConcurrentMap f39007c = new ConcurrentHashMap();

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        x xVar;
        String stringExtra = intent.getStringExtra("com.google.android.gms.phenotype.PACKAGE_NAME");
        if (stringExtra == null || stringExtra.contains("../") || stringExtra.contains("/..")) {
            return;
        }
        ArrayList arrayList = new ArrayList(f39007c.keySet());
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            com.google.android.libraries.navigation.internal.ya.ao aoVar = (com.google.android.libraries.navigation.internal.ya.ao) arrayList.get(i7);
            if (((String) aoVar.f39444a).equals(stringExtra) && (xVar = (x) f39007c.get(aoVar)) != null) {
                xVar.a();
            }
        }
    }
}
