package com.google.android.libraries.geo.navcore.service.base;

import android.app.Application;
import android.content.Intent;
import android.os.Build;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class o implements com.google.android.libraries.navigation.internal.rt.e, com.google.android.libraries.navigation.internal.rt.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Application f5406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final bl f5407b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f5409d = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f5408c = false;

    public o(Application application, bl blVar) {
        this.f5406a = application;
        this.f5407b = blVar;
    }

    @Override // com.google.android.libraries.navigation.internal.rt.e
    public final void a() {
        this.f5408c = true;
        e();
    }

    @Override // com.google.android.libraries.navigation.internal.rt.e
    public final void b() {
        if (this.f5409d == 2) {
            this.f5409d = 4;
            return;
        }
        Application application = this.f5406a;
        application.stopService(new Intent(application, (Class<?>) NavigationService.class));
        this.f5408c = false;
    }

    @Override // com.google.android.libraries.navigation.internal.rt.f
    public final void c() {
        this.f5409d = 1;
    }

    @Override // com.google.android.libraries.navigation.internal.rt.f
    public final void d() {
        if (this.f5409d == 4) {
            b();
        } else {
            this.f5409d = 3;
        }
    }

    public final void e() {
        try {
            Intent intent = new Intent(this.f5406a, (Class<?>) NavigationService.class);
            if (Build.VERSION.SDK_INT < 31) {
                this.f5406a.startService(intent);
            } else {
                this.f5406a.startForegroundService(intent);
                this.f5409d = 2;
            }
        } catch (IllegalStateException unused) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1527)).p("Failed to start service.");
            if (this.f5408c) {
                com.google.android.libraries.navigation.internal.io.n.a(this.f5407b.schedule(new Runnable() { // from class: com.google.android.libraries.geo.navcore.service.base.n
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f5405a.e();
                    }
                }, 1L, TimeUnit.SECONDS), this.f5407b);
            }
        }
    }
}
