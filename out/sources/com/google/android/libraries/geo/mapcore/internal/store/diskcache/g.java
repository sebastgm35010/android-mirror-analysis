package com.google.android.libraries.geo.mapcore.internal.store.diskcache;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.tracing.Trace;
import com.google.android.libraries.geo.mapcore.api.model.ba;
import com.google.android.libraries.navigation.internal.acg.an;
import com.google.android.libraries.navigation.internal.adh.ar;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cc;
import com.google.android.libraries.navigation.internal.dv.q;
import com.google.android.libraries.navigation.internal.dv.s;
import com.google.android.libraries.navigation.internal.qd.bu;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.io.File;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final long f4224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final long f4225b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f4226f = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.geo.mapcore.internal.store.diskcache.g");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f4227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.kc.b f4228d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final File f4230g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final bl f4231h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f4232i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ba f4233j;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final bu f4237n;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4229e = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f4234k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f4235l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f4236m = 0;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f4224a = timeUnit.toMillis(30L);
        f4225b = timeUnit.toMillis(1L);
    }

    public g(b bVar, File file, com.google.android.libraries.navigation.internal.kc.b bVar2, bl blVar, com.google.android.libraries.navigation.internal.mb.b bVar3, bu buVar, ba baVar) {
        this.f4227c = bVar;
        this.f4230g = file;
        this.f4228d = bVar2;
        this.f4231h = blVar;
        this.f4232i = bVar3;
        this.f4237n = buVar;
        this.f4233j = baVar;
        NativeSqliteDiskCacheImpl.nativeSqliteDiskCacheSetStyleTablePriorityBoostMillis(((NativeSqliteDiskCacheImpl) bVar).f4213b, buVar.g());
    }

    public static g o(File file, File file2, com.google.android.libraries.navigation.internal.kc.b bVar, bl blVar, com.google.android.libraries.navigation.internal.mb.b bVar2, bu buVar, ba baVar) throws d {
        if ((!file.exists() && !file.mkdirs()) || (!file2.exists() && !file2.mkdirs())) {
            ((com.google.android.libraries.navigation.internal.kb.i) bVar.a(com.google.android.libraries.navigation.internal.kd.k.f27505j)).a();
            if (file.getParentFile() == null || file.getParentFile().getFreeSpace() > PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
                ((com.google.android.libraries.navigation.internal.kb.j) bVar.a(com.google.android.libraries.navigation.internal.kd.k.f27506k)).b(7946);
            } else {
                ((com.google.android.libraries.navigation.internal.kb.j) bVar.a(com.google.android.libraries.navigation.internal.kd.k.f27506k)).b(7949);
            }
            throw new d();
        }
        file.getPath();
        file2.getPath();
        try {
            int i7 = com.google.android.libraries.navigation.internal.dv.a.f23158c;
            try {
                String string = file.toString();
                String string2 = file2.toString();
                int i8 = i7 - 1;
                if (i7 == 0) {
                    throw null;
                }
                g gVar = new g(new NativeSqliteDiskCacheImpl(NativeSqliteDiskCacheImpl.nativeOpenOrCreateSqliteDiskCache(string, string2, i8)), file, bVar, blVar, bVar2, buVar, baVar);
                ((com.google.android.libraries.navigation.internal.kb.j) bVar.a(com.google.android.libraries.navigation.internal.kd.k.f27506k)).b(0);
                return gVar;
            } catch (com.google.android.apps.gmm.jni.util.c e7) {
                throw new d(e7);
            }
        } catch (d e8) {
            ((com.google.android.libraries.navigation.internal.kb.i) bVar.a(com.google.android.libraries.navigation.internal.kd.k.f27505j)).a();
            ((com.google.android.libraries.navigation.internal.kb.j) bVar.a(com.google.android.libraries.navigation.internal.kd.k.f27506k)).b(e8.f4217a);
            throw e8;
        }
    }

    private static void p(com.google.android.libraries.navigation.internal.kb.i iVar, int i7) {
        for (int i8 = 0; i8 < i7; i8++) {
            iVar.a();
        }
    }

    private static void q(com.google.android.libraries.navigation.internal.kb.j jVar, an anVar, int i7) {
        for (int i8 = 0; i8 < i7; i8++) {
            jVar.b(anVar.af);
        }
    }

    private final void r() {
        com.google.android.libraries.navigation.internal.dv.c cVar;
        try {
            try {
                byte[] bArrNativeSqliteDiskCacheGetAndClearStats = NativeSqliteDiskCacheImpl.nativeSqliteDiskCacheGetAndClearStats(((NativeSqliteDiskCacheImpl) this.f4227c).f4213b);
                try {
                    bi biVarV = bi.v(com.google.android.libraries.navigation.internal.dv.c.f23160a, bArrNativeSqliteDiskCacheGetAndClearStats, 0, bArrNativeSqliteDiskCacheGetAndClearStats.length, ar.b());
                    bi.I(biVarV);
                    cVar = (com.google.android.libraries.navigation.internal.dv.c) biVarV;
                } catch (cc e7) {
                    throw new d(e7);
                }
            } catch (com.google.android.apps.gmm.jni.util.c unused) {
                ((com.google.android.libraries.navigation.internal.ye.h) NativeSqliteDiskCacheImpl.f4212a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 1154)).p("getAndClearStats result bytes were null");
                cVar = com.google.android.libraries.navigation.internal.dv.c.f23160a;
            }
            com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("SqliteDiskCache.reportDatabaseMetrics");
            try {
                p((com.google.android.libraries.navigation.internal.kb.i) this.f4228d.a(com.google.android.libraries.navigation.internal.kd.k.f27502g), cVar.f23165e);
                p((com.google.android.libraries.navigation.internal.kb.i) this.f4228d.a(com.google.android.libraries.navigation.internal.kd.k.f27503h), cVar.f23166f);
                p((com.google.android.libraries.navigation.internal.kb.i) this.f4228d.a(com.google.android.libraries.navigation.internal.kd.k.f27504i), cVar.f23164d);
                if ((cVar.f23162b & 64) != 0) {
                    ((com.google.android.libraries.navigation.internal.kb.k) this.f4228d.a(com.google.android.libraries.navigation.internal.kd.k.f27515t)).a(cVar.f23167g);
                }
                if ((cVar.f23162b & 128) != 0) {
                    ((com.google.android.libraries.navigation.internal.kb.k) this.f4228d.a(com.google.android.libraries.navigation.internal.kd.k.f27516u)).a(cVar.f23168h);
                }
                if ((cVar.f23162b & 256) != 0) {
                    ((com.google.android.libraries.navigation.internal.kb.k) this.f4228d.a(com.google.android.libraries.navigation.internal.kd.k.f27517v)).a(cVar.f23169i);
                }
                for (com.google.android.libraries.navigation.internal.dv.e eVar : cVar.f23163c) {
                    an anVarB = an.b(this.f4233j.h(eVar.f23172b).f12596c);
                    if (anVarB == null) {
                        anVarB = an.UNKNOWN;
                    }
                    if (anVarB != an.UNKNOWN) {
                        q((com.google.android.libraries.navigation.internal.kb.j) this.f4228d.a(com.google.android.libraries.navigation.internal.kd.k.f27499d), anVarB, eVar.f23175e);
                        q((com.google.android.libraries.navigation.internal.kb.j) this.f4228d.a(com.google.android.libraries.navigation.internal.kd.k.f27500e), anVarB, eVar.f23176f);
                        q((com.google.android.libraries.navigation.internal.kb.j) this.f4228d.a(com.google.android.libraries.navigation.internal.kd.k.f27496a), anVarB, eVar.f23173c);
                        q((com.google.android.libraries.navigation.internal.kb.j) this.f4228d.a(com.google.android.libraries.navigation.internal.kd.k.f27498c), anVarB, eVar.f23174d);
                    } else {
                        ((com.google.android.libraries.navigation.internal.ye.h) f4226f.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(1162)).s("Disk cache reported stats for an unknown pipe name '%s'", eVar.f23172b);
                    }
                }
                if (dVarB != null) {
                    Trace.endSection();
                }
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
        } catch (d unused2) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1161)).p("Error getting disk cache statistics:");
        }
    }

    public final long a() {
        try {
            return this.f4227c.a();
        } catch (d e7) {
            j(e7);
            ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) f4226f.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(e7)).F((char) 1155)).p("Failed to get database size %s");
            return 0L;
        }
    }

    public final com.google.android.libraries.navigation.internal.dv.g b(com.google.android.libraries.navigation.internal.dv.i iVar) throws d, cc {
        try {
            try {
                byte[] bArrNativeSqliteDiskCacheGetResource = NativeSqliteDiskCacheImpl.nativeSqliteDiskCacheGetResource(((NativeSqliteDiskCacheImpl) this.f4227c).f4213b, iVar.m());
                if (bArrNativeSqliteDiskCacheGetResource == null) {
                    return null;
                }
                bi biVarV = bi.v(com.google.android.libraries.navigation.internal.dv.g.f23178a, bArrNativeSqliteDiskCacheGetResource, 0, bArrNativeSqliteDiskCacheGetResource.length, ar.b());
                bi.I(biVarV);
                return (com.google.android.libraries.navigation.internal.dv.g) biVarV;
            } catch (com.google.android.apps.gmm.jni.util.c e7) {
                throw new d(e7);
            }
        } catch (d e8) {
            j(e8);
            throw e8;
        }
    }

    public final q c(com.google.android.libraries.navigation.internal.dv.o oVar) throws d, cc {
        try {
            try {
                byte[] bArrNativeSqliteDiskCacheGetTile = NativeSqliteDiskCacheImpl.nativeSqliteDiskCacheGetTile(((NativeSqliteDiskCacheImpl) this.f4227c).f4213b, oVar.m());
                if (bArrNativeSqliteDiskCacheGetTile == null) {
                    return null;
                }
                bi biVarV = bi.v(q.f23217a, bArrNativeSqliteDiskCacheGetTile, 0, bArrNativeSqliteDiskCacheGetTile.length, ar.b());
                bi.I(biVarV);
                return (q) biVarV;
            } catch (com.google.android.apps.gmm.jni.util.c e7) {
                throw new d(e7);
            }
        } catch (d e8) {
            j(e8);
            throw e8;
        }
    }

    public final s d(com.google.android.libraries.navigation.internal.dv.o oVar) throws d, cc {
        try {
            try {
                byte[] bArrNativeSqliteDiskCacheGetTileMetadata = NativeSqliteDiskCacheImpl.nativeSqliteDiskCacheGetTileMetadata(((NativeSqliteDiskCacheImpl) this.f4227c).f4213b, oVar.m());
                if (bArrNativeSqliteDiskCacheGetTileMetadata == null) {
                    return null;
                }
                bi biVarV = bi.v(s.f23223a, bArrNativeSqliteDiskCacheGetTileMetadata, 0, bArrNativeSqliteDiskCacheGetTileMetadata.length, ar.b());
                bi.I(biVarV);
                return (s) biVarV;
            } catch (com.google.android.apps.gmm.jni.util.c e7) {
                throw new d(e7);
            }
        } catch (d e8) {
            j(e8);
            throw e8;
        }
    }

    public final void e(com.google.android.libraries.navigation.internal.dv.i iVar) throws d {
        try {
            try {
                NativeSqliteDiskCacheImpl.nativeSqliteDiskCacheDeleteResource(((NativeSqliteDiskCacheImpl) this.f4227c).f4213b, iVar.m());
            } catch (com.google.android.apps.gmm.jni.util.c e7) {
                throw new d(e7);
            }
        } catch (d e8) {
            j(e8);
            throw e8;
        }
    }

    public final void f(com.google.android.libraries.navigation.internal.dv.o oVar) throws d {
        try {
            try {
                NativeSqliteDiskCacheImpl.nativeSqliteDiskCacheDeleteTile(((NativeSqliteDiskCacheImpl) this.f4227c).f4213b, oVar.m());
            } catch (com.google.android.apps.gmm.jni.util.c e7) {
                throw new d(e7);
            }
        } catch (d e8) {
            j(e8);
            throw e8;
        }
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00ff A[Catch: all -> 0x0116, TryCatch #3 {all -> 0x0116, blocks: (B:58:0x00f7, B:60:0x00ff, B:63:0x0118), top: B:77:0x00f7 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x011b  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:? A[RETURN, SYNTHETIC] */
    final void g(long j7, final long j8) {
        boolean z6;
        boolean z7;
        final long jA;
        long jC;
        long jC2 = this.f4232i.c();
        double d7 = j8;
        double dB = this.f4237n.b() * d7;
        double dC = d7 * this.f4237n.c();
        long j9 = (long) dB;
        if (j7 <= j9) {
            z6 = false;
        } else {
            long jMax = (long) dC;
            long j10 = j7 - j9;
            z6 = j10 > PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
            long jB = com.google.android.libraries.navigation.internal.za.k.b(j10, 0L, PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
            if (z6) {
                jMax = Math.max(jMax, j7 - 1048576);
            }
            com.google.android.libraries.navigation.internal.kb.l lVarA = ((com.google.android.libraries.navigation.internal.kb.m) this.f4228d.a(com.google.android.libraries.navigation.internal.kd.k.f27507l)).a();
            try {
                try {
                    com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("SqliteDiskCache.trimAndVacuumDatabase");
                    try {
                        b bVar = this.f4227c;
                        try {
                            NativeSqliteDiskCacheImpl.nativeSqliteDiskCacheTrimToSize(((NativeSqliteDiskCacheImpl) bVar).f4213b, jMax);
                            NativeSqliteDiskCacheImpl.nativeSqliteDiskCacheFlushWrites(((NativeSqliteDiskCacheImpl) bVar).f4213b);
                            if (jB > 0) {
                                com.google.android.libraries.navigation.internal.kb.l lVarA2 = ((com.google.android.libraries.navigation.internal.kb.m) this.f4228d.a(com.google.android.libraries.navigation.internal.kd.k.f27518w)).a();
                                try {
                                    NativeSqliteDiskCacheImpl.nativeSqliteDiskCacheIncrementalVacuum(((NativeSqliteDiskCacheImpl) this.f4227c).f4213b, jB);
                                    lVarA2.a();
                                } catch (com.google.android.apps.gmm.jni.util.c e7) {
                                    throw new d(e7);
                                }
                            }
                            r();
                            if (dVarB != null) {
                                Trace.endSection();
                            }
                            lVarA.a();
                        } catch (com.google.android.apps.gmm.jni.util.c e8) {
                            throw new d(e8);
                        }
                    } catch (Throwable th) {
                        if (dVarB == null) {
                            throw th;
                        }
                        try {
                            Trace.endSection();
                            throw th;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                            throw th;
                        }
                    }
                } catch (d e9) {
                    j(e9);
                    ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(1164)).p("Failed to compact database:");
                    lVarA.a();
                    z6 = false;
                }
            } catch (Throwable th3) {
                lVarA.a();
                throw th3;
            }
        }
        boolean z8 = !z6;
        if (!z8) {
            try {
                jA = this.f4227c.a();
                z7 = z8;
            } catch (d e10) {
                j(e10);
                ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) f4226f.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(e10)).F((char) 1159)).p("Failed to get database size %s");
                z7 = true;
                jA = 0;
            }
            jC = this.f4232i.c();
            synchronized (this) {
                try {
                    this.f4236m += jC - jC2;
                    if (z7) {
                        this.f4229e = false;
                        ((com.google.android.libraries.navigation.internal.kb.k) this.f4228d.a(com.google.android.libraries.navigation.internal.kd.k.f27508m)).a(this.f4236m);
                        this.f4236m = 0L;
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            if (z7) {
            }
            com.google.android.libraries.navigation.internal.io.n.a(this.f4231h.schedule(new Runnable() { // from class: com.google.android.libraries.geo.mapcore.internal.store.diskcache.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f4218a.g(jA, j8);
                }
            }, f4225b, TimeUnit.MILLISECONDS), this.f4231h);
        }
        z7 = z8;
        jA = 0;
        jC = this.f4232i.c();
        synchronized (this) {
            this.f4236m += jC - jC2;
            if (z7) {
                this.f4229e = false;
                ((com.google.android.libraries.navigation.internal.kb.k) this.f4228d.a(com.google.android.libraries.navigation.internal.kd.k.f27508m)).a(this.f4236m);
                this.f4236m = 0L;
            }
            if (z7) {
                com.google.android.libraries.navigation.internal.io.n.a(this.f4231h.schedule(new Runnable() { // from class: com.google.android.libraries.geo.mapcore.internal.store.diskcache.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f4218a.g(jA, j8);
                    }
                }, f4225b, TimeUnit.MILLISECONDS), this.f4231h);
            }
        }
    }

    public final void h(s sVar) throws d {
        try {
            try {
                NativeSqliteDiskCacheImpl.nativeSqliteDiskCacheInsertOrUpdateEmptyTile(((NativeSqliteDiskCacheImpl) this.f4227c).f4213b, sVar.m());
            } catch (com.google.android.apps.gmm.jni.util.c e7) {
                throw new d(e7);
            }
        } catch (d e8) {
            j(e8);
            throw e8;
        }
    }

    public final void i(com.google.android.libraries.navigation.internal.dv.k kVar, byte[] bArr) throws d {
        com.google.android.libraries.navigation.internal.kb.l lVarA = ((com.google.android.libraries.navigation.internal.kb.m) this.f4228d.a(com.google.android.libraries.navigation.internal.kd.k.f27514s)).a();
        try {
            try {
                NativeSqliteDiskCacheImpl.nativeSqliteDiskCacheInsertOrUpdateResource(((NativeSqliteDiskCacheImpl) this.f4227c).f4213b, kVar.m(), bArr);
                k();
                lVarA.a();
            } catch (com.google.android.apps.gmm.jni.util.c e7) {
                throw new d(e7);
            }
        } catch (d e8) {
            j(e8);
            throw e8;
        }
    }

    public final void j(d dVar) {
        r();
        Throwable cause = dVar.getCause();
        if (cause instanceof com.google.android.apps.gmm.jni.util.c) {
            com.google.android.apps.gmm.jni.util.c cVar = (com.google.android.apps.gmm.jni.util.c) cause;
            if (!com.google.android.libraries.navigation.internal.ade.a.INVALID_ARGUMENT.equals(cVar.f2423a)) {
                if (!com.google.android.libraries.navigation.internal.ade.a.INTERNAL.equals(cVar.f2423a)) {
                    return;
                }
            }
            ((com.google.android.libraries.navigation.internal.ye.h) ((com.google.android.libraries.navigation.internal.ye.h) f4226f.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).g(cVar)).F((char) 1160)).o();
        }
    }

    final synchronized void k() {
        try {
            if (this.f4234k && !this.f4229e && this.f4232i.c() - this.f4235l >= f4224a) {
                this.f4235l = this.f4232i.c();
                final long jA = a();
                double freeSpace = (this.f4230g.getFreeSpace() + jA) * this.f4237n.a();
                long jE = this.f4237n.e();
                long jMin = (long) freeSpace;
                if (jE > 0) {
                    jMin = Math.min(jE, jMin);
                }
                if (jA >= jMin) {
                    this.f4229e = true;
                    this.f4235l = this.f4232i.c();
                    this.f4236m = 0L;
                    final long j7 = jMin;
                    this.f4231h.execute(new Runnable() { // from class: com.google.android.libraries.geo.mapcore.internal.store.diskcache.f
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f4221a.g(jA, j7);
                        }
                    });
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void l() {
        this.f4234k = true;
    }

    public final void m(int i7) throws d {
        try {
            try {
                NativeSqliteDiskCacheImpl.nativeSqliteDiskCacheSetServerDataVersion(((NativeSqliteDiskCacheImpl) this.f4227c).f4213b, i7);
            } catch (com.google.android.apps.gmm.jni.util.c e7) {
                throw new d(e7);
            }
        } catch (d e8) {
            j(e8);
            throw e8;
        }
    }

    public final boolean n(com.google.android.libraries.navigation.internal.dv.i iVar) throws d {
        try {
            try {
                return NativeSqliteDiskCacheImpl.nativeSqliteDiskCacheHasResource(((NativeSqliteDiskCacheImpl) this.f4227c).f4213b, iVar.m());
            } catch (com.google.android.apps.gmm.jni.util.c e7) {
                throw new d(e7);
            }
        } catch (d e8) {
            j(e8);
            throw e8;
        }
    }
}
