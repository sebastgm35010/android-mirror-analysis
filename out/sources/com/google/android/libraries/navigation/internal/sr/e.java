package com.google.android.libraries.navigation.internal.sr;

import android.app.PendingIntent;
import android.app.Service;
import com.google.android.libraries.navigation.internal.mu.ap;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class e implements com.google.android.libraries.navigation.internal.st.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ap f36095a = com.google.android.libraries.navigation.internal.mu.a.g(48);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Service f36096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f36097c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.st.a f36098d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l f36099e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final bl f36100f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.p003if.h f36101g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public d f36102h = null;

    public e(Service service, com.google.android.libraries.navigation.internal.st.a aVar, g gVar, Executor executor, com.google.android.libraries.navigation.internal.p003if.h hVar) {
        this.f36096b = service;
        this.f36097c = gVar;
        this.f36098d = aVar;
        ar.a(executor instanceof com.google.android.libraries.navigation.internal.io.b);
        this.f36100f = ((com.google.android.libraries.navigation.internal.io.b) executor).o("GuidedNavNotificationContent updater");
        this.f36101g = hVar;
        this.f36099e = new l();
    }

    @Override // com.google.android.libraries.navigation.internal.st.f
    public final void a() {
        d dVar = this.f36102h;
        if (dVar != null) {
            dVar.f36085b.b();
            this.f36102h = null;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.st.f
    public final void b() {
        this.f36102h = null;
    }

    @Override // com.google.android.libraries.navigation.internal.st.f
    public final void c(boolean z6, long j7, boolean z7, PendingIntent pendingIntent) {
        d dVar = this.f36102h;
        if (dVar != null) {
            dVar.a(z6, j7, z7, pendingIntent);
        }
    }
}
