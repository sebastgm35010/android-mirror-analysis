package com.google.android.libraries.navigation.internal.wu;

import android.app.ActivityManager;
import android.os.Process;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class ar implements at {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f39001b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ya.br f39002a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ya.br f39003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f39004d;

    public ar(com.google.android.libraries.navigation.internal.ya.br brVar) {
        com.google.android.libraries.navigation.internal.ya.br brVar2 = new com.google.android.libraries.navigation.internal.ya.br() { // from class: com.google.android.libraries.navigation.internal.wu.ao
            @Override // com.google.android.libraries.navigation.internal.ya.br
            public final Object a() {
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                boolean z6 = false;
                try {
                    ActivityManager.getMyMemoryState(runningAppProcessInfo);
                    if (runningAppProcessInfo.importance >= 400) {
                        z6 = true;
                    }
                } catch (RuntimeException unused) {
                }
                return Boolean.valueOf(z6);
            }
        };
        this.f39003c = brVar;
        this.f39004d = Math.max(5, 10);
        this.f39002a = brVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.wu.at
    public final void a() {
        synchronized (ar.class) {
            try {
                if (!f39001b) {
                    Runnable runnable = new Runnable() { // from class: com.google.android.libraries.navigation.internal.wu.ap
                        @Override // java.lang.Runnable
                        public final void run() {
                            if (((Boolean) this.f38996a.f39002a.a()).booleanValue()) {
                                Process.killProcess(Process.myPid());
                                System.exit(0);
                            }
                        }
                    };
                    long j7 = this.f39004d;
                    TimeUnit timeUnit = TimeUnit.MINUTES;
                    com.google.android.libraries.navigation.internal.ze.bl blVar = (com.google.android.libraries.navigation.internal.ze.bl) this.f39003c.a();
                    al.a(blVar.schedule(new aq(runnable, blVar, j7, timeUnit), j7, timeUnit));
                    f39001b = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
