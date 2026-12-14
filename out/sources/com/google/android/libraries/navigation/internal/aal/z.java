package com.google.android.libraries.navigation.internal.aal;

import android.os.RemoteException;
import android.view.animation.AnimationUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.google.android.libraries.navigation.internal.aaf.bs;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f7887a = "z";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final com.google.android.libraries.navigation.internal.aad.z f7888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final com.google.android.libraries.navigation.internal.aaf.af f7889c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public v f7890d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7891e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final Executor f7892f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final c f7893g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    private final y f7894h;

    public z(@NonNull com.google.android.libraries.navigation.internal.aaf.af afVar, @NonNull c cVar) {
        Executor executorA = com.google.android.libraries.navigation.internal.aad.ah.a();
        com.google.android.libraries.navigation.internal.aad.z zVar = com.google.android.libraries.navigation.internal.aad.z.f6127a;
        y yVar = y.f7886a;
        this.f7889c = afVar;
        this.f7893g = cVar;
        this.f7892f = executorA;
        com.google.android.libraries.navigation.internal.aad.s.k(zVar, "UI ThreadChecker cannot be null.");
        this.f7888b = zVar;
        this.f7894h = yVar;
        synchronized (this) {
            this.f7890d = null;
            this.f7891e = 0;
        }
    }

    @Nullable
    public final synchronized com.google.android.libraries.navigation.internal.ol.j a() {
        v vVar = this.f7890d;
        com.google.android.libraries.navigation.internal.aad.q qVarF = vVar == null ? null : vVar.f();
        if (qVarF == null) {
            return null;
        }
        return new com.google.android.libraries.navigation.internal.ol.j(com.google.android.libraries.navigation.internal.aak.f.f((CameraPosition) qVarF.f6118a), ((Long) qVarF.f6119b).longValue());
    }

    public final void b(@Nullable v vVar, @NonNull Object obj) {
        v vVar2;
        int i7;
        this.f7888b.a();
        com.google.android.libraries.navigation.internal.aad.t.c(obj, "worldModelState");
        int i8 = 0;
        if (vVar != null) {
            com.google.android.libraries.navigation.internal.aaf.af afVar = this.f7889c;
            int iA = vVar.a();
            afVar.f6229c.a();
            synchronized (afVar) {
                afVar.f6233g++;
            }
            boolean z6 = afVar.f6232f != iA || iA == 4;
            boolean z7 = z6 && afVar.f();
            boolean z8 = z6 && iA != -4;
            afVar.f6232f = iA;
            afVar.f6230d = true;
            if (iA == 1) {
                afVar.f6231e = true;
            }
            com.google.android.libraries.navigation.internal.lq.z zVar = afVar.f6234h;
            if (zVar != null && z7) {
                try {
                    ((com.google.android.gms.maps.v) zVar).f3606a.onCameraMoveCanceled();
                } catch (RemoteException e7) {
                    throw new RuntimeRemoteException(e7);
                }
            }
            if (z8) {
                Iterator it = afVar.f6237k.iterator();
                while (it.hasNext()) {
                    ((bs) it.next()).a(iA);
                }
                com.google.android.libraries.navigation.internal.lq.ad adVar = afVar.f6236j;
                if (adVar != null) {
                    if (iA != 1) {
                        i7 = 2;
                        if (iA != 2) {
                            if (iA == 3) {
                                i7 = 3;
                            } else if (iA != 4) {
                                throw new IllegalStateException("Unknown camera state");
                            }
                        }
                    } else {
                        i7 = 1;
                    }
                    try {
                        ((com.google.android.gms.maps.t) adVar).f3604a.onCameraMoveStarted(i7);
                    } catch (RemoteException e8) {
                        throw new RuntimeRemoteException(e8);
                    }
                }
            }
            CameraPosition cameraPositionD = vVar.d();
            if (cameraPositionD != null) {
                if (obj instanceof be) {
                    ((be) obj).t(cameraPositionD);
                } else {
                    aw awVar = (aw) obj;
                    awVar.j();
                    awVar.f7766a.t(cameraPositionD);
                }
            }
        }
        synchronized (this) {
            com.google.android.libraries.navigation.internal.aad.p.f(f7887a, 3);
            vVar2 = this.f7890d;
            this.f7890d = vVar;
            if (vVar != null) {
                i8 = 1;
            }
            this.f7891e = i8;
        }
        if (vVar2 != null) {
            vVar2.h(true);
            com.google.android.libraries.navigation.internal.aeo.d.f18233a.a().K();
        }
    }

    public final synchronized void c() {
        final int i7;
        try {
            this.f7888b.b();
            if (this.f7890d != null) {
                int i8 = this.f7891e;
                com.google.android.libraries.navigation.internal.aeo.d.f18233a.a().G();
                if (i8 == 1) {
                    final com.google.android.libraries.navigation.internal.aaf.af afVar = this.f7889c;
                    afVar.f6229c.b();
                    afVar.f6228b.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aaf.ae
                        @Override // java.lang.Runnable
                        public final void run() {
                            af afVar2 = afVar;
                            afVar2.f6229c.a();
                            if (!afVar2.f6230d || afVar2.f6232f == -4) {
                                return;
                            }
                            com.google.android.libraries.navigation.internal.aeo.d.f18233a.a().M();
                            com.google.android.libraries.navigation.internal.lq.ab abVar = afVar2.f6235i;
                            if (abVar != null) {
                                try {
                                    ((com.google.android.gms.maps.u) abVar).f3605a.onCameraMove();
                                } catch (RemoteException e7) {
                                    throw new RuntimeRemoteException(e7);
                                }
                            }
                        }
                    });
                }
                if (this.f7891e == 2) {
                    this.f7891e = 3;
                    final v vVar = this.f7890d;
                    this.f7892f.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aal.x
                        @Override // java.lang.Runnable
                        public final void run() {
                            z zVar = this.f7884a;
                            zVar.f7888b.a();
                            synchronized (zVar) {
                                com.google.android.libraries.navigation.internal.aad.p.f(z.f7887a, 3);
                                v vVar2 = zVar.f7890d;
                                v vVar3 = vVar;
                                if (vVar2 == vVar3 && zVar.f7891e == 3) {
                                    zVar.f7890d = null;
                                    zVar.f7891e = 0;
                                    vVar3.h(false);
                                }
                            }
                        }
                    });
                    final com.google.android.libraries.navigation.internal.aaf.af afVar2 = this.f7889c;
                    afVar2.f6229c.b();
                    synchronized (afVar2) {
                        i7 = afVar2.f6233g;
                    }
                    afVar2.f6228b.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aaf.ad
                        @Override // java.lang.Runnable
                        public final void run() {
                            af afVar3 = afVar2;
                            afVar3.f6229c.a();
                            synchronized (afVar3) {
                                try {
                                    if (i7 < afVar3.f6233g) {
                                        return;
                                    }
                                    if (!afVar3.f6230d) {
                                        com.google.android.libraries.navigation.internal.aad.p.f(af.f6227a, 3);
                                    } else {
                                        afVar3.f6230d = false;
                                        afVar3.a();
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                    });
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void d(ad adVar, be beVar) {
        try {
            this.f7888b.b();
            v vVar = this.f7890d;
            if (vVar != null && this.f7891e == 1) {
                adVar.f7663a = true;
                adVar.f7664b = vVar.j();
                CameraPosition cameraPositionC = this.f7890d.c(beVar, AnimationUtils.currentAnimationTimeMillis());
                if (cameraPositionC != null) {
                    CameraPosition cameraPositionC2 = this.f7893g.c(cameraPositionC, beVar);
                    boolean z6 = cameraPositionC2 != cameraPositionC;
                    adVar.f7668f = z6;
                    if (!z6 || this.f7890d.k(cameraPositionC2, beVar)) {
                        cameraPositionC = cameraPositionC2;
                    } else {
                        adVar.f7669g = true;
                        cameraPositionC = null;
                    }
                }
                if (this.f7890d.i()) {
                    adVar.f7670h = true;
                    this.f7891e = 2;
                }
                if (cameraPositionC != null) {
                    adVar.f7666d = cameraPositionC;
                    adVar.f7667e = this.f7890d.e();
                    return;
                } else {
                    adVar.f7666d = beVar.f();
                    adVar.f7667e = beVar.i();
                    return;
                }
            }
            adVar.f7666d = beVar.f();
            adVar.f7667e = beVar.i();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean e() {
        return this.f7891e == 0;
    }
}
