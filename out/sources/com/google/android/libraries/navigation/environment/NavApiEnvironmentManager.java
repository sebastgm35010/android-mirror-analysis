package com.google.android.libraries.navigation.environment;

import android.app.Application;
import com.google.android.libraries.navigation.UsedByReflection;

/* JADX INFO: loaded from: classes4.dex */
@UsedByReflection
public class NavApiEnvironmentManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f5749a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f5750b = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.environment.NavApiEnvironmentManager");

    private NavApiEnvironmentManager() {
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [com.google.android.libraries.navigation.environment.ak, com.google.android.libraries.navigation.internal.ra.c] */
    @UsedByReflection
    public static ak getOrCreate(Application application) {
        if (!com.google.android.libraries.navigation.internal.ra.e.b()) {
            aw awVar = new aw(application);
            synchronized (com.google.android.libraries.navigation.internal.ra.e.f33967a) {
                com.google.android.libraries.navigation.internal.ya.ar.l(com.google.android.libraries.navigation.internal.ra.e.f33968b == null, "Environment has already been configured.");
                com.google.android.libraries.navigation.internal.ra.e.f33968b = awVar;
            }
        }
        return com.google.android.libraries.navigation.internal.ra.e.a();
    }
}
