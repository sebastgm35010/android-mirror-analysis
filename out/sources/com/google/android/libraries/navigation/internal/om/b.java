package com.google.android.libraries.navigation.internal.om;

import androidx.tracing.Trace;
import com.google.android.libraries.geo.mapcore.api.model.r;
import com.google.android.libraries.navigation.internal.aef.gi;
import com.google.android.libraries.navigation.internal.hi.d;
import com.google.android.libraries.navigation.internal.hi.y;
import com.google.android.libraries.navigation.internal.jp.n;
import com.google.android.libraries.navigation.internal.ju.g;
import com.google.android.libraries.navigation.internal.nk.e;
import com.google.android.libraries.navigation.internal.np.i;
import com.google.android.libraries.navigation.internal.ol.k;
import com.google.android.libraries.navigation.internal.ys.p;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f30093b = TimeUnit.HOURS.toSeconds(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f30094a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f30095c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.gf.a f30096d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.h.a f30097e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f30098f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Executor f30099g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final c f30100h;

    public b(com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.gf.a aVar, com.google.android.libraries.navigation.internal.h.a aVar2, com.google.android.libraries.navigation.internal.aff.a aVar3, d dVar, n nVar, Executor executor) {
        this.f30096d = aVar;
        this.f30097e = aVar2;
        this.f30095c = bVar;
        this.f30098f = aVar3;
        this.f30094a = nVar;
        this.f30099g = executor;
        this.f30100h = new c(dVar);
    }

    @Override // com.google.android.libraries.navigation.internal.np.i
    public final void a() {
        c cVar = this.f30100h;
        cVar.a();
        if (cVar.b()) {
            cVar.f30108h.c().edit().remove(c.f30101a.toString()).remove(c.f30102b.toString()).remove(c.f30103c.toString()).remove(c.f30104d.toString()).remove(c.f30105e.toString()).remove(c.f30106f.toString()).remove(c.f30107g.toString()).apply();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.np.i
    public final void b(com.google.android.libraries.navigation.internal.ol.d dVar, boolean z6) {
        k kVar = new k(dVar, z6, this.f30095c.g().toEpochMilli());
        c cVar = this.f30100h;
        cVar.a();
        com.google.android.libraries.navigation.internal.ol.d dVar2 = kVar.f30089a;
        cVar.f30108h.c().edit().putFloat(c.f30101a.toString(), (float) dVar2.f30060i.f3765a).putFloat(c.f30102b.toString(), (float) dVar2.f30060i.f3766b).putFloat(c.f30103c.toString(), dVar2.f30062k).putFloat(c.f30104d.toString(), dVar2.f30063l).putFloat(c.f30105e.toString(), dVar2.f30064m).putBoolean(c.f30106f.toString(), kVar.f30090b).putLong(c.f30107g.toString(), kVar.f30091c).apply();
    }

    @Override // com.google.android.libraries.navigation.internal.np.i
    public final int c(com.google.android.libraries.navigation.internal.ol.a aVar) {
        k kVar;
        int i7;
        c cVar = this.f30100h;
        synchronized (cVar) {
            try {
                if (!cVar.f30109i) {
                    cVar.f30108h.z(new y[]{c.f30101a, c.f30102b, c.f30103c, c.f30104d, c.f30105e, c.f30106f, c.f30107g});
                    cVar.f30109i = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        try {
            if (cVar.b()) {
                Map<String, ?> all = cVar.f30108h.c().getAll();
                com.google.android.libraries.navigation.internal.ol.a aVar2 = new com.google.android.libraries.navigation.internal.ol.a();
                aVar2.d(new r(((Float) c.c(c.f30101a, Float.class, all)).floatValue(), ((Float) c.c(c.f30102b, Float.class, all)).floatValue()));
                aVar2.f30041c = ((Float) c.c(c.f30103c, Float.class, all)).floatValue();
                aVar2.f30042d = ((Float) c.c(c.f30104d, Float.class, all)).floatValue();
                aVar2.f30043e = ((Float) c.c(c.f30105e, Float.class, all)).floatValue();
                kVar = new k(aVar2.a(), ((Boolean) c.c(c.f30106f, Boolean.class, all)).booleanValue(), ((Long) c.c(c.f30107g, Long.class, all)).longValue());
            } else {
                kVar = null;
            }
        } catch (ClassCastException | IllegalArgumentException unused) {
        }
        if (kVar == null) {
            if (this.f30094a != null) {
                this.f30099g.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.om.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        b bVar = this.f30092a;
                        com.google.android.libraries.navigation.internal.nk.d dVarB = e.b("PreferencesMapCameraStorage.logUe3DefaultCameraPosition");
                        try {
                            n nVar = bVar.f30094a;
                            g gVar = new g();
                            gVar.b(p.B);
                            nVar.n(gVar.a());
                            if (dVarB != null) {
                                Trace.endSection();
                            }
                        } catch (Throwable th2) {
                            if (dVarB != null) {
                                try {
                                    Trace.endSection();
                                } catch (Throwable th3) {
                                    th2.addSuppressed(th3);
                                }
                            }
                            throw th2;
                        }
                    }
                });
            }
            com.google.android.libraries.navigation.internal.gf.a aVar3 = this.f30096d;
            aVar.b(com.google.android.libraries.navigation.internal.oj.p.a(aVar3 != null ? aVar3.a() : null));
            return 1;
        }
        aVar.b(kVar.f30089a);
        com.google.android.libraries.navigation.internal.h.a aVar4 = this.f30097e;
        com.google.android.libraries.navigation.internal.aff.a aVar5 = this.f30098f;
        gi giVar = aVar5 != null ? (gi) aVar5.a() : null;
        long epochMilli = this.f30095c.g().toEpochMilli();
        long j7 = kVar.f30091c;
        if (aVar4 != null && aVar4.a()) {
            long j8 = f30093b;
            if (giVar != null && (giVar.f16984b & 8) != 0 && (i7 = giVar.f16985c) >= 0) {
                j8 = i7;
            }
            if (TimeUnit.MILLISECONDS.toSeconds(epochMilli - j7) >= j8) {
                return 2;
            }
        }
        return kVar.f30090b ? 2 : 3;
    }
}
