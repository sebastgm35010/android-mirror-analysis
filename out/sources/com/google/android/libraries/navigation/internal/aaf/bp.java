package com.google.android.libraries.navigation.internal.aaf;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class bp {
    public static synchronized void a(Context context) {
        Context applicationContext = context.getApplicationContext();
        com.google.android.libraries.navigation.internal.wp.x.e(applicationContext);
        new com.google.android.libraries.navigation.internal.ls.aj(context).a("com.google.android.gms.maps#".concat(String.valueOf(applicationContext.getPackageName())), 1, new String[]{"MAPS_API", "GMM_REALTIME_COUNTERS"});
    }
}
