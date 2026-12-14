package com.google.android.libraries.navigation.internal.no;

import androidx.tracing.Trace;
import com.google.android.libraries.geo.mapcore.api.model.r;
import com.google.android.libraries.geo.mapcore.api.model.z;
import com.google.android.libraries.navigation.internal.abd.ct;
import com.google.android.libraries.navigation.internal.aef.mf;
import com.google.android.libraries.navigation.internal.hi.y;
import com.google.android.libraries.navigation.internal.jp.n;
import com.google.android.libraries.navigation.internal.kd.w;
import com.google.android.libraries.navigation.internal.pl.k;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.ys.p;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class c implements com.google.android.libraries.navigation.internal.np.f {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f29347k = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.no.c");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final br f29348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.np.i f29349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.kc.b f29350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f29351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Boolean f29352e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.gf.a f29353f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.hi.d f29354g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final n f29355h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Executor f29357j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f29358l;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f29356i = -1.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f29359m = com.google.android.libraries.navigation.internal.iv.a.b(new br() { // from class: com.google.android.libraries.navigation.internal.no.a
        @Override // com.google.android.libraries.navigation.internal.ya.br
        public final Object a() {
            int iC;
            r rVar;
            final c cVar = this.f29345a;
            com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("CameraPositionManagerImpl.getInitialCameraPositionImpl");
            try {
                com.google.android.libraries.navigation.internal.ol.a aVar = new com.google.android.libraries.navigation.internal.ol.a();
                com.google.android.libraries.navigation.internal.np.i iVar = cVar.f29349b;
                if (iVar != null) {
                    iC = iVar.c(aVar);
                } else {
                    cVar.f29357j.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.no.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            c cVar2 = cVar;
                            com.google.android.libraries.navigation.internal.nk.d dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("CameraPositionManagerImpl.logUe3DefaultCameraPosition");
                            try {
                                n nVar = cVar2.f29355h;
                                com.google.android.libraries.navigation.internal.ju.g gVar = new com.google.android.libraries.navigation.internal.ju.g();
                                gVar.b(p.B);
                                nVar.n(gVar.a());
                                if (dVarB2 != null) {
                                    Trace.endSection();
                                }
                            } catch (Throwable th) {
                                if (dVarB2 != null) {
                                    try {
                                        Trace.endSection();
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                }
                                throw th;
                            }
                        }
                    });
                    aVar.b(com.google.android.libraries.navigation.internal.oj.p.a(cVar.f29353f.a()));
                    iC = 1;
                }
                cVar.f29352e = Boolean.valueOf(iC != 3);
                if (iC == 1) {
                    cVar.f29356i = 15.0f;
                } else {
                    cVar.f29356i = aVar.f30041c;
                }
                if (cVar.f29350c != null) {
                    w wVar = w.f27592a;
                }
                com.google.android.libraries.navigation.internal.np.i iVar2 = cVar.f29349b;
                if (iVar2 != null) {
                    iVar2.a();
                }
                if (Boolean.TRUE.equals(cVar.f29352e) && (rVar = (r) cVar.f29348a.a()) != null) {
                    ((k) cVar.f29351d.a()).j();
                    aVar.e(z.z(rVar));
                    aVar.f30041c = cVar.b(cVar.f29354g, cVar.f29356i);
                }
                ((k) cVar.f29351d.a()).l();
                com.google.android.libraries.navigation.internal.ol.d dVarA = aVar.a();
                if (dVarB != null) {
                    Trace.endSection();
                }
                return dVarA;
            } catch (Throwable th) {
                if (dVarB != null) {
                    try {
                        Trace.endSection();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
    });

    public c(br brVar, com.google.android.libraries.navigation.internal.np.i iVar, com.google.android.libraries.navigation.internal.kc.b bVar, com.google.android.libraries.navigation.internal.aei.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, com.google.android.libraries.navigation.internal.gf.a aVar3, com.google.android.libraries.navigation.internal.hi.d dVar, n nVar, Executor executor) {
        this.f29348a = brVar;
        this.f29349b = iVar;
        this.f29350c = bVar;
        this.f29351d = aVar;
        this.f29358l = aVar2;
        this.f29353f = aVar3;
        this.f29354g = dVar;
        this.f29355h = nVar;
        this.f29357j = executor;
    }

    @Override // com.google.android.libraries.navigation.internal.np.f
    public final float a() {
        this.f29359m.a();
        return b(this.f29354g, this.f29356i);
    }

    public final float b(com.google.android.libraries.navigation.internal.hi.d dVar, float f7) {
        com.google.android.libraries.navigation.internal.hi.r rVar = y.f25904z;
        int i7 = ct.f10125a;
        int i8 = i7 - 1;
        if (i7 == 0) {
            throw null;
        }
        dVar.a(rVar, i8);
        float f8 = ((mf) this.f29358l.a()).f17583j;
        if (f8 >= 0.0f) {
            f7 = f8;
        }
        return Math.min(21.0f, Math.max(2.0f, f7));
    }

    @Override // com.google.android.libraries.navigation.internal.np.f
    public final com.google.android.libraries.navigation.internal.ol.d c() {
        return (com.google.android.libraries.navigation.internal.ol.d) this.f29359m.a();
    }

    @Override // com.google.android.libraries.navigation.internal.np.f
    public final void d(boolean z6) {
        this.f29352e = Boolean.valueOf(z6);
    }

    @Override // com.google.android.libraries.navigation.internal.np.f
    public final boolean e() {
        Boolean bool = this.f29352e;
        if (bool != null) {
            return bool.booleanValue();
        }
        ((com.google.android.libraries.navigation.internal.ye.h) f29347k.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 774)).p("Attempted to access lastTrackingLocationState before value is initialized from storage");
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.np.f
    public final void f(com.google.android.libraries.navigation.internal.ol.a aVar, r rVar) {
        aVar.e(z.z(rVar));
        aVar.f30041c = a();
    }
}
