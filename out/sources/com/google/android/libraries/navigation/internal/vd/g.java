package com.google.android.libraries.navigation.internal.vd;

import android.app.Notification;
import android.app.Service;
import com.google.android.libraries.navigation.internal.ye.j;

/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final j f37941a = j.e("com.google.android.libraries.navigation.internal.vd.g");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Service f37942b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.vc.c f37943c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.vc.a f37944d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f37945e = false;

    public g(Service service, com.google.android.libraries.navigation.internal.vc.c cVar, com.google.android.libraries.navigation.internal.vc.a aVar) {
        this.f37942b = service;
        this.f37943c = cVar;
        this.f37944d = aVar;
    }

    public final void a() {
        com.google.android.libraries.navigation.internal.vc.c cVar = this.f37943c;
        cVar.f37918b.cancel(cVar.f37917a);
    }

    public final void b() {
        com.google.android.libraries.navigation.internal.vc.c.e(this.f37942b);
        this.f37944d.b();
        this.f37945e = false;
    }

    public final void c(Notification notification) {
        this.f37944d.f37911a = notification;
        if (!this.f37945e) {
            try {
                this.f37943c.c(this.f37942b);
                this.f37945e = true;
            } catch (RuntimeException e7) {
                ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) f37941a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(e7)).F((char) 1891)).p("Call failed potentially due to Android's foreground services restriction");
                return;
            }
        }
        this.f37943c.d();
    }
}
