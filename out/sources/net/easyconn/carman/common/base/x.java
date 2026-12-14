package net.easyconn.carman.common.base;

import android.app.Application;

/* JADX INFO: loaded from: classes7.dex */
public abstract class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Application f54733a;

    public static Application a() {
        return f54733a;
    }

    public static void b(Application application) {
        f54733a = application;
    }
}
