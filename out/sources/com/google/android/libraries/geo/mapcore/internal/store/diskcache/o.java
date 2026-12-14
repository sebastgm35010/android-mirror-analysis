package com.google.android.libraries.geo.mapcore.internal.store.diskcache;

import androidx.tracing.Trace;
import com.google.android.libraries.geo.mapcore.api.model.aw;
import com.google.android.libraries.geo.mapcore.api.model.az;
import com.google.android.libraries.geo.mapcore.api.model.ba;
import com.google.android.libraries.navigation.internal.acg.an;
import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.dv.q;
import com.google.android.libraries.navigation.internal.dv.r;
import com.google.android.libraries.navigation.internal.dv.s;
import com.google.android.libraries.navigation.internal.ps.bw;
import com.google.android.libraries.navigation.internal.ps.bx;
import com.google.android.libraries.navigation.internal.ps.ca;
import com.google.android.libraries.navigation.internal.ps.cb;
import com.google.android.libraries.navigation.internal.ps.cd;
import com.google.android.libraries.navigation.internal.ps.ce;
import com.google.android.libraries.navigation.internal.ps.t;
import com.google.android.libraries.navigation.internal.qd.bt;
import java.io.IOException;
import java.util.Locale;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes4.dex */
public class o implements com.google.android.libraries.navigation.internal.qe.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f4271a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.geo.mapcore.internal.store.diskcache.o");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final an f4272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final aw f4273c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ca f4274d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final g f4275e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.qe.e f4276f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ne.a f4277g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ba f4278h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f4279i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.kc.b f4280j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final bt f4281k;

    public o(ba baVar, g gVar, aw awVar, ca caVar, com.google.android.libraries.navigation.internal.qe.e eVar, com.google.android.libraries.navigation.internal.ne.a aVar, bt btVar, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.kc.b bVar2) {
        this.f4278h = baVar;
        this.f4275e = gVar;
        this.f4272b = awVar.f3671c;
        this.f4273c = awVar;
        this.f4274d = caVar;
        this.f4276f = eVar;
        this.f4277g = aVar;
        this.f4281k = btVar;
        this.f4279i = bVar;
        this.f4280j = bVar2;
    }

    static s c(s sVar, com.google.android.libraries.navigation.internal.mb.b bVar) {
        s sVarR = r(sVar);
        bb bbVar = (bb) sVarR.H(5);
        bbVar.z(sVarR);
        r rVar = (r) bbVar;
        if ((sVarR.f23225b & 32) != 0) {
            long jP = p(bVar, sVarR.f23231h);
            if (!rVar.f15117b.G()) {
                rVar.x();
            }
            s sVar2 = (s) rVar.f15117b;
            sVar2.f23225b |= 32;
            sVar2.f23231h = jP;
        }
        if ((sVarR.f23225b & 64) != 0) {
            long jP2 = p(bVar, sVarR.f23232i);
            if (!rVar.f15117b.G()) {
                rVar.x();
            }
            s sVar3 = (s) rVar.f15117b;
            sVar3.f23225b |= 64;
            sVar3.f23232i = jP2;
        }
        return (s) rVar.v();
    }

    static s i(s sVar, com.google.android.libraries.navigation.internal.mb.b bVar) {
        s sVarR = r(sVar);
        bb bbVar = (bb) sVarR.H(5);
        bbVar.z(sVarR);
        r rVar = (r) bbVar;
        if ((sVarR.f23225b & 32) != 0) {
            long jA = com.google.android.libraries.navigation.internal.mb.e.a(bVar, sVarR.f23231h);
            if (!rVar.f15117b.G()) {
                rVar.x();
            }
            s sVar2 = (s) rVar.f15117b;
            sVar2.f23225b |= 32;
            sVar2.f23231h = jA;
        }
        if ((sVarR.f23225b & 64) != 0) {
            long jA2 = com.google.android.libraries.navigation.internal.mb.e.a(bVar, sVarR.f23232i);
            if (!rVar.f15117b.G()) {
                rVar.x();
            }
            s sVar3 = (s) rVar.f15117b;
            sVar3.f23225b |= 64;
            sVar3.f23232i = jA2;
        }
        return (s) rVar.v();
    }

    private static long p(com.google.android.libraries.navigation.internal.mb.b bVar, long j7) {
        if (j7 >= 0) {
            return Math.max(0L, (j7 + bVar.c()) - bVar.g().toEpochMilli());
        }
        return -1L;
    }

    private final r q(bx bxVar, int i7, String str, String str2, int i8) {
        r rVar = (r) s.f23223a.q();
        com.google.android.libraries.navigation.internal.dv.o oVarA = cb.a(this.f4273c, this.f4274d, bxVar, str, str2);
        if (!rVar.f15117b.G()) {
            rVar.x();
        }
        s sVar = (s) rVar.f15117b;
        oVarA.getClass();
        sVar.f23226c = oVarA;
        sVar.f23225b |= 1;
        if (i7 != 0) {
            if (!rVar.f15117b.G()) {
                rVar.x();
            }
            s sVar2 = (s) rVar.f15117b;
            sVar2.f23225b |= 256;
            sVar2.f23234k = i7;
        }
        if (i8 != 0) {
            if (!rVar.f15117b.G()) {
                rVar.x();
            }
            s sVar3 = (s) rVar.f15117b;
            sVar3.f23225b |= 4;
            sVar3.f23228e = i8;
        }
        long jC = this.f4278h.c(this.f4272b, this.f4279i);
        if (jC != -1) {
            if (!rVar.f15117b.G()) {
                rVar.x();
            }
            s sVar4 = (s) rVar.f15117b;
            sVar4.f23225b |= 32;
            sVar4.f23231h = jC;
        }
        long jE = this.f4278h.e(this.f4272b, this.f4279i);
        if (jE != -1) {
            if (!rVar.f15117b.G()) {
                rVar.x();
            }
            s sVar5 = (s) rVar.f15117b;
            sVar5.f23225b |= 64;
            sVar5.f23232i = jE;
        }
        return rVar;
    }

    private static s r(s sVar) {
        if ((sVar.f23225b & 4) != 0 && sVar.f23228e == 0) {
            bb bbVar = (bb) sVar.H(5);
            bbVar.z(sVar);
            r rVar = (r) bbVar;
            if (!rVar.f15117b.G()) {
                rVar.x();
            }
            s sVar2 = (s) rVar.f15117b;
            sVar2.f23225b &= -5;
            sVar2.f23228e = 0;
            sVar = (s) rVar.v();
        }
        if ((sVar.f23225b & 32) != 0 && sVar.f23231h == -1) {
            bb bbVar2 = (bb) sVar.H(5);
            bbVar2.z(sVar);
            r rVar2 = (r) bbVar2;
            if (!rVar2.f15117b.G()) {
                rVar2.x();
            }
            s sVar3 = (s) rVar2.f15117b;
            sVar3.f23225b &= -33;
            sVar3.f23231h = 0L;
            sVar = (s) rVar2.v();
        }
        if ((sVar.f23225b & 64) != 0 && sVar.f23232i == -1) {
            bb bbVar3 = (bb) sVar.H(5);
            bbVar3.z(sVar);
            r rVar3 = (r) bbVar3;
            if (!rVar3.f15117b.G()) {
                rVar3.x();
            }
            s sVar4 = (s) rVar3.f15117b;
            sVar4.f23225b &= -65;
            sVar4.f23232i = 0L;
            sVar = (s) rVar3.v();
        }
        if ((sVar.f23225b & 8) != 0 && sVar.f23229f == -1) {
            bb bbVar4 = (bb) sVar.H(5);
            bbVar4.z(sVar);
            r rVar4 = (r) bbVar4;
            if (!rVar4.f15117b.G()) {
                rVar4.x();
            }
            s sVar5 = (s) rVar4.f15117b;
            sVar5.f23225b &= -9;
            sVar5.f23229f = 0;
            sVar = (s) rVar4.v();
        }
        if ((sVar.f23225b & 16) != 0 && sVar.f23230g == -1) {
            bb bbVar5 = (bb) sVar.H(5);
            bbVar5.z(sVar);
            r rVar5 = (r) bbVar5;
            if (!rVar5.f15117b.G()) {
                rVar5.x();
            }
            s sVar6 = (s) rVar5.f15117b;
            sVar6.f23225b &= -17;
            sVar6.f23230g = 0;
            sVar = (s) rVar5.v();
        }
        if ((sVar.f23225b & 256) != 0 && sVar.f23234k == 0) {
            bb bbVar6 = (bb) sVar.H(5);
            bbVar6.z(sVar);
            r rVar6 = (r) bbVar6;
            if (!rVar6.f15117b.G()) {
                rVar6.x();
            }
            s sVar7 = (s) rVar6.f15117b;
            sVar7.f23225b &= -257;
            sVar7.f23234k = 0;
            sVar = (s) rVar6.v();
        }
        if ((sVar.f23225b & 512) != 0 && sVar.f23235l.equals("")) {
            bb bbVar7 = (bb) sVar.H(5);
            bbVar7.z(sVar);
            r rVar7 = (r) bbVar7;
            if (!rVar7.f15117b.G()) {
                rVar7.x();
            }
            s sVar8 = (s) rVar7.f15117b;
            sVar8.f23225b &= -513;
            sVar8.f23235l = s.f23223a.f23235l;
            sVar = (s) rVar7.v();
        }
        if ((sVar.f23225b & 2) == 0 || sVar.f23227d != -1) {
            return sVar;
        }
        bb bbVar8 = (bb) sVar.H(5);
        bbVar8.z(sVar);
        r rVar8 = (r) bbVar8;
        if (!rVar8.f15117b.G()) {
            rVar8.x();
        }
        s sVar9 = (s) rVar8.f15117b;
        sVar9.f23225b &= -3;
        sVar9.f23227d = 0;
        return (s) rVar8.v();
    }

    private final boolean s(bx bxVar, s sVar) {
        long epochMilli = this.f4279i.g().toEpochMilli();
        long j7 = sVar.f23236m;
        if (j7 < epochMilli || (sVar.f23225b & 32) == 0 || j7 - epochMilli <= sVar.f23231h - j7) {
            return false;
        }
        this.f4272b.name();
        try {
            this.f4275e.f(cb.a(this.f4273c, this.f4274d, bxVar, this.f4281k.a(), Locale.getDefault().toLanguageTag()));
            ((com.google.android.libraries.navigation.internal.kb.j) this.f4280j.a(com.google.android.libraries.navigation.internal.kd.k.f27497b)).b(this.f4272b.af);
            return true;
        } catch (IOException unused) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(1225)).x("Failed to delete tile with invalid timestamp: coords= %s , paintRequestTemplateTileType= %s :", bxVar, this.f4272b.name());
            return true;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.qe.d
    public final s a(bx bxVar) {
        try {
            s sVarD = this.f4275e.d(cb.a(this.f4273c, this.f4274d, bxVar, this.f4281k.a(), this.f4277g.b().toLanguageTag()));
            if (sVarD == null || s(bxVar, sVarD)) {
                return null;
            }
            return c(sVarD, this.f4279i);
        } catch (IOException unused) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(1214)).x("Get tile metadata failed: coords= %s , paintRequestTemplateTileType= %s :", bxVar, this.f4272b.name());
            return null;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.qe.g
    public final bw b(bx bxVar) {
        q qVarC;
        com.google.android.libraries.navigation.internal.dv.o oVarA = cb.a(this.f4273c, this.f4274d, bxVar, this.f4281k.a(), Locale.getDefault().toLanguageTag());
        try {
            qVarC = this.f4275e.c(oVarA);
        } catch (IOException unused) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(1218)).x("getTile failed: coords= %s , paintRequestTemplateTileType= %s :", bxVar, this.f4272b.name());
            qVarC = null;
        }
        if (qVarC != null) {
            s sVar = qVarC.f23219b;
            if (sVar == null) {
                sVar = s.f23223a;
            }
            if (s(bxVar, sVar)) {
                qVarC = null;
            }
        }
        if (qVarC == null) {
            return null;
        }
        s sVar2 = qVarC.f23219b;
        if (sVar2 == null) {
            sVar2 = s.f23223a;
        }
        if (qVarC.f23220c.d() == 0) {
            return new t(c(sVar2, this.f4279i), this.f4272b, bxVar, az.DISK_CACHE);
        }
        ce ceVarA = this.f4276f.a(c(sVar2, this.f4279i), this.f4272b, bxVar, qVarC.f23220c.B(), true, az.DISK_CACHE);
        com.google.android.libraries.navigation.internal.ps.q qVar = (com.google.android.libraries.navigation.internal.ps.q) ceVarA;
        cd cdVar = qVar.f32766a;
        if (cdVar == cd.IO_ERROR || cdVar == cd.PARSE_ERROR) {
            this.f4272b.name();
            try {
                this.f4275e.f(oVarA);
            } catch (IOException unused2) {
                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(1217)).x("Failed to delete corrupt tile: coords= %s , paintRequestTemplateTileType= %s :", bxVar, this.f4272b.name());
            }
        }
        com.google.android.libraries.navigation.internal.of.d.a(this.f4280j, this.f4272b.af, ceVarA);
        ((com.google.android.libraries.navigation.internal.ye.h) f4271a.d(qVar.f32766a == cd.SUCCESS ? Level.FINE : Level.WARNING).F(1216)).y("Sqlite disk unpack result for tile type %s and coords %s - %s", this.f4272b.name(), bxVar, qVar.f32766a);
        return (bw) qVar.f32767b.f();
    }

    @Override // com.google.android.libraries.navigation.internal.qe.d
    public final void d() {
        g gVar = this.f4275e;
        synchronized (gVar) {
            try {
                if (gVar.f4229e) {
                    return;
                }
                com.google.android.libraries.navigation.internal.kb.l lVarA = ((com.google.android.libraries.navigation.internal.kb.m) gVar.f4228d.a(com.google.android.libraries.navigation.internal.kd.k.f27501f)).a();
                try {
                    try {
                        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("SqliteDiskCache.flushWrites");
                        try {
                            gVar.f4227c.b();
                            if (dVarB != null) {
                                Trace.endSection();
                            }
                            lVarA.a();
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
                    } catch (d e7) {
                        gVar.j(e7);
                        lVarA.a();
                    }
                } catch (Throwable th3) {
                    lVarA.a();
                    throw th3;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.qe.g
    public final void e(bx bxVar, bw bwVar) {
        throw new IllegalStateException("Don't store unencrypted tiles into tile cache.");
    }

    @Override // com.google.android.libraries.navigation.internal.qe.g
    public final void f(bx bxVar) {
        try {
            this.f4275e.h((s) q(bxVar, 0, this.f4281k.a(), Locale.getDefault().toLanguageTag(), 0).v());
        } catch (IOException unused) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(1221)).x("Not found tile insert failed: coords= %s , paintRequestTemplateTileType= %s :", bxVar, this.f4272b.name());
        }
    }

    @Override // com.google.android.libraries.navigation.internal.qe.d
    public final void g(s sVar) {
        try {
            g gVar = this.f4275e;
            com.google.android.libraries.navigation.internal.dv.o oVar = sVar.f23226c;
            if (oVar == null) {
                oVar = com.google.android.libraries.navigation.internal.dv.o.f23203a;
            }
            if (gVar.d(oVar) == null) {
                return;
            }
            sVar = i(sVar, this.f4279i);
            bb bbVar = (bb) sVar.H(5);
            bbVar.z(sVar);
            r rVar = (r) bbVar;
            long epochMilli = this.f4279i.g().toEpochMilli();
            if (!rVar.f15117b.G()) {
                rVar.x();
            }
            s sVar2 = (s) rVar.f15117b;
            sVar2.f23225b |= 1024;
            sVar2.f23236m = epochMilli;
            s sVar3 = (s) rVar.v();
            try {
                g gVar2 = this.f4275e;
                try {
                    try {
                        NativeSqliteDiskCacheImpl.nativeSqliteDiskCacheUpdateTileMetadata(((NativeSqliteDiskCacheImpl) gVar2.f4227c).f4213b, sVar3.m());
                        return;
                    } catch (com.google.android.apps.gmm.jni.util.c e7) {
                        throw new d(e7);
                    }
                } catch (d e8) {
                    gVar2.j(e8);
                    throw e8;
                }
            } catch (IOException unused) {
                sVar = sVar3;
            }
        } catch (IOException unused2) {
        }
        com.google.android.libraries.navigation.internal.dv.o oVar2 = sVar.f23226c;
        if (oVar2 == null) {
            oVar2 = com.google.android.libraries.navigation.internal.dv.o.f23203a;
        }
        com.google.android.libraries.navigation.internal.adc.d dVar = oVar2.f23209f;
        if (dVar == null) {
            dVar = com.google.android.libraries.navigation.internal.adc.d.f14936a;
        }
        ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(1223)).z("updateTileMetadata failed: coords= %d,%d,%d , paintRequestTemplateTileType= %s :", Integer.valueOf(dVar.f14939c), Integer.valueOf(dVar.f14940d), Integer.valueOf(dVar.f14941e), this.f4272b.name());
    }

    @Override // com.google.android.libraries.navigation.internal.qe.g
    public final boolean h(bx bxVar) {
        try {
            g gVar = this.f4275e;
            try {
                try {
                    return NativeSqliteDiskCacheImpl.nativeSqliteDiskCacheHasTile(((NativeSqliteDiskCacheImpl) gVar.f4227c).f4213b, cb.a(this.f4273c, this.f4274d, bxVar, this.f4281k.a(), Locale.getDefault().toLanguageTag()).m());
                } catch (com.google.android.apps.gmm.jni.util.c e7) {
                    throw new d(e7);
                }
            } catch (d e8) {
                gVar.j(e8);
                throw e8;
            }
        } catch (IOException unused) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(1226)).x("Failed to query tile: coords= %s , paintRequestTemplateTileType= %s :", bxVar, this.f4272b.name());
            return false;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.qe.g
    public final boolean j(bw bwVar) {
        return bwVar instanceof t;
    }

    @Override // com.google.android.libraries.navigation.internal.qe.d
    public final boolean k() {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.qe.d
    public final boolean l() {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.qe.d
    public final byte[] m(bx bxVar) {
        q qVarC;
        try {
            qVarC = this.f4275e.c(cb.a(this.f4273c, this.f4274d, bxVar, this.f4281k.a(), this.f4277g.b().toLanguageTag()));
        } catch (IOException unused) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(1227)).x("getTileData failed: coords= %s , paintRequestTemplateTileType= %s :", bxVar, this.f4272b.name());
            qVarC = null;
        }
        if (qVarC != null) {
            s sVar = qVarC.f23219b;
            if (sVar == null) {
                sVar = s.f23223a;
            }
            if (!s(bxVar, sVar)) {
                return qVarC.f23220c.B();
            }
        }
        return null;
    }

    @Override // com.google.android.libraries.navigation.internal.qe.d
    public final void n(bx bxVar, String str, String str2, int i7, int i8) {
        try {
            g gVar = this.f4275e;
            r rVarQ = q(bxVar, i7, str, str2, i8);
            if (!rVarQ.f15117b.G()) {
                rVarQ.x();
            }
            bi biVar = rVarQ.f15117b;
            s sVar = (s) biVar;
            s sVar2 = s.f23223a;
            sVar.f23225b |= 16;
            sVar.f23230g = -1;
            if (!biVar.G()) {
                rVarQ.x();
            }
            s sVar3 = (s) rVarQ.f15117b;
            sVar3.f23225b |= 8;
            sVar3.f23229f = -1;
            gVar.h((s) rVarQ.v());
        } catch (IOException unused) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(1222)).y("Empty Tile insert failed: coords= %s paintMajorEpoch= %d paintRequestTemplateTileType= %s :", bxVar, Integer.valueOf(i7), this.f4272b.name());
        }
    }

    @Override // com.google.android.libraries.navigation.internal.qe.d
    public final void o(s sVar, byte[] bArr, com.google.android.libraries.navigation.internal.mb.b bVar) {
        if (sVar.f23238o) {
            ((com.google.android.libraries.navigation.internal.ye.h) f4271a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 1220)).p("Attempting to insert an offroad tile into the SqliteDiskTileCache should not happen.");
            return;
        }
        bb bbVar = (bb) sVar.H(5);
        bbVar.z(sVar);
        r rVar = (r) bbVar;
        long epochMilli = bVar.g().toEpochMilli();
        if (!rVar.f15117b.G()) {
            rVar.x();
        }
        s sVar2 = (s) rVar.f15117b;
        sVar2.f23225b |= 1024;
        sVar2.f23236m = epochMilli;
        s sVarI = (s) rVar.v();
        try {
            sVarI = i(sVarI, bVar);
            g gVar = this.f4275e;
            try {
                try {
                    NativeSqliteDiskCacheImpl.nativeSqliteDiskCacheInsertOrUpdateTile(((NativeSqliteDiskCacheImpl) gVar.f4227c).f4213b, sVarI.m(), bArr);
                    gVar.k();
                } catch (com.google.android.apps.gmm.jni.util.c e7) {
                    throw new d(e7);
                }
            } catch (d e8) {
                gVar.j(e8);
                throw e8;
            }
        } catch (IOException unused) {
            com.google.android.libraries.navigation.internal.ye.h hVar = (com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(1219);
            com.google.android.libraries.navigation.internal.dv.o oVar = sVarI.f23226c;
            if (oVar == null) {
                oVar = com.google.android.libraries.navigation.internal.dv.o.f23203a;
            }
            com.google.android.libraries.navigation.internal.adc.d dVar = oVar.f23209f;
            if (dVar == null) {
                dVar = com.google.android.libraries.navigation.internal.adc.d.f14936a;
            }
            hVar.x("Tile insert failed: coords= %s , tileType= %s :", dVar, this.f4272b.name());
        }
    }

    @Override // com.google.android.libraries.navigation.internal.qe.g
    public final void t() {
    }
}
