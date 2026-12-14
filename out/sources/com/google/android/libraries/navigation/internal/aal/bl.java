package com.google.android.libraries.navigation.internal.aal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.maps.model.CameraPosition;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class bl implements com.google.android.libraries.navigation.internal.oj.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final com.google.android.libraries.navigation.internal.no.i f7805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final z f7806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final be f7807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final be f7808d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final be f7809e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final Executor f7810f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final com.google.android.libraries.navigation.internal.aad.z f7811g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @VisibleForTesting
    long f7812h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @VisibleForTesting
    long f7813i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NonNull
    public u f7814j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final ad f7815k;

    public bl(@NonNull com.google.android.libraries.navigation.internal.no.i iVar, @NonNull z zVar, @NonNull be beVar) {
        Executor executorA = com.google.android.libraries.navigation.internal.aad.ah.a();
        com.google.android.libraries.navigation.internal.aad.z zVar2 = com.google.android.libraries.navigation.internal.aad.z.f6127a;
        ad adVar = new ad();
        com.google.android.libraries.navigation.internal.aad.s.k(iVar, "mapContainer");
        this.f7805a = iVar;
        this.f7806b = zVar;
        this.f7809e = beVar;
        this.f7810f = executorA;
        com.google.android.libraries.navigation.internal.aad.s.k(zVar2, "uiThreadChecker");
        this.f7811g = zVar2;
        this.f7815k = adVar;
        this.f7807c = null;
        this.f7808d = null;
        this.f7814j = null;
    }

    private final void g(@NonNull final ae aeVar) {
        this.f7811g.b();
        if (aeVar.f7671a) {
            final long j7 = this.f7813i;
            this.f7810f.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aal.bk
                @Override // java.lang.Runnable
                public final void run() {
                    bl blVar = this.f7802a;
                    blVar.f7811g.a();
                    if (!com.google.android.libraries.navigation.internal.aeo.d.g()) {
                        long j8 = j7;
                        blVar.f7811g.a();
                        if (blVar.f7812h != j8) {
                            return;
                        } else {
                            blVar.f7807c.q(blVar.f7808d);
                        }
                    }
                    u uVar = blVar.f7814j;
                    if (uVar != null) {
                        ae aeVar2 = aeVar;
                        CopyOnWriteArrayList copyOnWriteArrayList = uVar.f7880h;
                        CameraPosition cameraPositionC = uVar.c();
                        Iterator it = copyOnWriteArrayList.iterator();
                        while (it.hasNext()) {
                            u.A((com.google.android.libraries.navigation.internal.lq.u) it.next(), cameraPositionC);
                        }
                        if (aeVar2.f7677g) {
                            u.A(uVar.f7879g, cameraPositionC);
                        }
                    }
                }
            });
        }
    }

    @Override // com.google.android.libraries.navigation.internal.oj.a
    @Nullable
    public final com.google.android.libraries.navigation.internal.ol.j a() {
        return this.f7806b.a();
    }

    @Override // com.google.android.libraries.navigation.internal.oj.a
    public final int b() {
        if (com.google.android.libraries.navigation.internal.aeo.d.g()) {
            synchronized (this.f7809e) {
                this.f7815k.a();
                this.f7806b.d(this.f7815k, this.f7809e);
                be beVar = this.f7809e;
                ad adVar = this.f7815k;
                beVar.u(adVar.f7666d, adVar.f7667e);
                g(new ae(this.f7815k));
                this.f7806b.c();
            }
            return this.f7806b.e() ? 0 : 6;
        }
        synchronized (this) {
            try {
                if (this.f7813i == 0) {
                    this.f7808d.u(this.f7807c.f(), this.f7807c.i());
                    this.f7808d.r(this.f7807c.p());
                }
                this.f7813i = this.f7812h;
                this.f7815k.a();
                com.google.android.libraries.navigation.internal.aeo.d.s();
                this.f7806b.d(this.f7815k, this.f7808d);
                be beVar2 = this.f7808d;
                ad adVar2 = this.f7815k;
                beVar2.u(adVar2.f7666d, adVar2.f7667e);
                g(new ae(this.f7815k));
                this.f7806b.c();
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f7806b.e() ? 0 : 6;
    }

    public final be c() {
        this.f7811g.a();
        return this.f7807c;
    }

    public final void d(bf bfVar) {
        synchronized (this.f7809e) {
            aw awVar = new aw(this.f7809e);
            bfVar.a(awVar);
            awVar.f7767b = true;
        }
    }

    public final void e(@Nullable final v vVar) {
        if (com.google.android.libraries.navigation.internal.aeo.d.g()) {
            f(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aal.bh
                @Override // java.lang.Runnable
                public final void run() {
                    bl blVar = this.f7798a;
                    blVar.f7806b.b(vVar, blVar.f7809e);
                }
            });
        } else {
            f(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aal.bi
                @Override // java.lang.Runnable
                public final void run() {
                    bl blVar = this.f7800a;
                    blVar.f7806b.b(vVar, blVar.f7807c);
                }
            });
        }
    }

    public final void f(@NonNull Runnable runnable) {
        this.f7811g.a();
        if (com.google.android.libraries.navigation.internal.aeo.d.g()) {
            runnable.run();
        } else {
            synchronized (this) {
                runnable.run();
                this.f7812h++;
            }
        }
        this.f7805a.c().e();
    }

    public bl(@NonNull com.google.android.libraries.navigation.internal.no.i iVar, @NonNull z zVar, @NonNull be beVar, @NonNull be beVar2) {
        Executor executorA = com.google.android.libraries.navigation.internal.aad.ah.a();
        com.google.android.libraries.navigation.internal.aad.z zVar2 = com.google.android.libraries.navigation.internal.aad.z.f6127a;
        ad adVar = new ad();
        com.google.android.libraries.navigation.internal.aad.s.k(iVar, "mapContainer");
        this.f7805a = iVar;
        this.f7806b = zVar;
        this.f7807c = beVar;
        this.f7808d = beVar2;
        this.f7810f = executorA;
        com.google.android.libraries.navigation.internal.aad.s.k(zVar2, "uiThreadChecker");
        this.f7811g = zVar2;
        this.f7815k = adVar;
        this.f7812h = 0L;
        this.f7813i = 0L;
        this.f7814j = null;
        this.f7809e = null;
    }
}
