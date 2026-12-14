package com.google.android.libraries.navigation.internal.aad;

import android.os.StrictMode;

/* JADX INFO: loaded from: classes4.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w f6123a = new w();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f6124b = "w";

    private w() {
    }

    public final StrictMode.ThreadPolicy a() {
        p.f(f6124b, 5);
        return StrictMode.allowThreadDiskReads();
    }

    public final StrictMode.ThreadPolicy b() {
        StrictMode.ThreadPolicy threadPolicyA = a();
        c();
        return threadPolicyA;
    }

    public final StrictMode.ThreadPolicy c() {
        p.f(f6124b, 5);
        return StrictMode.allowThreadDiskWrites();
    }

    public final void d(StrictMode.ThreadPolicy threadPolicy) {
        if (threadPolicy != null) {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }
}
