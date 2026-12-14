package com.google.android.libraries.navigation.internal.aaf;

import android.content.Context;
import android.graphics.Point;
import android.opengl.Matrix;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.maps.StreetViewPanoramaOptions;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.google.android.gms.maps.model.StreetViewPanoramaCamera;
import com.google.android.gms.maps.model.StreetViewPanoramaLocation;
import com.google.android.gms.maps.model.StreetViewPanoramaOrientation;
import com.google.android.gms.maps.model.StreetViewSource;
import com.google.android.libraries.navigation.internal.aad.p;
import com.google.android.libraries.navigation.internal.aaf.bi;
import com.google.maps.api.android.lib6.common.apiexception.ExternalError;
import com.google.maps.api.android.lib6.common.apiexception.ExternalRuntimeException;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class hf extends com.google.android.libraries.navigation.internal.lq.ci implements View.OnClickListener {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f6878j = "hf";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final hi f6879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aad.z f6880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final hg f6881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final be f6882d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aae.q f6883e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final bl f6884f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f6885g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f6886h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public String f6887i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final FrameLayout f6888k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final hw f6889l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final hl f6890m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Executor f6891n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final ho f6892o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final hn f6893p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final StreetViewPanoramaCamera f6894q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final m f6895r;

    @VisibleForTesting
    protected hf(m mVar, be beVar, hi hiVar, com.google.android.libraries.navigation.internal.aad.z zVar, hg hgVar, FrameLayout frameLayout, hw hwVar, hl hlVar, com.google.android.libraries.navigation.internal.aae.q qVar, Executor executor, @NonNull ho hoVar, @NonNull hn hnVar, @NonNull bl blVar, boolean z6, StreetViewPanoramaCamera streetViewPanoramaCamera) {
        this.f6895r = mVar;
        this.f6882d = beVar;
        this.f6879a = hiVar;
        this.f6880b = zVar;
        this.f6881c = hgVar;
        this.f6888k = frameLayout;
        this.f6889l = hwVar;
        this.f6890m = hlVar;
        this.f6883e = qVar;
        this.f6891n = executor;
        com.google.android.libraries.navigation.internal.aad.s.k(hoVar, "streetViewQuotaEventReporter");
        this.f6892o = hoVar;
        com.google.android.libraries.navigation.internal.aad.s.k(hnVar, "streetViewQuotaEventListener");
        this.f6893p = hnVar;
        this.f6884f = blVar;
        this.f6885g = z6;
        this.f6894q = streetViewPanoramaCamera;
        this.f6886h = false;
        this.f6887i = "";
    }

    public static hf G(StreetViewPanoramaOptions streetViewPanoramaOptions, be beVar, m mVar) {
        try {
            com.google.android.libraries.navigation.internal.aad.s.k(streetViewPanoramaOptions, "StreetViewPanoramaOptions");
            com.google.android.libraries.navigation.internal.aad.s.k(beVar, "ContextManager");
            com.google.android.libraries.navigation.internal.aad.s.k(mVar, "AppEnvironment");
            dc.a(beVar, mVar);
            Context context = beVar.f6308a;
            FrameLayout frameLayout = new FrameLayout(beVar.i());
            bc bcVar = mVar.f6997a;
            gk gkVar = mVar.f7004h;
            com.google.android.libraries.navigation.internal.aav.b bVar = com.google.android.libraries.navigation.internal.aav.b.RENDERER_STREETVIEW_ONLY_ONE_RENDERER;
            hw hwVarB = hw.b(context, mVar.f6998b, "H", mVar.f7009m, null);
            hwVarB.c(bVar);
            boolean z6 = com.google.android.libraries.navigation.internal.aad.e.f6092b;
            com.google.android.libraries.navigation.internal.lq.cs csVar = ((com.google.android.libraries.navigation.internal.lq.ct) gkVar).f28471d;
            com.google.android.libraries.navigation.internal.aad.s.k(beVar, "ContextManager");
            com.google.android.libraries.navigation.internal.aad.s.k(mVar, "AppEnvironment");
            com.google.android.libraries.navigation.internal.aae.q qVar = (com.google.android.libraries.navigation.internal.aae.q) mVar.f6997a.f6303b.a();
            com.google.android.libraries.navigation.internal.aat.f fVarJ = com.google.android.libraries.navigation.internal.aan.e.j(beVar.f6308a);
            double dB = beVar.b();
            CharSequence[] charSequenceArrQ = beVar.q(com.google.android.gms.maps.ai.f3325a);
            CharSequence[] charSequenceArrQ2 = beVar.q(com.google.android.gms.maps.ai.f3326b);
            String strN = beVar.n(com.google.android.gms.maps.am.f3373i);
            String strN2 = beVar.n(com.google.android.gms.maps.am.f3377m);
            com.google.android.libraries.navigation.internal.aad.z zVar = com.google.android.libraries.navigation.internal.aad.z.f6127a;
            com.google.android.libraries.navigation.internal.aan.e eVar = new com.google.android.libraries.navigation.internal.aan.e(beVar, qVar, fVarJ, z6, dB, charSequenceArrQ, charSequenceArrQ2, strN, strN2, zVar);
            hg hgVar = new hg(beVar);
            StreetViewPanoramaCamera streetViewPanoramaCamera = streetViewPanoramaOptions.getStreetViewPanoramaCamera();
            if (streetViewPanoramaCamera == null) {
                streetViewPanoramaCamera = hi.f6900a;
            }
            String panoramaId = streetViewPanoramaOptions.getPanoramaId();
            LatLng position = streetViewPanoramaOptions.getPosition();
            Integer radius = streetViewPanoramaOptions.getRadius();
            StreetViewSource source = streetViewPanoramaOptions.getSource();
            if (com.google.android.libraries.navigation.internal.aau.k.r(streetViewPanoramaCamera)) {
                eVar.f7942i.h(streetViewPanoramaCamera, 0L);
            } else if (streetViewPanoramaCamera != null) {
                com.google.android.libraries.navigation.internal.aad.p.c("Invalid StreetViewPanoramaCamera ignored: ".concat(streetViewPanoramaCamera.toString()));
            }
            eVar.k(panoramaId, position, radius, source, null, false);
            hl hlVar = new hl(context);
            bl blVar = new bl(beVar);
            blVar.f6333a.setVisibility(8);
            frameLayout.addView(eVar);
            frameLayout.addView(hgVar.f6896a);
            frameLayout.addView(blVar.f6333a);
            boolean z7 = streetViewPanoramaOptions.getUseViewLifecycleInFragment() != null && streetViewPanoramaOptions.getUseViewLifecycleInFragment().booleanValue();
            StreetViewPanoramaCamera streetViewPanoramaCamera2 = streetViewPanoramaOptions.getStreetViewPanoramaCamera() != null ? streetViewPanoramaOptions.getStreetViewPanoramaCamera() : hi.f6900a;
            hwVarB.c(com.google.android.libraries.navigation.internal.aav.b.PANORAMA_CREATED);
            hf hfVar = new hf(mVar, beVar, eVar, zVar, hgVar, frameLayout, hwVarB, hlVar, (com.google.android.libraries.navigation.internal.aae.q) bcVar.f6303b.a(), com.google.android.libraries.navigation.internal.aad.ah.a(), mVar.f7000d, mVar.f7001e, blVar, z7, streetViewPanoramaCamera2);
            hfVar.f6879a.h(new he(hfVar));
            hfVar.f6881c.f6898c.setOnClickListener(hfVar);
            if (streetViewPanoramaOptions.getUserNavigationEnabled() != null) {
                hfVar.h(streetViewPanoramaOptions.getUserNavigationEnabled().booleanValue());
            }
            if (streetViewPanoramaOptions.getZoomGesturesEnabled() != null) {
                hfVar.i(streetViewPanoramaOptions.getZoomGesturesEnabled().booleanValue());
            }
            if (streetViewPanoramaOptions.getPanningGesturesEnabled() != null) {
                hfVar.f(streetViewPanoramaOptions.getPanningGesturesEnabled().booleanValue());
            }
            if (streetViewPanoramaOptions.getStreetNamesEnabled() != null) {
                hfVar.g(streetViewPanoramaOptions.getStreetNamesEnabled().booleanValue());
            }
            hn hnVar = hfVar.f6893p;
            hnVar.f6917c.a();
            com.google.android.libraries.navigation.internal.aad.p.f(hn.f6915a, 4);
            hnVar.f6918d.add(hfVar);
            hnVar.a();
            return hfVar;
        } catch (Throwable th) {
            bi.c(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [com.google.android.libraries.navigation.internal.aaf.hi, java.util.concurrent.Executor] */
    public final void A() {
        try {
            hn hnVar = this.f6893p;
            hnVar.f6917c.a();
            com.google.android.libraries.navigation.internal.aad.p.f(hn.f6915a, 4);
            hnVar.f6918d.remove(this);
            E();
            ?? r6 = this.f6879a;
            ((com.google.android.libraries.navigation.internal.aan.e) r6).f7944k.a();
            synchronized (r6) {
                try {
                    if (((com.google.android.libraries.navigation.internal.aan.e) r6).f7950q) {
                        com.google.android.libraries.navigation.internal.aad.p.f(com.google.android.libraries.navigation.internal.aan.e.f7934b, 5);
                        return;
                    }
                    ((com.google.android.libraries.navigation.internal.aan.e) r6).f7950q = true;
                    com.google.android.libraries.navigation.internal.aad.p.f(com.google.android.libraries.navigation.internal.aan.e.f7934b, 4);
                    ((com.google.android.libraries.navigation.internal.aan.e) r6).f7938e.f8354b = null;
                    final com.google.android.libraries.navigation.internal.aan.c cVar = ((com.google.android.libraries.navigation.internal.aan.e) r6).f7939f;
                    cVar.f7917c.a();
                    com.google.android.libraries.navigation.internal.aad.p.f(com.google.android.libraries.navigation.internal.aan.c.f7915a, 4);
                    r6.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aan.a
                        @Override // java.lang.Runnable
                        public final void run() {
                            c cVar2 = cVar;
                            try {
                                cVar2.f7917c.b();
                                if (cVar2.f7918d) {
                                    p.f(c.f7915a, 5);
                                    return;
                                }
                                cVar2.f7918d = true;
                                if (cVar2.f7919e == null) {
                                    p.f(c.f7915a, 5);
                                    return;
                                }
                                p.f(c.f7915a, 4);
                                cVar2.f7916b.b(null);
                                cVar2.f7919e.b();
                                cVar2.f7919e = null;
                            } catch (Throwable th) {
                                bi.a(th);
                                if (th instanceof RuntimeException) {
                                    throw ((RuntimeException) th);
                                }
                                if (!(th instanceof Error)) {
                                    throw new RuntimeException(th);
                                }
                                throw ((Error) th);
                            }
                        }
                    });
                    final com.google.android.libraries.navigation.internal.aaq.u uVar = ((com.google.android.libraries.navigation.internal.aan.e) r6).f7945l;
                    uVar.f8154c.a();
                    r6.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aaq.r
                        @Override // java.lang.Runnable
                        public final void run() {
                            u uVar2 = uVar;
                            uVar2.f8154c.b();
                            if (uVar2.f8155d) {
                                com.google.android.libraries.navigation.internal.aad.p.f(u.f8146a, 6);
                                return;
                            }
                            uVar2.f8155d = true;
                            uVar2.a();
                            uVar2.f8157f = com.google.android.libraries.navigation.internal.aar.c.f8195a;
                        }
                    });
                    ((com.google.android.libraries.navigation.internal.aan.e) r6).f7946m.f8105e.a();
                    com.google.android.libraries.navigation.internal.aat.m mVar = ((com.google.android.libraries.navigation.internal.aan.e) r6).f7940g;
                    synchronized (mVar) {
                        try {
                            if (mVar.f8327f) {
                                com.google.android.libraries.navigation.internal.aad.p.f(com.google.android.libraries.navigation.internal.aat.m.f8322a, 5);
                            } else {
                                com.google.android.libraries.navigation.internal.aad.p.f(com.google.android.libraries.navigation.internal.aat.m.f8322a, 4);
                                mVar.f8327f = true;
                                mVar.f8324c.clear();
                                mVar.f8325d.clear();
                                mVar.f8326e = null;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    ((com.google.android.libraries.navigation.internal.aan.e) r6).f7941h.b();
                    com.google.android.libraries.navigation.internal.aao.i iVar = ((com.google.android.libraries.navigation.internal.aan.e) r6).f7942i;
                    iVar.f7985c.a();
                    if (iVar.f7989g) {
                        com.google.android.libraries.navigation.internal.aad.p.f(com.google.android.libraries.navigation.internal.aao.i.f7983a, 5);
                        return;
                    }
                    com.google.android.libraries.navigation.internal.aad.p.f(com.google.android.libraries.navigation.internal.aao.i.f7983a, 4);
                    iVar.f7989g = true;
                    synchronized (iVar) {
                        iVar.f7997o = null;
                        iVar.f8004v = null;
                    }
                    iVar.f7996n = null;
                    iVar.f8003u = null;
                    iVar.f7995m = com.google.android.libraries.navigation.internal.aar.c.f8195a;
                    iVar.f8002t = hi.f6900a;
                    iVar.f7994l = null;
                    iVar.f7990h = null;
                    iVar.f7991i = null;
                    iVar.f7992j = null;
                    iVar.f7993k = null;
                    iVar.f7984b.removeCallbacks(iVar);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            bi.a(th3);
            if (th3 instanceof RuntimeException) {
                throw ((RuntimeException) th3);
            }
            if (!(th3 instanceof Error)) {
                throw new RuntimeException(th3);
            }
            throw ((Error) th3);
        }
    }

    public final void B() {
        try {
            this.f6895r.a();
            this.f6879a.onPause();
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    public final void C() {
        try {
            this.f6895r.b();
            this.f6879a.onResume();
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    public final void D(Bundle bundle) {
        try {
            this.f6880b.a();
            if (F()) {
                return;
            }
            com.google.android.libraries.navigation.internal.aeo.d.e();
            b();
            StreetViewPanoramaLocation streetViewPanoramaLocationC = c();
            if (streetViewPanoramaLocationC != null) {
                String str = streetViewPanoramaLocationC.panoId;
                bundle.putString("position", str);
                ho hoVar = this.f6892o;
                hoVar.f6926b.a();
                if (str != null) {
                    hoVar.f6927c.put(str, Long.valueOf(System.currentTimeMillis()));
                    hoVar.b();
                }
            }
            com.google.android.libraries.navigation.internal.aad.p.f(f6878j, 3);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    public final void E() {
        this.f6879a.h(null);
        this.f6879a.e(null);
        this.f6879a.d(null);
        this.f6879a.f(null);
        this.f6879a.g(null);
    }

    @VisibleForTesting
    final boolean F() {
        if (!this.f6886h) {
            return false;
        }
        com.google.android.libraries.navigation.internal.aad.p.c(this.f6887i);
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.lq.cj
    public final com.google.android.libraries.navigation.internal.lg.l a(@Nullable StreetViewPanoramaOrientation streetViewPanoramaOrientation) {
        try {
            this.f6880b.a();
            Point point = null;
            if (F()) {
                return new com.google.android.libraries.navigation.internal.lg.n(null);
            }
            this.f6889l.c(com.google.android.libraries.navigation.internal.aav.b.PANORAMA_PROJECT_TO_POINT);
            if (streetViewPanoramaOrientation == null) {
                return new com.google.android.libraries.navigation.internal.lg.n(null);
            }
            hi hiVar = this.f6879a;
            float f7 = streetViewPanoramaOrientation.tilt;
            float f8 = streetViewPanoramaOrientation.bearing;
            ((com.google.android.libraries.navigation.internal.aan.e) hiVar).f7944k.a();
            com.google.android.libraries.navigation.internal.aad.p.f(com.google.android.libraries.navigation.internal.aan.e.f7934b, 4);
            com.google.android.libraries.navigation.internal.aao.i iVar = ((com.google.android.libraries.navigation.internal.aan.e) hiVar).f7942i;
            iVar.f7985c.a();
            com.google.android.libraries.navigation.internal.aad.p.f(com.google.android.libraries.navigation.internal.aao.i.f7983a, 4);
            if (!iVar.f7989g && !iVar.f7995m.i() && iVar.c() != null) {
                com.google.android.libraries.navigation.internal.aar.i iVar2 = iVar.f7994l;
                String str = com.google.android.libraries.navigation.internal.aar.i.f8235a;
                if (com.google.android.libraries.navigation.internal.aad.p.f(str, 4)) {
                    iVar2.toString();
                }
                com.google.android.libraries.navigation.internal.aad.s.i(f7, "tiltDeg cannot be NaN");
                com.google.android.libraries.navigation.internal.aad.s.i(f8, "bearingDeg cannot be NaN");
                com.google.android.libraries.navigation.internal.aad.s.f(f7, "illegal tilt: " + f7);
                com.google.android.libraries.navigation.internal.aar.h hVar = (com.google.android.libraries.navigation.internal.aar.h) com.google.android.libraries.navigation.internal.aar.i.f8236b.get();
                float[] fArr = hVar.f8233a;
                float[] fArr2 = hVar.f8234b;
                double dSin = Math.sin(com.google.android.libraries.navigation.internal.aau.k.m(f8));
                double dCos = Math.cos(com.google.android.libraries.navigation.internal.aau.k.m(f8));
                double dSin2 = Math.sin(com.google.android.libraries.navigation.internal.aau.k.m(f7));
                double dCos2 = Math.cos(com.google.android.libraries.navigation.internal.aau.k.m(f7));
                fArr2[0] = (float) (dSin * dCos2);
                fArr2[1] = (float) dSin2;
                fArr2[2] = (float) (dCos * dCos2);
                fArr2[3] = 1.0f;
                if (com.google.android.libraries.navigation.internal.aad.p.f(str, 3)) {
                    Arrays.toString(fArr2);
                }
                Matrix.multiplyMV(fArr, 0, iVar2.e(), 0, fArr2, 0);
                if (com.google.android.libraries.navigation.internal.aad.p.f(str, 3)) {
                    Arrays.toString(fArr);
                }
                float f9 = ((float) iVar2.f8252q) / fArr[2];
                for (int i7 = 0; i7 < 4; i7++) {
                    fArr[i7] = fArr[i7] * f9;
                }
                point = new Point((int) (((double) fArr[0]) + (((double) iVar2.f8243h) * 0.5d)), (int) ((((double) iVar2.f8244i) * 0.5d) - ((double) fArr[1])));
            }
            return new com.google.android.libraries.navigation.internal.lg.n(point);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.cj
    public final StreetViewPanoramaCamera b() {
        try {
            if (com.google.android.libraries.navigation.internal.aeo.d.e()) {
                this.f6880b.a();
                return F() ? hi.f6900a : this.f6879a.a();
            }
            this.f6880b.a();
            return F() ? hi.f6900a : this.f6879a.a();
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.cj
    @Nullable
    public final StreetViewPanoramaLocation c() {
        try {
            if (com.google.android.libraries.navigation.internal.aeo.d.e()) {
                this.f6880b.a();
                if (F()) {
                    return null;
                }
                return this.f6879a.b();
            }
            this.f6880b.a();
            if (F()) {
                return null;
            }
            return this.f6879a.b();
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.cj
    @Nullable
    public final StreetViewPanoramaOrientation d(@Nullable com.google.android.libraries.navigation.internal.lg.l lVar) {
        try {
            this.f6880b.a();
            if (F()) {
                return null;
            }
            this.f6889l.c(com.google.android.libraries.navigation.internal.aav.b.PANORAMA_PROJECT_TO_ORIENTATION);
            Point point = (Point) com.google.android.libraries.navigation.internal.lg.n.a(lVar);
            if (point == null) {
                return null;
            }
            return this.f6879a.c(point.x, point.y);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.cj
    public final void e(StreetViewPanoramaCamera streetViewPanoramaCamera, long j7) {
        try {
            this.f6880b.a();
            if (F()) {
                return;
            }
            this.f6889l.c(com.google.android.libraries.navigation.internal.aav.b.PANORAMA_ANIMATE_TO);
            hi hiVar = this.f6879a;
            ((com.google.android.libraries.navigation.internal.aan.e) hiVar).f7944k.a();
            com.google.android.libraries.navigation.internal.aad.s.k(streetViewPanoramaCamera, "camera");
            com.google.android.libraries.navigation.internal.aad.p.f(com.google.android.libraries.navigation.internal.aan.e.f7934b, 4);
            if (com.google.android.libraries.navigation.internal.aau.k.r(streetViewPanoramaCamera)) {
                ((com.google.android.libraries.navigation.internal.aan.e) hiVar).f7942i.h(streetViewPanoramaCamera, j7);
            } else {
                com.google.android.libraries.navigation.internal.aad.p.c("Invalid StreetViewPanoramaCamera ignored: ".concat(String.valueOf(streetViewPanoramaCamera)));
            }
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.cj
    public final void f(boolean z6) {
        try {
            this.f6880b.a();
            if (F()) {
                return;
            }
            this.f6889l.c(com.google.android.libraries.navigation.internal.aav.b.PANORAMA_ENABLE_PANNING);
            hi hiVar = this.f6879a;
            ((com.google.android.libraries.navigation.internal.aan.e) hiVar).f7944k.a();
            com.google.android.libraries.navigation.internal.aad.p.f(com.google.android.libraries.navigation.internal.aan.e.f7934b, 4);
            ((com.google.android.libraries.navigation.internal.aan.e) hiVar).f7943j.f7960a = z6;
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.cj
    public final void g(boolean z6) {
        try {
            this.f6880b.a();
            if (F()) {
                return;
            }
            this.f6889l.c(com.google.android.libraries.navigation.internal.aav.b.PANORAMA_ENABLE_STREET_NAMES);
            hi hiVar = this.f6879a;
            ((com.google.android.libraries.navigation.internal.aan.e) hiVar).f7944k.a();
            com.google.android.libraries.navigation.internal.aad.p.f(com.google.android.libraries.navigation.internal.aan.e.f7934b, 4);
            com.google.android.libraries.navigation.internal.aaq.u uVar = ((com.google.android.libraries.navigation.internal.aan.e) hiVar).f7945l;
            uVar.f8154c.a();
            synchronized (uVar) {
                try {
                    com.google.android.libraries.navigation.internal.aad.p.f(com.google.android.libraries.navigation.internal.aaq.u.f8146a, 4);
                    if (uVar.f8159h == z6) {
                        return;
                    }
                    uVar.f8159h = z6;
                    uVar.f8153b.b();
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            bi.a(th2);
            if (th2 instanceof RuntimeException) {
                throw ((RuntimeException) th2);
            }
            if (!(th2 instanceof Error)) {
                throw new RuntimeException(th2);
            }
            throw ((Error) th2);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.cj
    public final void h(boolean z6) {
        try {
            this.f6880b.a();
            if (F()) {
                return;
            }
            this.f6889l.c(com.google.android.libraries.navigation.internal.aav.b.PANORAMA_ENABLE_NAVIGATION);
            hi hiVar = this.f6879a;
            ((com.google.android.libraries.navigation.internal.aan.e) hiVar).f7944k.a();
            com.google.android.libraries.navigation.internal.aad.p.f(com.google.android.libraries.navigation.internal.aan.e.f7934b, 4);
            ((com.google.android.libraries.navigation.internal.aan.e) hiVar).f7951r = z6;
            com.google.android.libraries.navigation.internal.aaq.m mVar = ((com.google.android.libraries.navigation.internal.aan.e) hiVar).f7946m;
            mVar.f8105e.a();
            synchronized (mVar) {
                try {
                    com.google.android.libraries.navigation.internal.aad.p.f(com.google.android.libraries.navigation.internal.aaq.m.f8100a, 4);
                    if (mVar.f8106f != z6) {
                        mVar.f8106f = z6;
                        mVar.f8103c.b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            ((com.google.android.libraries.navigation.internal.aan.e) hiVar).f7938e.b();
        } catch (Throwable th2) {
            bi.a(th2);
            if (th2 instanceof RuntimeException) {
                throw ((RuntimeException) th2);
            }
            if (!(th2 instanceof Error)) {
                throw new RuntimeException(th2);
            }
            throw ((Error) th2);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.cj
    public final void i(boolean z6) {
        try {
            this.f6880b.a();
            if (F()) {
                return;
            }
            this.f6889l.c(com.google.android.libraries.navigation.internal.aav.b.PANORAMA_ENABLE_ZOOM);
            hi hiVar = this.f6879a;
            ((com.google.android.libraries.navigation.internal.aan.e) hiVar).f7944k.a();
            com.google.android.libraries.navigation.internal.aad.p.f(com.google.android.libraries.navigation.internal.aan.e.f7934b, 4);
            ((com.google.android.libraries.navigation.internal.aan.e) hiVar).f7943j.f7961b = z6;
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.cj
    public final void j(com.google.android.libraries.navigation.internal.lq.bv bvVar) {
        try {
            this.f6880b.a();
            if (F()) {
                return;
            }
            this.f6889l.c(com.google.android.libraries.navigation.internal.aav.b.PANORAMA_SET_CAMERA_CHANGE_LISTENER);
            this.f6879a.d(bvVar);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.cj
    public final void k(com.google.android.libraries.navigation.internal.lq.bx bxVar) {
        try {
            this.f6880b.a();
            if (F()) {
                return;
            }
            this.f6889l.c(com.google.android.libraries.navigation.internal.aav.b.PANORAMA_SET_CHANGE_LISTENER);
            this.f6879a.e(bxVar);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.cj
    public final void l(com.google.android.libraries.navigation.internal.lq.bz bzVar) {
        try {
            this.f6880b.a();
            if (F()) {
                return;
            }
            this.f6889l.c(com.google.android.libraries.navigation.internal.aav.b.PANORAMA_SET_CLICK_LISTENER);
            this.f6879a.f(bzVar);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.cj
    public final void m(com.google.android.libraries.navigation.internal.lq.cb cbVar) {
        try {
            this.f6880b.a();
            if (F()) {
                return;
            }
            this.f6889l.c(com.google.android.libraries.navigation.internal.aav.b.PANORAMA_SET_LONG_CLICK_LISTENER);
            this.f6879a.g(cbVar);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.cj
    public final void n(LatLng latLng) {
        try {
            this.f6880b.a();
            if (F()) {
                return;
            }
            this.f6889l.c(com.google.android.libraries.navigation.internal.aav.b.PANORAMA_SET_POSITION);
            hi hiVar = this.f6879a;
            ((com.google.android.libraries.navigation.internal.aan.e) hiVar).f7944k.a();
            com.google.android.libraries.navigation.internal.aad.p.f(com.google.android.libraries.navigation.internal.aan.e.f7934b, 4);
            ((com.google.android.libraries.navigation.internal.aan.e) hiVar).k(null, latLng, null, null, null, false);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.cj
    public final void o(String str) {
        try {
            this.f6880b.a();
            if (F()) {
                return;
            }
            this.f6889l.c(com.google.android.libraries.navigation.internal.aav.b.PANORAMA_SET_POSITION_WITH_ID);
            hi hiVar = this.f6879a;
            ((com.google.android.libraries.navigation.internal.aan.e) hiVar).f7944k.a();
            com.google.android.libraries.navigation.internal.aad.p.f(com.google.android.libraries.navigation.internal.aan.e.f7934b, 4);
            ((com.google.android.libraries.navigation.internal.aan.e) hiVar).k(str, null, null, null, null, false);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        try {
            if (!F() && view == this.f6881c.f6898c) {
                hl hlVar = this.f6890m;
                StreetViewPanoramaLocation streetViewPanoramaLocationB = this.f6879a.b();
                StreetViewPanoramaCamera streetViewPanoramaCameraA = this.f6879a.a();
                com.google.android.libraries.navigation.internal.aad.s.k(streetViewPanoramaLocationB, "StreetViewPanoramaLocation");
                com.google.android.libraries.navigation.internal.aad.s.k(streetViewPanoramaCameraA, "StreetViewPanoramaCamera");
                hlVar.a(String.format("https://%s/cbk?cb_client=%s&output=report&panoid=%s&&cbp=%s", "cbk0.google.com", "an_mobile", streetViewPanoramaLocationB.panoId, String.format(Locale.US, "1,%f,,%f,%f", Float.valueOf(streetViewPanoramaCameraA.bearing), Float.valueOf(streetViewPanoramaCameraA.zoom), Float.valueOf(-streetViewPanoramaCameraA.tilt))));
            }
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.cj
    public final void p(LatLng latLng, int i7) {
        try {
            this.f6880b.a();
            if (F()) {
                return;
            }
            this.f6889l.c(com.google.android.libraries.navigation.internal.aav.b.PANORAMA_SET_POSITION_WITH_RADIUS);
            hi hiVar = this.f6879a;
            ((com.google.android.libraries.navigation.internal.aan.e) hiVar).f7944k.a();
            com.google.android.libraries.navigation.internal.aad.p.f(com.google.android.libraries.navigation.internal.aan.e.f7934b, 4);
            ((com.google.android.libraries.navigation.internal.aan.e) hiVar).k(null, latLng, Integer.valueOf(i7), null, null, false);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.cj
    public final void q(LatLng latLng, int i7, StreetViewSource streetViewSource) {
        try {
            this.f6880b.a();
            if (F()) {
                return;
            }
            if (streetViewSource != null) {
                int i8 = streetViewSource.f3572a;
                if (!StreetViewSource.a(i8)) {
                    com.google.android.libraries.navigation.internal.aad.p.c(String.format("Unrecognized StreetViewSource value [%s], using StreetViewSource.DEFAULT value instead.", Integer.valueOf(i8)));
                }
            }
            if (com.google.android.libraries.navigation.internal.aad.r.a(streetViewSource, StreetViewSource.OUTDOOR)) {
                this.f6889l.c(com.google.android.libraries.navigation.internal.aav.b.PANORAMA_SET_POSITION_WITH_RADIUS_AND_SOURCE_OUTDOOR);
            } else {
                this.f6889l.c(com.google.android.libraries.navigation.internal.aav.b.PANORAMA_SET_POSITION_WITH_RADIUS_AND_SOURCE_DEFAULT);
            }
            hi hiVar = this.f6879a;
            ((com.google.android.libraries.navigation.internal.aan.e) hiVar).f7944k.a();
            com.google.android.libraries.navigation.internal.aad.p.f(com.google.android.libraries.navigation.internal.aan.e.f7934b, 4);
            ((com.google.android.libraries.navigation.internal.aan.e) hiVar).k(null, latLng, Integer.valueOf(i7), streetViewSource, null, false);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.cj
    public final void r(LatLng latLng, StreetViewSource streetViewSource) {
        try {
            this.f6880b.a();
            if (F()) {
                return;
            }
            if (streetViewSource != null) {
                int i7 = streetViewSource.f3572a;
                if (!StreetViewSource.a(i7)) {
                    com.google.android.libraries.navigation.internal.aad.p.c(String.format("Unrecognized StreetViewSource value [%s], using StreetViewSource.DEFAULT value instead.", Integer.valueOf(i7)));
                }
            }
            if (com.google.android.libraries.navigation.internal.aad.r.a(streetViewSource, StreetViewSource.OUTDOOR)) {
                this.f6889l.c(com.google.android.libraries.navigation.internal.aav.b.PANORAMA_SET_POSITION_WITH_SOURCE_OUTDOOR);
            } else {
                this.f6889l.c(com.google.android.libraries.navigation.internal.aav.b.PANORAMA_SET_POSITION_WITH_SOURCE_DEFAULT);
            }
            hi hiVar = this.f6879a;
            ((com.google.android.libraries.navigation.internal.aan.e) hiVar).f7944k.a();
            com.google.android.libraries.navigation.internal.aad.p.f(com.google.android.libraries.navigation.internal.aan.e.f7934b, 4);
            ((com.google.android.libraries.navigation.internal.aan.e) hiVar).k(null, latLng, null, streetViewSource, null, false);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.cj
    public final boolean s() {
        try {
            this.f6880b.a();
            if (F()) {
                return false;
            }
            return this.f6879a.i();
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.cj
    public final boolean t() {
        try {
            this.f6880b.a();
            if (F()) {
                return false;
            }
            hi hiVar = this.f6879a;
            ((com.google.android.libraries.navigation.internal.aan.e) hiVar).f7944k.a();
            return ((com.google.android.libraries.navigation.internal.aan.e) hiVar).f7945l.c();
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.cj
    public final boolean u() {
        try {
            this.f6880b.a();
            if (F()) {
                return false;
            }
            hi hiVar = this.f6879a;
            ((com.google.android.libraries.navigation.internal.aan.e) hiVar).f7944k.a();
            return ((com.google.android.libraries.navigation.internal.aan.e) hiVar).f7951r;
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.lq.cj
    public final boolean v() {
        try {
            this.f6880b.a();
            if (F()) {
                return false;
            }
            hi hiVar = this.f6879a;
            ((com.google.android.libraries.navigation.internal.aan.e) hiVar).f7944k.a();
            return ((com.google.android.libraries.navigation.internal.aan.e) hiVar).f7943j.f7961b;
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }

    public final View w() {
        try {
            return this.f6888k;
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (th instanceof Error) {
                throw ((Error) th);
            }
            throw new RuntimeException(th);
        }
    }

    public final void x(final com.google.android.libraries.navigation.internal.lq.cd cdVar) {
        try {
            this.f6880b.a();
            this.f6889l.c(com.google.android.libraries.navigation.internal.aav.b.PANORAMA_SET_ON_PANORAMA_READY_CALLBACK);
            this.f6891n.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aaf.hc
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6874a.y(cdVar);
                }
            });
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }

    final /* synthetic */ void y(com.google.android.libraries.navigation.internal.lq.cd cdVar) {
        try {
            cdVar.a(this);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        } catch (Error e8) {
            throw new ExternalError(e8);
        } catch (RuntimeException e9) {
            throw new ExternalRuntimeException(e9);
        }
    }

    public final void z(Bundle bundle) {
        try {
            if (F()) {
                this.f6892o.a("");
                return;
            }
            StreetViewPanoramaCamera streetViewPanoramaCamera = (StreetViewPanoramaCamera) com.google.android.libraries.navigation.internal.lq.cq.c(bundle, "camera");
            if (streetViewPanoramaCamera == null) {
                streetViewPanoramaCamera = this.f6894q;
            }
            String string = bundle.containsKey("position") ? bundle.getString("position") : "";
            this.f6892o.a(string);
            com.google.android.libraries.navigation.internal.aad.p.f(f6878j, 3);
            hi hiVar = this.f6879a;
            ((com.google.android.libraries.navigation.internal.aan.e) hiVar).f7944k.a();
            com.google.android.libraries.navigation.internal.aad.s.k(streetViewPanoramaCamera, "StreetViewPanoramaCamera");
            com.google.android.libraries.navigation.internal.aad.p.f(com.google.android.libraries.navigation.internal.aan.e.f7934b, 4);
            if (com.google.android.libraries.navigation.internal.aau.k.r(streetViewPanoramaCamera)) {
                ((com.google.android.libraries.navigation.internal.aan.e) hiVar).f7942i.h(streetViewPanoramaCamera, 0L);
            } else {
                com.google.android.libraries.navigation.internal.aad.p.c("Invalid StreetViewPanoramaCamera ignored: ".concat(String.valueOf(streetViewPanoramaCamera)));
            }
            if (com.google.android.libraries.navigation.internal.aad.x.a(string)) {
                return;
            }
            ((com.google.android.libraries.navigation.internal.aan.e) hiVar).k(string, null, null, null, null, false);
        } catch (Throwable th) {
            bi.a(th);
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            if (!(th instanceof Error)) {
                throw new RuntimeException(th);
            }
            throw ((Error) th);
        }
    }
}
