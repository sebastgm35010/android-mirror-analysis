package com.google.android.libraries.navigation.internal.aan;

import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.GLSurfaceView;
import android.os.RemoteException;
import android.view.Choreographer;
import android.view.MotionEvent;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import com.google.android.gms.maps.aq;
import com.google.android.gms.maps.ar;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.google.android.gms.maps.model.StreetViewPanoramaCamera;
import com.google.android.gms.maps.model.StreetViewPanoramaLink;
import com.google.android.gms.maps.model.StreetViewPanoramaLocation;
import com.google.android.gms.maps.model.StreetViewPanoramaOrientation;
import com.google.android.gms.maps.model.StreetViewSource;
import com.google.android.libraries.navigation.internal.aad.ah;
import com.google.android.libraries.navigation.internal.aad.ak;
import com.google.android.libraries.navigation.internal.aad.p;
import com.google.android.libraries.navigation.internal.aad.r;
import com.google.android.libraries.navigation.internal.aad.s;
import com.google.android.libraries.navigation.internal.aad.z;
import com.google.android.libraries.navigation.internal.aaf.be;
import com.google.android.libraries.navigation.internal.aaf.hh;
import com.google.android.libraries.navigation.internal.aaf.hi;
import com.google.android.libraries.navigation.internal.aaq.j;
import com.google.android.libraries.navigation.internal.aaq.q;
import com.google.android.libraries.navigation.internal.aaq.u;
import com.google.android.libraries.navigation.internal.aar.n;
import com.google.android.libraries.navigation.internal.aat.f;
import com.google.android.libraries.navigation.internal.aat.h;
import com.google.android.libraries.navigation.internal.aat.i;
import com.google.android.libraries.navigation.internal.aat.m;
import com.google.android.libraries.navigation.internal.aau.g;
import com.google.android.libraries.navigation.internal.lq.bv;
import com.google.android.libraries.navigation.internal.lq.bx;
import com.google.android.libraries.navigation.internal.lq.bz;
import com.google.android.libraries.navigation.internal.lq.cb;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.maps.api.android.lib6.common.apiexception.ExternalError;
import com.google.maps.api.android.lib6.common.apiexception.ExternalRuntimeException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends GLSurfaceView implements Executor, com.google.android.libraries.navigation.internal.aao.c, h, hi, hh, q, com.google.android.libraries.navigation.internal.aao.h, ak {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f7934b = "e";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @Nullable
    private static f f7935u;
    private int A;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f7936c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aae.q f7937d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aau.h f7938e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f7939f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final m f7940g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i f7941h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aao.i f7942i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aao.a f7943j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final z f7944k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final u f7945l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aaq.m f7946m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f7947n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String f7948o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final String f7949p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f7950q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f7951r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public hh f7952s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    @VisibleForTesting
    com.google.android.libraries.navigation.internal.aar.f f7953t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aag.d f7954v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final ExploreByTouchHelper f7955w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private bz f7956x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private cb f7957y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f7958z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @VisibleForTesting
    public e(be beVar, com.google.android.libraries.navigation.internal.aae.q qVar, f fVar, boolean z6, double d7, CharSequence[] charSequenceArr, CharSequence[] charSequenceArr2, String str, String str2, z zVar) {
        super(beVar.f6308a);
        s.k(beVar, "contextManager");
        Context context = beVar.f6308a;
        this.f7936c = context;
        s.k(qVar, "drd");
        this.f7937d = qVar;
        s.k(charSequenceArr, "compassDirectionSuffixes");
        s.k(charSequenceArr2, "fullCompassDirections");
        s.k(str, "localizedYourLocationString");
        this.f7947n = str;
        s.k(str2, "localizedInvalidPanoString");
        this.f7948o = str2;
        this.f7949p = "unknown location";
        s.k(zVar, "uiThreadChecker");
        this.f7944k = zVar;
        synchronized (this) {
            this.f7950q = false;
        }
        this.f7951r = true;
        this.f7956x = null;
        this.f7957y = null;
        this.f7952s = null;
        this.A = -1;
        this.f7958z = -1;
        this.f7953t = null;
        g gVar = new g(Choreographer.getInstance());
        this.f7938e = gVar;
        this.f7945l = new u(d7, gVar, charSequenceArr);
        com.google.android.libraries.navigation.internal.aaq.m mVar = new com.google.android.libraries.navigation.internal.aaq.m(gVar, charSequenceArr2);
        this.f7946m = mVar;
        j jVar = new j(mVar, this);
        this.f7955w = jVar;
        com.google.android.libraries.navigation.internal.aao.i iVar = new com.google.android.libraries.navigation.internal.aao.i(this, gVar);
        this.f7942i = iVar;
        iVar.f7985c.a();
        String str3 = com.google.android.libraries.navigation.internal.aao.i.f7983a;
        p.f(str3, 4);
        if (!iVar.f7989g) {
            iVar.f7991i = this;
        }
        iVar.f7985c.a();
        p.f(str3, 4);
        if (!iVar.f7989g) {
            iVar.f7993k = this;
        }
        com.google.android.libraries.navigation.internal.aao.a aVar = new com.google.android.libraries.navigation.internal.aao.a(this, d7);
        this.f7943j = aVar;
        com.google.android.libraries.navigation.internal.aag.d dVar = new com.google.android.libraries.navigation.internal.aag.d();
        this.f7954v = dVar;
        dVar.a(context, aVar, z6);
        i iVar2 = new i(fVar, qVar, ah.f6076d);
        this.f7941h = iVar2;
        iVar2.d(this);
        m mVar2 = new m(qVar, fVar, gVar, Bitmap.Config.ARGB_8888);
        this.f7940g = mVar2;
        c cVar = new c(mVar2, gVar, d7);
        this.f7939f = cVar;
        cVar.b(this);
        setEGLContextClientVersion(2);
        setRenderer(cVar);
        setRenderMode(0);
        gVar.f8354b = this;
        setFocusable(true);
        setFocusableInTouchMode(true);
        setClickable(true);
        ViewCompat.setAccessibilityDelegate(this, jVar);
    }

    @VisibleForTesting
    public static synchronized f j(Context context) {
        try {
            s.k(context, "clientApplicationContext");
            if (f7935u == null) {
                String absolutePath = context.getCacheDir().getAbsolutePath();
                s.k(absolutePath, "cacheDirPath");
                long j7 = f.f8288a;
                f7935u = new f(com.google.android.libraries.navigation.internal.aau.f.a(absolutePath, 10, j7, f.f8289b), com.google.android.libraries.navigation.internal.aau.f.a(absolutePath, 10, j7, f.f8290c), com.google.android.libraries.navigation.internal.aau.f.a(absolutePath, 80, j7, f.f8291d));
            }
        } catch (Throwable th) {
            throw th;
        }
        return f7935u;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.hi
    public final StreetViewPanoramaCamera a() {
        this.f7944k.a();
        com.google.android.libraries.navigation.internal.aao.i iVar = this.f7942i;
        iVar.f7985c.a();
        return iVar.f8002t;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.hi
    @Nullable
    public final StreetViewPanoramaLocation b() {
        this.f7944k.a();
        com.google.android.libraries.navigation.internal.aao.i iVar = this.f7942i;
        iVar.f7985c.a();
        if (iVar.f7995m.i()) {
            return null;
        }
        return iVar.f7995m.e();
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.hi
    @Nullable
    public final StreetViewPanoramaOrientation c(int i7, int i8) {
        this.f7944k.a();
        p.f(f7934b, 4);
        com.google.android.libraries.navigation.internal.aao.i iVar = this.f7942i;
        iVar.f7985c.a();
        p.f(com.google.android.libraries.navigation.internal.aao.i.f7983a, 4);
        if (iVar.f7989g || iVar.f7995m.i() || iVar.c() == null) {
            return null;
        }
        return iVar.f7994l.a(i7, i8);
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i7) {
        return i();
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i7) {
        return i();
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.hi
    public final void d(@Nullable bv bvVar) {
        this.f7944k.a();
        p.f(f7934b, 4);
        com.google.android.libraries.navigation.internal.aao.i iVar = this.f7942i;
        iVar.f7985c.a();
        p.f(com.google.android.libraries.navigation.internal.aao.i.f7983a, 4);
        if (iVar.f7989g) {
            return;
        }
        iVar.f7992j = bvVar;
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        this.f7944k.a();
        s.k(motionEvent, "MotionEvent");
        p.f(f7934b, 4);
        return this.f7955w.dispatchHoverEvent(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.hi
    public final void e(@Nullable bx bxVar) {
        this.f7944k.a();
        p.f(f7934b, 4);
        com.google.android.libraries.navigation.internal.aao.i iVar = this.f7942i;
        iVar.f7985c.a();
        p.f(com.google.android.libraries.navigation.internal.aao.i.f7983a, 4);
        if (iVar.f7989g) {
            return;
        }
        iVar.f7990h = bxVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        s.k(runnable, "Runnable");
        queueEvent(runnable);
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.hi
    public final void f(@Nullable bz bzVar) {
        this.f7944k.a();
        p.f(f7934b, 4);
        this.f7956x = bzVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.hi
    public final void g(@Nullable cb cbVar) {
        this.f7944k.a();
        p.f(f7934b, 4);
        this.f7957y = cbVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.hi
    public final void h(@Nullable hh hhVar) {
        this.f7944k.a();
        p.f(f7934b, 4);
        this.f7952s = hhVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aaf.hi
    public final boolean i() {
        this.f7944k.a();
        return this.f7943j.f7960a;
    }

    @VisibleForTesting
    public final void k(@Nullable String str, @Nullable LatLng latLng, @Nullable Integer num, @Nullable StreetViewSource streetViewSource, @Nullable StreetViewPanoramaCamera streetViewPanoramaCamera, boolean z6) {
        this.f7944k.a();
        String str2 = f7934b;
        p.f(str2, 4);
        if (str == null && latLng == null) {
            p.f(str2, 4);
            return;
        }
        this.f7958z = -1;
        this.A = -1;
        if (str != null) {
            this.f7953t = this.f7942i.b(str, streetViewPanoramaCamera, z6);
            i iVar = this.f7941h;
            iVar.f8300b.a();
            iVar.a(str, null, null, null);
            return;
        }
        this.f7953t = null;
        i iVar2 = this.f7941h;
        iVar2.f8300b.a();
        s.k(latLng, "panoLatLng");
        iVar2.a(null, latLng, num, streetViewSource);
    }

    @Override // com.google.android.libraries.navigation.internal.aao.c
    public final void l(int i7, int i8) {
        com.google.android.libraries.navigation.internal.aas.d dVar;
        StreetViewPanoramaCamera streetViewPanoramaCamera;
        int i9;
        com.google.android.libraries.navigation.internal.aas.b bVar;
        StreetViewPanoramaCamera streetViewPanoramaCamera2;
        this.f7944k.a();
        String str = f7934b;
        p.f(str, 4);
        if (this.f7951r) {
            com.google.android.libraries.navigation.internal.aar.c cVarA = this.f7942i.a();
            if (cVarA.i()) {
                return;
            }
            com.google.android.libraries.navigation.internal.aas.a aVarG = cVarA.g();
            if (aVarG.c()) {
                StreetViewPanoramaOrientation streetViewPanoramaOrientationC = c(i7, i8);
                if (streetViewPanoramaOrientationC == null) {
                    p.f(str, 4);
                    return;
                }
                n nVarF = cVarA.f();
                String str2 = com.google.android.libraries.navigation.internal.aas.a.f8267a;
                p.f(str2, 4);
                s.k(nVarF, "world");
                float f7 = streetViewPanoramaOrientationC.tilt;
                s.i(f7, "rayTiltDeg cannot be NaN");
                float f8 = streetViewPanoramaOrientationC.bearing;
                s.i(f8, "rayBearingDeg cannot be NaN");
                float f9 = nVarF.f8261b;
                float f10 = f8 - f9;
                float radians = (float) Math.toRadians(f8);
                float radians2 = (float) Math.toRadians(f9);
                float radians3 = (float) Math.toRadians(nVarF.f8262c);
                float radians4 = (float) Math.toRadians(nVarF.f8263d);
                float radians5 = (float) Math.toRadians(f7);
                float fCos = (float) Math.cos(radians - radians3);
                int iB = com.google.android.libraries.navigation.internal.aas.a.b(f7, f10, aVarG.f8271e);
                com.google.android.libraries.navigation.internal.aas.b bVar2 = iB == 0 ? null : aVarG.f8272f[iB];
                int iB2 = com.google.android.libraries.navigation.internal.aas.a.b(f7, f10, aVarG.f8269c);
                com.google.android.libraries.navigation.internal.aas.c cVar = iB2 == 0 ? null : aVarG.f8270d[iB2];
                if (bVar2 != null && !r.a(nVarF.f8260a, bVar2.f8273e) && cVar != null && !cVar.f8281e) {
                    double d7 = radians - radians2;
                    float fSin = (float) Math.sin(d7);
                    float fCos2 = (float) Math.cos(d7);
                    double d8 = radians5 - (fCos * radians4);
                    float fSin2 = (float) Math.sin(d8);
                    float fCos3 = (float) Math.cos(d8);
                    float f11 = fSin * fCos3;
                    float f12 = fCos2 * fCos3;
                    Float fA = cVar.a(f11, f12, fSin2);
                    if (fA == null) {
                        dVar = new com.google.android.libraries.navigation.internal.aas.d(bVar2, cVar, null);
                        streetViewPanoramaCamera = null;
                    } else {
                        float fFloatValue = f11 * fA.floatValue();
                        float fFloatValue2 = f12 * fA.floatValue();
                        float fFloatValue3 = fSin2 * fA.floatValue();
                        float f13 = bVar2.f8274f;
                        float f14 = fFloatValue2 - bVar2.f8275g;
                        float f15 = fFloatValue - f13;
                        float fSqrt = (float) Math.sqrt((f15 * f15) + (f14 * f14) + (fFloatValue3 * fFloatValue3));
                        double d9 = f15 / fSqrt;
                        str = str;
                        com.google.android.libraries.navigation.internal.aas.b bVar3 = bVar2;
                        float fAtan2 = (float) Math.atan2(d9, f14 / fSqrt);
                        float fAsin = (float) Math.asin(fFloatValue3 / fSqrt);
                        float f16 = fAtan2 + radians2;
                        float degrees = (float) Math.toDegrees(f16);
                        float degrees2 = (float) Math.toDegrees(fAsin + (radians4 * ((float) Math.cos(f16 - radians3))));
                        p.f(str2, 3);
                        dVar = new com.google.android.libraries.navigation.internal.aas.d(bVar3, cVar, new StreetViewPanoramaOrientation(degrees2, degrees));
                        i9 = 4;
                        streetViewPanoramaCamera = null;
                    }
                    p.f(str, i9);
                    bVar = dVar.f8282a;
                    if (bVar != null || r.a(cVarA.f8196b, bVar.f8273e)) {
                        p.f(str, 4);
                    }
                    com.google.android.libraries.navigation.internal.aas.c cVar2 = dVar.f8283b;
                    if (cVar2 == null || cVar2.f8281e || dVar.f8284c == null) {
                        streetViewPanoramaCamera2 = streetViewPanoramaCamera;
                    } else {
                        float f17 = a().zoom;
                        StreetViewPanoramaOrientation streetViewPanoramaOrientation = dVar.f8284c;
                        streetViewPanoramaCamera2 = new StreetViewPanoramaCamera(f17, streetViewPanoramaOrientation.tilt, streetViewPanoramaOrientation.bearing);
                    }
                    p.f(str, 4);
                    k(dVar.f8282a.f8273e, null, null, null, streetViewPanoramaCamera2, true);
                    return;
                }
                com.google.android.libraries.navigation.internal.aas.b bVar4 = bVar2;
                p.f(str2, 3);
                streetViewPanoramaCamera = null;
                dVar = new com.google.android.libraries.navigation.internal.aas.d(bVar4, cVar, null);
                i9 = 4;
                p.f(str, i9);
                bVar = dVar.f8282a;
                if (bVar != null) {
                }
                p.f(str, 4);
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aao.c
    public final void m(int i7, int i8) {
        this.f7944k.a();
        String str = f7934b;
        p.f(str, 2);
        if (this.f7958z == -1) {
            return;
        }
        p.f(str, 2);
        int iA = this.f7946m.a(i7, i8);
        this.A = iA;
        int i9 = this.f7958z;
        if (iA == i9) {
            this.f7946m.b(i9);
        } else {
            this.f7946m.b(-1);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aao.c
    public final void n() {
        this.f7944k.a();
        String str = f7934b;
        p.f(str, 4);
        int i7 = this.f7958z;
        if (i7 == -1 || i7 != this.A) {
            this.f7958z = -1;
            this.A = -1;
            return;
        }
        StreetViewPanoramaLocation streetViewPanoramaLocationB = b();
        if (streetViewPanoramaLocationB != null) {
            int i8 = this.f7958z;
            StreetViewPanoramaLink[] streetViewPanoramaLinkArr = streetViewPanoramaLocationB.links;
            if (i8 < streetViewPanoramaLinkArr.length) {
                k(streetViewPanoramaLinkArr[i8].panoId, null, null, null, null, true);
                return;
            }
        }
        p.f(str, 5);
        this.f7958z = -1;
        this.A = -1;
    }

    @Override // com.google.android.libraries.navigation.internal.aao.c
    public final void o(int i7, int i8) {
        this.f7944k.a();
        p.f(f7934b, 4);
        cb cbVar = this.f7957y;
        if (cbVar == null) {
            return;
        }
        try {
            ((ar) cbVar).f3411a.onStreetViewPanoramaLongClick(c(i7, i8));
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        } catch (Error e8) {
            throw new ExternalError(e8);
        } catch (RuntimeException e9) {
            throw new ExternalRuntimeException(e9);
        }
    }

    @Override // android.opengl.GLSurfaceView, com.google.android.libraries.navigation.internal.aaf.hi
    public final void onPause() {
        this.f7944k.a();
        p.f(f7934b, 4);
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView, com.google.android.libraries.navigation.internal.aaf.hi
    public final void onResume() {
        this.f7944k.a();
        p.f(f7934b, 4);
        super.onResume();
        this.f7938e.b();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.f7944k.a();
        s.k(motionEvent, "MotionEvent");
        p.f(f7934b, 2);
        if (this.f7942i.a().i()) {
            return true;
        }
        this.f7954v.e(motionEvent);
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.aao.c
    public final void p(com.google.android.libraries.navigation.internal.aao.b bVar) {
        this.f7944k.a();
        p.f(f7934b, 4);
        this.f7942i.d(bVar);
    }

    @Override // com.google.android.libraries.navigation.internal.aat.h
    public final void q(com.google.android.libraries.navigation.internal.aar.c cVar) {
        this.f7944k.a();
        String str = f7934b;
        p.f(str, 4);
        if (cVar.i()) {
            p.f(str, 6);
            com.google.android.libraries.navigation.internal.aar.f fVar = this.f7953t;
            if (fVar == null || !fVar.f8224c || fVar.f8223b.i()) {
                com.google.android.libraries.navigation.internal.aao.i iVar = this.f7942i;
                iVar.f7985c.a();
                p.f(com.google.android.libraries.navigation.internal.aao.i.f7983a, 4);
                if (iVar.f7989g) {
                    new com.google.android.libraries.navigation.internal.aar.f(com.google.android.libraries.navigation.internal.aar.c.f8195a);
                } else {
                    iVar.e(new com.google.android.libraries.navigation.internal.aar.f(iVar.f7995m));
                }
            } else {
                com.google.android.libraries.navigation.internal.aar.f fVar2 = this.f7953t;
                if (fVar2 != null) {
                    com.google.android.libraries.navigation.internal.aao.i iVar2 = this.f7942i;
                    com.google.android.libraries.navigation.internal.aar.c cVar2 = fVar2.f8223b;
                    iVar2.b(cVar2.f8196b, null, false).g(cVar2);
                }
            }
        } else {
            com.google.android.libraries.navigation.internal.aar.f fVar3 = this.f7953t;
            if (fVar3 == null || !fVar3.g(cVar)) {
                p.f(str, 4);
                this.f7942i.b(cVar.f8196b, null, false).g(cVar);
            }
        }
        this.f7953t = null;
        this.f7942i.run();
    }

    @Override // com.google.android.libraries.navigation.internal.aao.c
    public final void r(int i7, int i8) {
        this.f7944k.a();
        p.f(f7934b, 4);
        bz bzVar = this.f7956x;
        if (bzVar == null) {
            return;
        }
        try {
            ((aq) bzVar).f3410a.onStreetViewPanoramaClick(c(i7, i8));
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        } catch (Error e8) {
            throw new ExternalError(e8);
        } catch (RuntimeException e9) {
            throw new ExternalRuntimeException(e9);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aaq.q
    public final void s(com.google.android.libraries.navigation.internal.aar.i iVar) {
        this.f7944k.b();
        s.k(iVar, "rendererRaycaster");
        u uVar = this.f7945l;
        uVar.f8154c.b();
        uVar.d();
        com.google.android.libraries.navigation.internal.aaq.m mVar = this.f7946m;
        mVar.f8105e.b();
        p.f(com.google.android.libraries.navigation.internal.aaq.m.f8100a, 4);
        mVar.d();
    }

    @Override // com.google.android.libraries.navigation.internal.aaq.q
    public final void t() {
        this.f7944k.b();
        u uVar = this.f7945l;
        uVar.f8154c.b();
        uVar.d();
        com.google.android.libraries.navigation.internal.aaq.m mVar = this.f7946m;
        mVar.f8105e.b();
        p.f(com.google.android.libraries.navigation.internal.aaq.m.f8100a, 4);
        mVar.d();
    }

    @Override // com.google.android.libraries.navigation.internal.aao.h
    public final void u(com.google.android.libraries.navigation.internal.aar.c cVar) {
        er erVar;
        this.f7944k.a();
        s.k(cVar, "pano");
        u uVar = this.f7945l;
        uVar.f8154c.a();
        s.k(cVar, "pano");
        synchronized (uVar) {
            try {
                if (p.f(u.f8146a, 4)) {
                    String str = uVar.f8160i.f8196b;
                    String str2 = cVar.f8196b;
                }
                if (!r.a(uVar.f8160i, cVar)) {
                    uVar.f8160i = cVar;
                    uVar.f8153b.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        com.google.android.libraries.navigation.internal.aaq.m mVar = this.f7946m;
        mVar.f8105e.a();
        s.k(cVar, "pano");
        synchronized (mVar) {
            try {
                if (p.f(com.google.android.libraries.navigation.internal.aaq.m.f8100a, 4)) {
                    String str3 = mVar.f8107g.f8196b;
                    String str4 = cVar.f8196b;
                }
                if (r.a(mVar.f8107g, cVar)) {
                    return;
                }
                mVar.f8107g = cVar;
                if (cVar.i()) {
                    erVar = null;
                } else {
                    s.d(!cVar.i(), "NULL_TARGET");
                    erVar = cVar.f8207m;
                }
                mVar.f8108h = erVar;
                mVar.f8109i = -1;
                mVar.f8110j = null;
                mVar.f8111k = null;
                mVar.f8103c.b();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aao.c
    public final boolean v(int i7, int i8) {
        this.f7944k.a();
        String str = f7934b;
        p.f(str, 4);
        int iA = this.f7946m.a(i7, i8);
        this.f7958z = iA;
        this.A = iA;
        this.f7946m.b(iA);
        p.f(str, 4);
        return this.f7958z != -1;
    }
}
