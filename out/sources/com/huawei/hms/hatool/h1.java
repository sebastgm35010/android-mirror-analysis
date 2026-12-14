package com.huawei.hms.hatool;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
public final class h1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static h1 f43363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f43364c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f43365a;

    public static h1 a() {
        if (f43363b == null) {
            b();
        }
        return f43363b;
    }

    public static synchronized void b() {
        if (f43363b == null) {
            f43363b = new h1();
        }
    }

    public void a(Context context) {
        synchronized (f43364c) {
            try {
                if (this.f43365a != null) {
                    y.f("hmsSdk", "DataManager already initialized.");
                    return;
                }
                this.f43365a = context;
                i.c().b().a(this.f43365a);
                i.c().b().j(context.getPackageName());
                z0.a().a(context);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(String str) {
        y.c("hmsSdk", "HiAnalyticsDataManager.setAppid(String appid) is execute.");
        Context context = this.f43365a;
        if (context == null) {
            y.e("hmsSdk", "sdk is not init");
        } else {
            i.c().b().i(s0.a("appID", str, "[a-zA-Z0-9_][a-zA-Z0-9. _-]{0,255}", context.getPackageName()));
        }
    }
}
