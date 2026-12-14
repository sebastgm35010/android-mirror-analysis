package com.google.android.libraries.navigation.internal.lf;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.ld.i;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f28275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private static Boolean f28276b;

    public static synchronized boolean a(Context context) {
        Boolean bool;
        Context applicationContext = context.getApplicationContext();
        Context context2 = f28275a;
        if (context2 != null && (bool = f28276b) != null && context2 == applicationContext) {
            return bool.booleanValue();
        }
        f28276b = null;
        if (i.d()) {
            f28276b = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
        } else {
            try {
                context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                f28276b = Boolean.TRUE;
            } catch (ClassNotFoundException unused) {
                f28276b = Boolean.FALSE;
            }
        }
        f28275a = applicationContext;
        return f28276b.booleanValue();
    }
}
