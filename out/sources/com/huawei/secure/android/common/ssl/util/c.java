package com.huawei.secure.android.common.ssl.util;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f44923a;

    public static Context a() {
        return f44923a;
    }

    public static void a(Context context) {
        if (context == null || f44923a != null) {
            return;
        }
        f44923a = context.getApplicationContext();
    }
}
