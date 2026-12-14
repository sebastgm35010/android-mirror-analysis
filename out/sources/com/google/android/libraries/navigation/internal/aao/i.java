package com.google.android.libraries.navigation.internal.aao;

import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.maps.ao;
import com.google.android.gms.maps.ap;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.google.android.gms.maps.model.StreetViewPanoramaCamera;
import com.google.android.gms.maps.model.StreetViewPanoramaLocation;
import com.google.android.libraries.navigation.internal.aad.ak;
import com.google.android.libraries.navigation.internal.aad.p;
import com.google.android.libraries.navigation.internal.aad.r;
import com.google.android.libraries.navigation.internal.aad.s;
import com.google.android.libraries.navigation.internal.aad.z;
import com.google.android.libraries.navigation.internal.aaf.gl;
import com.google.android.libraries.navigation.internal.aaf.gn;
import com.google.android.libraries.navigation.internal.aaf.he;
import com.google.android.libraries.navigation.internal.aaf.hf;
import com.google.android.libraries.navigation.internal.aaf.hh;
import com.google.android.libraries.navigation.internal.aaf.hi;
import com.google.android.libraries.navigation.internal.aau.k;
import com.google.android.libraries.navigation.internal.lq.bv;
import com.google.android.libraries.navigation.internal.lq.bx;
import com.google.maps.api.android.lib6.common.apiexception.ExternalError;
import com.google.maps.api.android.lib6.common.apiexception.ExternalRuntimeException;

