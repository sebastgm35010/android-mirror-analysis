package com.google.android.libraries.navigation.internal.cm;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b {
    public static c a(Context context) {
        Context applicationContext = context.getApplicationContext();
        Object systemService = applicationContext.getSystemService(c.f21599a);
        if (systemService == null) {
            systemService = new a(applicationContext);
        }
        return (c) systemService;
    }
}