/* JADX INFO: loaded from: classes4.dex */
public final class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f7983a = "i";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Handler f7984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final z f7985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    @VisibleForTesting
    final Runnable f7986d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    @VisibleForTesting
    final Runnable f7987e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    @VisibleForTesting
    final com.google.android.libraries.navigation.internal.aff.a f7988f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7989g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public bx f7990h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public hh f7991i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public bv f7992j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public h f7993k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public com.google.android.libraries.navigation.internal.aar.i f7994l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NonNull
    public com.google.android.libraries.navigation.internal.aar.c f7995m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public com.google.android.libraries.navigation.internal.aar.f f7996n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public Double f7997o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public com.google.android.libraries.navigation.internal.aar.c f7998p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    public com.google.android.libraries.navigation.internal.aar.c f7999q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public com.google.android.libraries.navigation.internal.aar.a f8000r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public com.google.android.libraries.navigation.internal.aar.f f8001s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NonNull
    public StreetViewPanoramaCamera f8002t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @Nullable
    public b f8003u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    public StreetViewPanoramaCamera f8004v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    private final ak f8005w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    private final com.google.android.libraries.navigation.internal.aau.h f8006x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    private final com.google.android.libraries.navigation.internal.aad.a f8007y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    private final d f8008z;

    public i(@NonNull ak akVar, @NonNull com.google.android.libraries.navigation.internal.aau.h hVar) {
        Handler handler = new Handler(Looper.getMainLooper());
        z zVar = z.f6127a;
        com.google.android.libraries.navigation.internal.aad.a aVar = com.google.android.libraries.navigation.internal.aad.a.f6067a;
        d dVar = new d();
        this.f8005w = akVar;
        s.k(hVar, "frameRequestor");
        this.f8006x = hVar;
        this.f7984b = handler;
        s.k(zVar, "uiThreadChecker");
        this.f7985c = zVar;
        this.f8007y = aVar;
        this.f8008z = dVar;
        this.f7986d = new Runnable() { // from class: com.google.android.libraries.navigation.internal.aao.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f7980a.g();
            }
        };
        this.f7987e = new Runnable() { // from class: com.google.android.libraries.navigation.internal.aao.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f7981a.f();
            }
        };
        this.f7988f = new com.google.android.libraries.navigation.internal.aff.a() { // from class: com.google.android.libraries.navigation.internal.aao.g
            @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
            public final Object a() {
                i iVar = this.f7982a;
                iVar.f7985c.a();
                p.f(i.f7983a, 2);
                com.google.android.libraries.navigation.internal.aar.i iVar2 = null;
                if (!iVar.f7989g && !iVar.f7995m.i() && iVar.c() != null) {
                    iVar2 = iVar.f7994l;
                }
                if (iVar2 != null) {
                    return iVar2;
                }
                throw new IllegalStateException("Raycaster requested before View layout.");
            }
        };
        this.f7989g = false;
        this.f7990h = null;
        this.f7991i = null;
        this.f7992j = null;
        this.f7993k = null;
        com.google.android.libraries.navigation.internal.aar.c cVar = com.google.android.libraries.navigation.internal.aar.c.f8195a;
        this.f7995m = cVar;
        this.f7996n = null;
        this.f8002t = hi.f6900a;
        this.f8003u = null;
        this.f7994l = null;
        synchronized (this) {
            this.f7997o = null;
            this.f7998p = cVar;
            this.f7999q = cVar;
            this.f8000r = null;
            this.f8001s = null;
            this.f8004v = null;
        }
    }

    @NonNull
    public final com.google.android.libraries.navigation.internal.aar.c a() {
        this.f7985c.a();
        return this.f7995m;
    }

    @NonNull
    public final com.google.android.libraries.navigation.internal.aar.f b(@NonNull String str, @Nullable StreetViewPanoramaCamera streetViewPanoramaCamera, boolean z6) {
        com.google.android.libraries.navigation.internal.aas.b bVar;
        com.google.android.libraries.navigation.internal.aar.f fVar;
        this.f7985c.a();
        String str2 = f7983a;
        p.f(str2, 4);
        s.k(str, "destinationPanoId");
        if (this.f7989g) {
            return new com.google.android.libraries.navigation.internal.aar.f(com.google.android.libraries.navigation.internal.aar.c.f8195a);
        }
        this.f7985c.a();
        p.f(str2, 4);
        s.k(str, "destinationPanoId");
        if (this.f7995m.i()) {
            fVar = new com.google.android.libraries.navigation.internal.aar.f(this.f7995m, str, streetViewPanoramaCamera, z6);
        } else {
            com.google.android.libraries.navigation.internal.aas.a aVarG = this.f7995m.g();
            if (str != null && aVarG.c()) {
                com.google.android.libraries.navigation.internal.aas.b[] bVarArr = aVarG.f8272f;
                int length = bVarArr.length;
                int i7 = 0;
                while (true) {
                    if (i7 < length) {
                        com.google.android.libraries.navigation.internal.aas.b bVar2 = bVarArr[i7];
                        if (bVar2 != null && r.a(bVar2.f8273e, str)) {
                            bVar = bVar2;
                            break;
                        }
                        i7++;
                    } else {
                        bVar = null;
                        break;
                    }
                }
            } else {
                bVar = null;
                break;
            }
            if (bVar == null) {
                fVar = new com.google.android.libraries.navigation.internal.aar.f(this.f7995m, str, streetViewPanoramaCamera, z6);
            } else {
                com.google.android.libraries.navigation.internal.aar.c cVar = this.f7995m;
                s.k(cVar, "srcPanoTarget");
                fVar = new com.google.android.libraries.navigation.internal.aar.f(cVar, bVar.f8273e, bVar, streetViewPanoramaCamera, z6, com.google.android.libraries.navigation.internal.aar.f.f8222a);
            }
        }
        e(fVar);
        return fVar;
    }

    @Nullable
    @VisibleForTesting
    public final com.google.android.libraries.navigation.internal.aar.i c() {
        this.f7985c.a();
        ak akVar = this.f8005w;
        int width = akVar.getWidth();
        int height = akVar.getHeight();
        if (width == 0 || height == 0) {
            p.f(f7983a, 3);
            this.f7994l = null;
            return null;
        }
        com.google.android.libraries.navigation.internal.aar.i iVar = this.f7994l;
        if (iVar == null) {
            p.f(f7983a, 4);
            com.google.android.libraries.navigation.internal.aar.i iVar2 = new com.google.android.libraries.navigation.internal.aar.i(this.f8002t, width, height);
            this.f7994l = iVar2;
            return iVar2;
        }
        if (width != iVar.f8243h || height != iVar.f8244i) {
            p.f(f7983a, 4);
            com.google.android.libraries.navigation.internal.aar.i iVar3 = new com.google.android.libraries.navigation.internal.aar.i(this.f8002t, width, height);
            this.f7994l = iVar3;
            return iVar3;
        }
        if (r.a(new StreetViewPanoramaCamera(iVar.f8242g, iVar.f8240e, iVar.f8241f), this.f8002t)) {
            return this.f7994l;
        }
        p.f(f7983a, 2);
        com.google.android.libraries.navigation.internal.aar.i iVarB = this.f7994l.b(this.f8002t);
        this.f7994l = iVarB;
        return iVarB;
    }

    public final void d(@NonNull b bVar) {
        this.f7985c.a();
        p.f(f7983a, 4);
        if (this.f7989g) {
            return;
        }
        this.f8003u = bVar;
        run();
    }

    public final void e(@NonNull com.google.android.libraries.navigation.internal.aar.f fVar) {
        this.f7985c.a();
        p.f(f7983a, 4);
        if (this.f7993k != null && !fVar.f()) {
            this.f7993k.u(com.google.android.libraries.navigation.internal.aar.c.f8195a);
        }
        this.f7996n = fVar;
        StreetViewPanoramaCamera streetViewPanoramaCamera = fVar.f8226e;
        if (streetViewPanoramaCamera != null) {
            this.f8003u = new com.google.android.libraries.navigation.internal.aap.b(streetViewPanoramaCamera, 1.0d, fVar.f8224c);
        }
        run();
    }

    @VisibleForTesting
    final void f() {
        this.f7985c.a();
        if (this.f7989g) {
            return;
        }
        p.f(f7983a, 2);
        bv bvVar = this.f7992j;
        if (bvVar != null) {
            try {
                ((ap) bvVar).f3409a.onStreetViewPanoramaCameraChange(this.f8002t);
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            } catch (Error e8) {
                throw new ExternalError(e8);
            } catch (RuntimeException e9) {
                throw new ExternalRuntimeException(e9);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0053  */
    @VisibleForTesting
    final void g() {
        String str;
        this.f7985c.a();
        if (this.f7989g) {
            return;
        }
        StreetViewPanoramaLocation streetViewPanoramaLocationE = this.f7995m.i() ? null : this.f7995m.e();
        if (this.f7995m.i()) {
            str = "";
        } else {
            com.google.android.libraries.navigation.internal.aar.c cVar = this.f7995m;
            s.d(!cVar.i(), "NULL_TARGET");
            if (cVar.f8199e.booleanValue()) {
                com.google.android.libraries.navigation.internal.aar.c cVar2 = this.f7995m;
                s.d(!cVar2.i(), "NULL_TARGET");
                s.d(cVar2.f8199e.booleanValue(), "hasCopyright");
                str = cVar2.f8200f;
            } else {
                str = "";
            }
        }
        p.f(f7983a, 4);
        h hVar = this.f7993k;
        if (hVar != null) {
            hVar.u(this.f7995m);
        }
        hh hhVar = this.f7991i;
        if (hhVar != null) {
            final com.google.android.libraries.navigation.internal.aan.e eVar = (com.google.android.libraries.navigation.internal.aan.e) hhVar;
            eVar.f7944k.a();
            s.k(str, "copyrightStr");
            p.f(com.google.android.libraries.navigation.internal.aan.e.f7934b, 4);
            if (com.google.android.libraries.navigation.internal.aaf.b.a(eVar.f7936c)) {
                com.google.android.libraries.navigation.internal.aar.c cVarA = eVar.f7942i.a();
                if (cVarA.i()) {
                    eVar.setContentDescription(String.format("%s: %s", eVar.f7947n, eVar.f7948o));
                } else {
                    s.d(!cVarA.i(), "NULL_TARGET");
                    gn gnVar = new gn(cVarA.f8198d, 21.0f);
                    final String str2 = cVarA.f8196b;
                    gnVar.f6812b = new gl() { // from class: com.google.android.libraries.navigation.internal.aan.d
                        @Override // com.google.android.libraries.navigation.internal.aaf.gl
                        public final void a(gn gnVar2) {
                            String str3 = str2;
                            s.k(str3, "requestedPanoId");
                            e eVar2 = eVar;
                            com.google.android.libraries.navigation.internal.aar.c cVarA2 = eVar2.f7942i.a();
                            if (cVarA2.i() || !r.a(str3, cVarA2.f8196b)) {
                                return;
                            }
                            if (gnVar2.k() <= 0) {
                                eVar2.setContentDescription(String.format("%s: %s", eVar2.f7947n, eVar2.f7949p));
                            } else {
                                eVar2.setContentDescription(String.format("%s: %s", eVar2.f7947n, gnVar2.l().a()));
                            }
                        }
                    };
                    eVar.f7937d.j(gnVar);
                }
            } else {
                eVar.setContentDescription("");
            }
            hh hhVar2 = eVar.f7952s;
            if (hhVar2 != null) {
                boolean z6 = (streetViewPanoramaLocationE == null || com.google.android.libraries.navigation.internal.aad.e.f6098h) ? false : true;
                final hf hfVar = ((he) hhVar2).f6877a;
                hfVar.f6881c.a(str);
                hfVar.f6881c.f6896a.setVisibility(true != z6 ? 8 : 0);
                if (streetViewPanoramaLocationE != null && com.google.android.libraries.navigation.internal.aaf.b.a(hfVar.f6882d.f6308a)) {
                    gn gnVar2 = new gn(streetViewPanoramaLocationE.position, 21.0f);
                    gnVar2.f6812b = new gl() { // from class: com.google.android.libraries.navigation.internal.aaf.hd
                        @Override // com.google.android.libraries.navigation.internal.aaf.gl
                        public final void a(gn gnVar3) {
                            if (gnVar3.k() > 0) {
                                hf hfVar2 = hfVar;
                                gm gmVarL = gnVar3.l();
                                ((View) hfVar2.f6879a).announceForAccessibility(hfVar2.f6882d.n(com.google.android.gms.maps.am.f3373i) + ": " + gmVarL.a());
                            }
                        }
                    };
                    hfVar.f6883e.j(gnVar2);
                }
            }
        }
        bx bxVar = this.f7990h;
        if (bxVar != null) {
            try {
                ((ao) bxVar).f3408a.onStreetViewPanoramaChange(streetViewPanoramaLocationE);
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            } catch (Error e8) {
                throw new ExternalError(e8);
            } catch (RuntimeException e9) {
                throw new ExternalRuntimeException(e9);
            }
        }
    }

    public final void h(@NonNull StreetViewPanoramaCamera streetViewPanoramaCamera, long j7) {
        this.f7985c.a();
        p.f(f7983a, 4);
        s.k(streetViewPanoramaCamera, "camera");
        if (this.f7989g) {
            return;
        }
        d(j7 == 0 ? new com.google.android.libraries.navigation.internal.aap.c(streetViewPanoramaCamera) : new com.google.android.libraries.navigation.internal.aap.b(streetViewPanoramaCamera, j7 / 1000.0d, false));
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0207  */
    /* JADX WARN: Code duplicated, block: B:93:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:94:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:98:0x01fc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x01fe  */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z6;
        boolean z7;
        boolean z8;
        float fPow;
        float f7;
        this.f7985c.a();
        String str = f7983a;
        p.f(str, 2);
        if (this.f7989g) {
            return;
        }
        this.f7984b.removeCallbacks(this);
        if (this.f7996n == null && this.f8003u == null) {
            this.f8006x.b();
            return;
        }
        z zVar = this.f7985c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        zVar.a();
        int i7 = Integer.MAX_VALUE;
        if (this.f7996n == null) {
            z7 = false;
        } else {
            p.f(str, 2);
            com.google.android.libraries.navigation.internal.aar.c cVarB = this.f7996n.b();
            synchronized (this) {
                try {
                    this.f7997o = Double.valueOf(this.f7996n.a(jCurrentTimeMillis * 0.001d));
                    z6 = this.f7996n.e() && cVarB != null && this.f7996n.d();
                    if (z6) {
                        this.f7998p = cVarB;
                        this.f7999q = null;
                        this.f8000r = null;
                        this.f8001s = null;
                    } else {
                        com.google.android.libraries.navigation.internal.aar.f fVar = this.f7996n;
                        this.f7998p = fVar.f8223b;
                        this.f7999q = cVarB;
                        this.f8000r = fVar.f8225d;
                        this.f8001s = fVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f7996n.e()) {
                if (cVarB == null) {
                    p.f(str, 2);
                } else if (z6) {
                    p.f(str, 4);
                    this.f7996n = null;
                    this.f7995m = cVarB;
                    d dVar = this.f8008z;
                    s.k(cVarB, "pano");
                    if (cVarB.i()) {
                        dVar.f7969b = false;
                        dVar.f7979l = Integer.MAX_VALUE;
                    } else if (!dVar.f7969b || !r.a(dVar.f7970c, cVarB.f8196b)) {
                        dVar.f7969b = true;
                        dVar.f7970c = cVarB.f8196b;
                        s.d(!cVarB.i(), "NULL_TARGET");
                        dVar.f7971d = cVarB.f8205k.floatValue();
                        s.d(!cVarB.i(), "NULL_TARGET");
                        dVar.f7972e = cVarB.f8206l.floatValue();
                        dVar.f7973f = cVarB.a();
                        dVar.f7974g = cVarB.b();
                        dVar.a();
                    }
                    this.f7984b.postDelayed(this.f7986d, 0L);
                    this.f8006x.b();
                } else {
                    p.f(str, 2);
                    this.f8006x.b();
                }
                z7 = false;
            } else {
                p.f(str, 2);
                this.f8006x.b();
                z7 = true;
            }
        }
        z zVar2 = this.f7985c;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        zVar2.a();
        if (this.f8003u == null) {
            z7 = z7;
            z8 = false;
        } else {
            p.f(str, 2);
            ak akVar = this.f8005w;
            int width = akVar.getWidth();
            int height = akVar.getHeight();
            if (width == 0 || height == 0) {
                z7 = z7;
                p.f(str, 3);
            } else {
                d dVar2 = this.f8008z;
                if (width == 0 || height == 0) {
                    dVar2.f7975h = false;
                    dVar2.f7979l = Integer.MAX_VALUE;
                } else if (!dVar2.f7975h || dVar2.f7976i != width || dVar2.f7977j != height) {
                    dVar2.f7975h = true;
                    dVar2.f7976i = width;
                    dVar2.f7977j = height;
                    dVar2.f7978k = k.d(width, height, 90.0d);
                    dVar2.a();
                }
                d dVar3 = this.f8008z;
                b bVar = this.f8003u;
                StreetViewPanoramaCamera streetViewPanoramaCamera = this.f8002t;
                com.google.android.libraries.navigation.internal.aff.a aVar = this.f7988f;
                if (dVar3.f7969b && dVar3.f7975h) {
                    i7 = dVar3.f7979l;
                }
                StreetViewPanoramaCamera streetViewPanoramaCameraA = bVar.a(streetViewPanoramaCamera, aVar, i7, jCurrentTimeMillis2 * 0.001d);
                if (streetViewPanoramaCameraA != null && dVar3.f7969b && dVar3.f7975h) {
                    float f8 = streetViewPanoramaCameraA.zoom;
                    float f9 = dVar3.f7979l;
                    float f10 = streetViewPanoramaCameraA.tilt;
                    float fI = k.i(f8, 0.0f, f9);
                    float f11 = dVar3.f7972e;
                    float f12 = dVar3.f7971d;
                    boolean z9 = f11 < 90.0f;
                    boolean z10 = f12 > -90.0f;
                    if (z9) {
                        fPow = (float) (Math.pow(2.0d, -fI) * 0.5d * dVar3.f7978k);
                        if (f11 - f12 <= fPow + fPow) {
                            f7 = (f12 + f11) / 2.0f;
                        } else if (!z9 && f10 + fPow > f11) {
                            f7 = f11 - fPow;
                        } else if (z10 || f10 - fPow >= f12) {
                            f7 = f10;
                        } else {
                            f7 = f12 + fPow;
                        }
                    } else if (z10) {
                        z10 = true;
                        fPow = (float) (Math.pow(2.0d, -fI) * 0.5d * dVar3.f7978k);
                        if (f11 - f12 <= fPow + fPow) {
                            f7 = (f12 + f11) / 2.0f;
                        } else if (!z9) {
                            if (z10) {
                                f7 = f10;
                            } else {
                                f7 = f10;
                            }
                        } else if (z10) {
                            f7 = f10;
                        } else {
                            f7 = f10;
                        }
                    } else {
                        f7 = f10;
                    }
                    if (f7 != f10 || fI != f8) {
                        streetViewPanoramaCameraA = new StreetViewPanoramaCamera(fI, f7, streetViewPanoramaCameraA.bearing);
                    }
                }
                p.f(str, 2);
                if (streetViewPanoramaCameraA != null && !r.a(streetViewPanoramaCameraA, this.f8002t)) {
                    this.f8002t = streetViewPanoramaCameraA;
                    synchronized (this) {
                        this.f8004v = streetViewPanoramaCameraA;
                    }
                    this.f8006x.b();
                    this.f7984b.postDelayed(this.f7987e, 0L);
                }
                if (this.f8003u.b()) {
                    p.f(str, 4);
                    this.f8003u = null;
                    z8 = false;
                }
            }
            z8 = true;
        }
        if (z7 || z8) {
            this.f7984b.postDelayed(this, 16L);
        }
    }
}
