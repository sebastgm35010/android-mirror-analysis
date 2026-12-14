package com.google.android.libraries.geo.mapcore.internal.store.diskcache;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Environment;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.tracing.Trace;
import com.google.android.libraries.geo.mapcore.api.model.aw;
import com.google.android.libraries.geo.mapcore.api.model.ba;
import com.google.android.libraries.navigation.internal.aef.ls;
import com.google.android.libraries.navigation.internal.ps.ca;
import com.google.android.libraries.navigation.internal.qd.bt;
import com.google.android.libraries.navigation.internal.qd.bu;
import com.google.android.libraries.navigation.internal.ze.bl;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class k implements com.google.android.libraries.navigation.internal.qe.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String[] f4243a = {"map_cache.db", "map_cache.db-shm", "map_cache.db-wal"};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final long f4244h = TimeUnit.DAYS.toMillis(10);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f4245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.hp.i f4246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.qj.a f4247d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f4248e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ba f4251i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f4252j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final bl f4253k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final c f4254l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ne.a f4255m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private g f4256n;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final bu f4260r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final bt f4261s;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f4249f = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f4257o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f4258p = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f4259q = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected File f4250g = null;

    public k(Context context, com.google.android.libraries.navigation.internal.hp.i iVar, bu buVar, ba baVar, com.google.android.libraries.navigation.internal.mb.b bVar, com.google.android.libraries.navigation.internal.qj.a aVar, com.google.android.libraries.navigation.internal.aei.a aVar2, bl blVar, c cVar, com.google.android.libraries.navigation.internal.ne.a aVar3, bt btVar) {
        this.f4245b = context;
        this.f4246c = iVar;
        this.f4260r = buVar;
        this.f4251i = baVar;
        this.f4252j = bVar;
        this.f4247d = aVar;
        this.f4248e = aVar2;
        this.f4253k = blVar;
        this.f4254l = cVar;
        this.f4255m = aVar3;
        this.f4261s = btVar;
    }

    public static void j(File file, boolean z6) {
        File[] fileArrListFiles;
        if (file.exists() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isFile()) {
                    file2.delete();
                }
            }
            if (z6) {
                file.delete();
            }
        }
    }

    private final synchronized long m() {
        long length;
        try {
            long j7 = this.f4258p;
            if (j7 >= 0) {
                return j7;
            }
            long jN = n();
            File file = new File(g(), f4243a[0]);
            if (file.exists()) {
                length = file.length() + jN;
                this.f4258p = length;
            } else {
                this.f4258p = jN;
                length = jN;
            }
            if (jN >= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) {
                if (length < this.f4260r.f()) {
                    ((com.google.android.libraries.navigation.internal.kb.j) ((com.google.android.libraries.navigation.internal.kc.b) this.f4248e.a()).a(com.google.android.libraries.navigation.internal.kd.k.f27520y)).b(com.google.android.libraries.navigation.internal.kd.g.a(2));
                } else {
                    ((com.google.android.libraries.navigation.internal.kb.j) ((com.google.android.libraries.navigation.internal.kc.b) this.f4248e.a()).a(com.google.android.libraries.navigation.internal.kd.k.f27520y)).b(com.google.android.libraries.navigation.internal.kd.g.a(3));
                }
            }
            return this.f4258p;
        } catch (Throwable th) {
            throw th;
        }
    }

    @SuppressLint({"UsableSpace"})
    private final synchronized long n() {
        try {
            long j7 = this.f4259q;
            long usableSpace = 0;
            if (j7 >= 0) {
                return j7;
            }
            File fileG = g();
            while (fileG != null && !fileG.exists()) {
                fileG = fileG.getParentFile();
            }
            if (fileG != null) {
                usableSpace = fileG.getUsableSpace();
                this.f4259q = usableSpace;
            } else {
                this.f4259q = 0L;
            }
            if (usableSpace < PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) {
                ((com.google.android.libraries.navigation.internal.kb.j) ((com.google.android.libraries.navigation.internal.kc.b) this.f4248e.a()).a(com.google.android.libraries.navigation.internal.kd.k.f27520y)).b(com.google.android.libraries.navigation.internal.kd.g.a(1));
            }
            return this.f4259q;
        } catch (Throwable th) {
            throw th;
        }
    }

    private final synchronized void o(g gVar) throws d {
        try {
            try {
                int iNativeSqliteDiskCacheGetServerDataVersion = NativeSqliteDiskCacheImpl.nativeSqliteDiskCacheGetServerDataVersion(((NativeSqliteDiskCacheImpl) gVar.f4227c).f4213b);
                int iD = this.f4260r.d();
                if (iD != 0) {
                    if (iNativeSqliteDiskCacheGetServerDataVersion == 0) {
                        try {
                            gVar.m(iD);
                            return;
                        } catch (IOException unused) {
                            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(1176)).q("Failed to set server data version to %d :", iD);
                            return;
                        }
                    } else if (iD != iNativeSqliteDiskCacheGetServerDataVersion) {
                        ((com.google.android.libraries.navigation.internal.kb.j) ((com.google.android.libraries.navigation.internal.kc.b) this.f4248e.a()).a(com.google.android.libraries.navigation.internal.kd.k.f27511p)).b(com.google.android.libraries.navigation.internal.kd.j.a(3));
                        try {
                            try {
                                NativeSqliteDiskCacheImpl.nativeSqliteDiskCacheClear(((NativeSqliteDiskCacheImpl) gVar.f4227c).f4213b);
                                gVar.m(iD);
                                return;
                            } catch (com.google.android.apps.gmm.jni.util.c e7) {
                                throw new d(e7);
                            }
                        } catch (d e8) {
                            gVar.j(e8);
                            throw e8;
                        }
                    }
                    throw th;
                }
            } catch (com.google.android.apps.gmm.jni.util.c e9) {
                throw new d(e9);
            }
        } catch (d e10) {
            try {
                gVar.j(e10);
                throw e10;
            } catch (d e11) {
                ((com.google.android.libraries.navigation.internal.kb.i) ((com.google.android.libraries.navigation.internal.kc.b) this.f4248e.a()).a(com.google.android.libraries.navigation.internal.kd.k.f27505j)).a();
                throw e11;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.qe.a
    public final synchronized com.google.android.libraries.navigation.internal.qe.b a(com.google.android.libraries.navigation.internal.mb.b bVar) {
        g gVarE = e();
        if (gVarE == null) {
            return null;
        }
        return new l(gVarE, bVar);
    }

    @Override // com.google.android.libraries.navigation.internal.qe.a
    public final synchronized com.google.android.libraries.navigation.internal.qe.c b(com.google.android.libraries.navigation.internal.mb.b bVar, ls lsVar) {
        g gVarE = e();
        if (gVarE == null) {
            return null;
        }
        return new n(gVarE, bVar, lsVar);
    }

    @Override // com.google.android.libraries.navigation.internal.qe.a
    public final synchronized com.google.android.libraries.navigation.internal.qe.d c(aw awVar, ca caVar, com.google.android.libraries.navigation.internal.qe.e eVar) {
        if (m() < this.f4260r.f()) {
            return null;
        }
        g gVarE = e();
        if (gVarE == null) {
            return null;
        }
        return new o(this.f4251i, gVarE, awVar, caVar, eVar, this.f4255m, this.f4261s, this.f4252j, (com.google.android.libraries.navigation.internal.kc.b) this.f4248e.a());
    }

    @Override // com.google.android.libraries.navigation.internal.qe.a
    public final synchronized void d() {
        g gVar = this.f4256n;
        if (gVar != null) {
            try {
                try {
                    NativeSqliteDiskCacheImpl.nativeSqliteDiskCacheClearTiles(((NativeSqliteDiskCacheImpl) gVar.f4227c).f4213b);
                } catch (com.google.android.apps.gmm.jni.util.c e7) {
                    throw new d(e7);
                }
            } catch (d e8) {
                try {
                    gVar.j(e8);
                    throw e8;
                } catch (d unused) {
                    ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1182)).p("Failed to clear database:");
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0113 A[Catch: all -> 0x0027, TRY_LEAVE, TryCatch #2 {, blocks: (B:3:0x0001, B:5:0x001d, B:11:0x002a, B:13:0x002e, B:15:0x0044, B:17:0x004a, B:18:0x0061, B:19:0x0064, B:21:0x0068, B:22:0x006f, B:24:0x0079, B:26:0x007f, B:38:0x00df, B:42:0x00e6, B:45:0x010a, B:44:0x00ea, B:47:0x0113, B:48:0x0116, B:50:0x0142, B:51:0x014a, B:53:0x0152, B:55:0x016e, B:56:0x0177, B:57:0x017e, B:59:0x0182, B:29:0x00a2, B:33:0x00a9, B:35:0x00b6, B:37:0x00cf, B:60:0x018c), top: B:69:0x0001, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0142 A[Catch: all -> 0x0027, IOException -> 0x0152, TryCatch #3 {IOException -> 0x0152, blocks: (B:48:0x0116, B:50:0x0142, B:51:0x014a), top: B:71:0x0116, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x014a A[Catch: all -> 0x0027, IOException -> 0x0152, TRY_LEAVE, TryCatch #3 {IOException -> 0x0152, blocks: (B:48:0x0116, B:50:0x0142, B:51:0x014a), top: B:71:0x0116, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0182 A[Catch: all -> 0x0027, TryCatch #2 {, blocks: (B:3:0x0001, B:5:0x001d, B:11:0x002a, B:13:0x002e, B:15:0x0044, B:17:0x004a, B:18:0x0061, B:19:0x0064, B:21:0x0068, B:22:0x006f, B:24:0x0079, B:26:0x007f, B:38:0x00df, B:42:0x00e6, B:45:0x010a, B:44:0x00ea, B:47:0x0113, B:48:0x0116, B:50:0x0142, B:51:0x014a, B:53:0x0152, B:55:0x016e, B:56:0x0177, B:57:0x017e, B:59:0x0182, B:29:0x00a2, B:33:0x00a9, B:35:0x00b6, B:37:0x00cf, B:60:0x018c), top: B:69:0x0001, inners: #0, #1, #3, #4 }] */
    final synchronized g e() {
        boolean z6;
        g gVar;
        final g gVar2;
        com.google.android.libraries.navigation.internal.kb.j jVar = (com.google.android.libraries.navigation.internal.kb.j) ((com.google.android.libraries.navigation.internal.kc.b) this.f4248e.a()).a(com.google.android.libraries.navigation.internal.kd.k.f27521z);
        if (n() < PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) {
            jVar.b(com.google.android.libraries.navigation.internal.kd.i.a(2));
            return null;
        }
        if (!this.f4249f) {
            this.f4249f = true;
            File file = new File(this.f4245b.getCacheDir(), "map_cache.canary");
            if (!file.exists()) {
                if (k()) {
                    ((com.google.android.libraries.navigation.internal.kb.j) ((com.google.android.libraries.navigation.internal.kc.b) this.f4248e.a()).a(com.google.android.libraries.navigation.internal.kd.k.f27511p)).b(com.google.android.libraries.navigation.internal.kd.j.a(2));
                }
                h();
                try {
                    file.createNewFile();
                } catch (IOException unused) {
                    ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1171)).p("Failed to create database canary file");
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis > 0) {
                file.setLastModified(jCurrentTimeMillis);
            }
            boolean z7 = false;
            try {
                this.f4256n = g.o(g(), this.f4246c.b(), (com.google.android.libraries.navigation.internal.kc.b) this.f4248e.a(), this.f4253k, this.f4252j, this.f4260r, this.f4251i);
            } catch (d e7) {
                int i7 = e7.f4217a;
                if (i7 == 5 || i7 == 6) {
                    ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1170)).p("Failed to open database; the database is locked.");
                    jVar.b(com.google.android.libraries.navigation.internal.kd.i.a(3));
                } else {
                    ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1169)).p("Failed to open database; the database will be deleted and recreated:");
                    if (k()) {
                        ((com.google.android.libraries.navigation.internal.kb.j) ((com.google.android.libraries.navigation.internal.kc.b) this.f4248e.a()).a(com.google.android.libraries.navigation.internal.kd.k.f27511p)).b(com.google.android.libraries.navigation.internal.kd.j.a(1));
                    }
                    z6 = true;
                }
                gVar = this.f4256n;
                if (gVar != null) {
                    try {
                        o(gVar);
                    } catch (IOException unused2) {
                        ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1168)).p("Failed server data version check");
                        ((com.google.android.libraries.navigation.internal.kb.j) ((com.google.android.libraries.navigation.internal.kc.b) this.f4248e.a()).a(com.google.android.libraries.navigation.internal.kd.k.f27511p)).b(com.google.android.libraries.navigation.internal.kd.j.a(4));
                        z7 = true;
                        z6 = true;
                    }
                    jVar.b(com.google.android.libraries.navigation.internal.kd.i.a(1));
                }
                if (z6) {
                    h();
                    try {
                        g gVarO = g.o(g(), this.f4246c.b(), (com.google.android.libraries.navigation.internal.kc.b) this.f4248e.a(), this.f4253k, this.f4252j, this.f4260r, this.f4251i);
                        this.f4256n = gVarO;
                        gVarO.m(this.f4260r.d());
                        if (z7) {
                            jVar.b(com.google.android.libraries.navigation.internal.kd.i.a(6));
                        } else {
                            jVar.b(com.google.android.libraries.navigation.internal.kd.i.a(4));
                        }
                    } catch (IOException unused3) {
                        ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1167)).p("Failed to recreate database:");
                        ((com.google.android.libraries.navigation.internal.kb.i) ((com.google.android.libraries.navigation.internal.kc.b) this.f4248e.a()).a(com.google.android.libraries.navigation.internal.kd.k.f27512q)).a();
                        if (z7) {
                            jVar.b(com.google.android.libraries.navigation.internal.kd.i.a(7));
                        } else {
                            jVar.b(com.google.android.libraries.navigation.internal.kd.i.a(5));
                        }
                    }
                }
                gVar2 = this.f4256n;
                if (gVar2 != null) {
                    this.f4247d.a(new Runnable() { // from class: com.google.android.libraries.geo.mapcore.internal.store.diskcache.h
                        @Override // java.lang.Runnable
                        public final void run() {
                            k kVar = this.f4238a;
                            g gVar3 = gVar2;
                            ((com.google.android.libraries.navigation.internal.kb.k) ((com.google.android.libraries.navigation.internal.kc.b) kVar.f4248e.a()).a(com.google.android.libraries.navigation.internal.kd.k.f27513r)).a(gVar3.a());
                            kVar.i(gVar3);
                            for (File file2 : kVar.l()) {
                                if (!file2.equals(kVar.g()) && file2.exists()) {
                                    String[] strArr = k.f4243a;
                                    for (int i8 = 0; i8 < 3; i8++) {
                                        com.google.android.libraries.navigation.internal.hp.f.d(new File(file2, strArr[i8]));
                                    }
                                }
                            }
                        }
                    });
                }
                return this.f4256n;
            }
            z6 = false;
            gVar = this.f4256n;
            if (gVar != null && !z6) {
                o(gVar);
                jVar.b(com.google.android.libraries.navigation.internal.kd.i.a(1));
            }
            if (z6) {
                h();
                g gVarO2 = g.o(g(), this.f4246c.b(), (com.google.android.libraries.navigation.internal.kc.b) this.f4248e.a(), this.f4253k, this.f4252j, this.f4260r, this.f4251i);
                this.f4256n = gVarO2;
                gVarO2.m(this.f4260r.d());
                if (z7) {
                    jVar.b(com.google.android.libraries.navigation.internal.kd.i.a(6));
                } else {
                    jVar.b(com.google.android.libraries.navigation.internal.kd.i.a(4));
                }
            }
            gVar2 = this.f4256n;
            if (gVar2 != null) {
                this.f4247d.a(new Runnable() { // from class: com.google.android.libraries.geo.mapcore.internal.store.diskcache.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        k kVar = this.f4238a;
                        g gVar3 = gVar2;
                        ((com.google.android.libraries.navigation.internal.kb.k) ((com.google.android.libraries.navigation.internal.kc.b) kVar.f4248e.a()).a(com.google.android.libraries.navigation.internal.kd.k.f27513r)).a(gVar3.a());
                        kVar.i(gVar3);
                        for (File file2 : kVar.l()) {
                            if (!file2.equals(kVar.g()) && file2.exists()) {
                                String[] strArr = k.f4243a;
                                for (int i8 = 0; i8 < 3; i8++) {
                                    com.google.android.libraries.navigation.internal.hp.f.d(new File(file2, strArr[i8]));
                                }
                            }
                        }
                    }
                });
            }
        }
        return this.f4256n;
    }

    final File f(boolean z6) {
        return z6 ? com.google.android.libraries.navigation.internal.hp.i.a(this.f4245b, true, "cache") : (File) this.f4246c.f26043b.a();
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0097 A[Catch: all -> 0x003f, TryCatch #4 {, blocks: (B:3:0x0001, B:7:0x0007, B:9:0x0010, B:10:0x0012, B:12:0x001f, B:14:0x002d, B:16:0x003c, B:21:0x0049, B:20:0x0042, B:22:0x004c, B:24:0x0050, B:26:0x0053, B:29:0x0058, B:31:0x005e, B:33:0x0065, B:35:0x006b, B:45:0x0090, B:38:0x007a, B:40:0x0080, B:42:0x0086, B:44:0x0089, B:46:0x0093, B:48:0x0097, B:61:0x012f, B:65:0x0135, B:49:0x00b1, B:51:0x00bc, B:52:0x00d5, B:53:0x00d7, B:55:0x00dd, B:56:0x00f6, B:57:0x00f8, B:59:0x00fe, B:60:0x0117), top: B:80:0x0001, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00b1 A[Catch: all -> 0x003f, TryCatch #4 {, blocks: (B:3:0x0001, B:7:0x0007, B:9:0x0010, B:10:0x0012, B:12:0x001f, B:14:0x002d, B:16:0x003c, B:21:0x0049, B:20:0x0042, B:22:0x004c, B:24:0x0050, B:26:0x0053, B:29:0x0058, B:31:0x005e, B:33:0x0065, B:35:0x006b, B:45:0x0090, B:38:0x007a, B:40:0x0080, B:42:0x0086, B:44:0x0089, B:46:0x0093, B:48:0x0097, B:61:0x012f, B:65:0x0135, B:49:0x00b1, B:51:0x00bc, B:52:0x00d5, B:53:0x00d7, B:55:0x00dd, B:56:0x00f6, B:57:0x00f8, B:59:0x00fe, B:60:0x0117), top: B:80:0x0001, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00bc A[Catch: all -> 0x003f, TryCatch #4 {, blocks: (B:3:0x0001, B:7:0x0007, B:9:0x0010, B:10:0x0012, B:12:0x001f, B:14:0x002d, B:16:0x003c, B:21:0x0049, B:20:0x0042, B:22:0x004c, B:24:0x0050, B:26:0x0053, B:29:0x0058, B:31:0x005e, B:33:0x0065, B:35:0x006b, B:45:0x0090, B:38:0x007a, B:40:0x0080, B:42:0x0086, B:44:0x0089, B:46:0x0093, B:48:0x0097, B:61:0x012f, B:65:0x0135, B:49:0x00b1, B:51:0x00bc, B:52:0x00d5, B:53:0x00d7, B:55:0x00dd, B:56:0x00f6, B:57:0x00f8, B:59:0x00fe, B:60:0x0117), top: B:80:0x0001, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00d5 A[Catch: all -> 0x003f, TRY_LEAVE, TryCatch #4 {, blocks: (B:3:0x0001, B:7:0x0007, B:9:0x0010, B:10:0x0012, B:12:0x001f, B:14:0x002d, B:16:0x003c, B:21:0x0049, B:20:0x0042, B:22:0x004c, B:24:0x0050, B:26:0x0053, B:29:0x0058, B:31:0x005e, B:33:0x0065, B:35:0x006b, B:45:0x0090, B:38:0x007a, B:40:0x0080, B:42:0x0086, B:44:0x0089, B:46:0x0093, B:48:0x0097, B:61:0x012f, B:65:0x0135, B:49:0x00b1, B:51:0x00bc, B:52:0x00d5, B:53:0x00d7, B:55:0x00dd, B:56:0x00f6, B:57:0x00f8, B:59:0x00fe, B:60:0x0117), top: B:80:0x0001, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00dd A[Catch: all -> 0x003f, TRY_ENTER, TryCatch #4 {, blocks: (B:3:0x0001, B:7:0x0007, B:9:0x0010, B:10:0x0012, B:12:0x001f, B:14:0x002d, B:16:0x003c, B:21:0x0049, B:20:0x0042, B:22:0x004c, B:24:0x0050, B:26:0x0053, B:29:0x0058, B:31:0x005e, B:33:0x0065, B:35:0x006b, B:45:0x0090, B:38:0x007a, B:40:0x0080, B:42:0x0086, B:44:0x0089, B:46:0x0093, B:48:0x0097, B:61:0x012f, B:65:0x0135, B:49:0x00b1, B:51:0x00bc, B:52:0x00d5, B:53:0x00d7, B:55:0x00dd, B:56:0x00f6, B:57:0x00f8, B:59:0x00fe, B:60:0x0117), top: B:80:0x0001, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00f6 A[Catch: all -> 0x003f, TRY_LEAVE, TryCatch #4 {, blocks: (B:3:0x0001, B:7:0x0007, B:9:0x0010, B:10:0x0012, B:12:0x001f, B:14:0x002d, B:16:0x003c, B:21:0x0049, B:20:0x0042, B:22:0x004c, B:24:0x0050, B:26:0x0053, B:29:0x0058, B:31:0x005e, B:33:0x0065, B:35:0x006b, B:45:0x0090, B:38:0x007a, B:40:0x0080, B:42:0x0086, B:44:0x0089, B:46:0x0093, B:48:0x0097, B:61:0x012f, B:65:0x0135, B:49:0x00b1, B:51:0x00bc, B:52:0x00d5, B:53:0x00d7, B:55:0x00dd, B:56:0x00f6, B:57:0x00f8, B:59:0x00fe, B:60:0x0117), top: B:80:0x0001, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00fe A[Catch: all -> 0x003f, TRY_ENTER, TryCatch #4 {, blocks: (B:3:0x0001, B:7:0x0007, B:9:0x0010, B:10:0x0012, B:12:0x001f, B:14:0x002d, B:16:0x003c, B:21:0x0049, B:20:0x0042, B:22:0x004c, B:24:0x0050, B:26:0x0053, B:29:0x0058, B:31:0x005e, B:33:0x0065, B:35:0x006b, B:45:0x0090, B:38:0x007a, B:40:0x0080, B:42:0x0086, B:44:0x0089, B:46:0x0093, B:48:0x0097, B:61:0x012f, B:65:0x0135, B:49:0x00b1, B:51:0x00bc, B:52:0x00d5, B:53:0x00d7, B:55:0x00dd, B:56:0x00f6, B:57:0x00f8, B:59:0x00fe, B:60:0x0117), top: B:80:0x0001, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0117 A[Catch: all -> 0x003f, TryCatch #4 {, blocks: (B:3:0x0001, B:7:0x0007, B:9:0x0010, B:10:0x0012, B:12:0x001f, B:14:0x002d, B:16:0x003c, B:21:0x0049, B:20:0x0042, B:22:0x004c, B:24:0x0050, B:26:0x0053, B:29:0x0058, B:31:0x005e, B:33:0x0065, B:35:0x006b, B:45:0x0090, B:38:0x007a, B:40:0x0080, B:42:0x0086, B:44:0x0089, B:46:0x0093, B:48:0x0097, B:61:0x012f, B:65:0x0135, B:49:0x00b1, B:51:0x00bc, B:52:0x00d5, B:53:0x00d7, B:55:0x00dd, B:56:0x00f6, B:57:0x00f8, B:59:0x00fe, B:60:0x0117), top: B:80:0x0001, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0133 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:65:0x0135 A[Catch: all -> 0x003f, TRY_ENTER, TRY_LEAVE, TryCatch #4 {, blocks: (B:3:0x0001, B:7:0x0007, B:9:0x0010, B:10:0x0012, B:12:0x001f, B:14:0x002d, B:16:0x003c, B:21:0x0049, B:20:0x0042, B:22:0x004c, B:24:0x0050, B:26:0x0053, B:29:0x0058, B:31:0x005e, B:33:0x0065, B:35:0x006b, B:45:0x0090, B:38:0x007a, B:40:0x0080, B:42:0x0086, B:44:0x0089, B:46:0x0093, B:48:0x0097, B:61:0x012f, B:65:0x0135, B:49:0x00b1, B:51:0x00bc, B:52:0x00d5, B:53:0x00d7, B:55:0x00dd, B:56:0x00f6, B:57:0x00f8, B:59:0x00fe, B:60:0x0117), top: B:80:0x0001, inners: #0, #1 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:63:0x0133, please report this as an issue */
    @SuppressLint({"UsableSpace"})
    protected final synchronized File g() {
        File file;
        File file2;
        File file3 = this.f4250g;
        if (file3 != null) {
            return file3;
        }
        File[] fileArrL = l();
        for (File file4 : fileArrL) {
            try {
                File file5 = new File(file4, "map_cache.db");
                if (file5.exists() && file5.length() > this.f4260r.f() && System.currentTimeMillis() - file5.lastModified() < f4244h) {
                    this.f4250g = file4;
                    break;
                }
            } catch (SecurityException unused) {
                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1174)).s("Unable to check sqlite cache dir %s", file4);
            }
        }
        if (this.f4250g != null) {
            file = this.f4250g;
            if (file == null) {
                ((com.google.android.libraries.navigation.internal.kb.j) ((com.google.android.libraries.navigation.internal.kc.b) this.f4248e.a()).a(com.google.android.libraries.navigation.internal.kd.k.f27519x)).b(com.google.android.libraries.navigation.internal.kd.h.a(1));
            } else if (file.equals(fileArrL[fileArrL.length - 1])) {
                ((com.google.android.libraries.navigation.internal.kb.j) ((com.google.android.libraries.navigation.internal.kc.b) this.f4248e.a()).a(com.google.android.libraries.navigation.internal.kd.k.f27519x)).b(com.google.android.libraries.navigation.internal.kd.h.a(2));
            } else if (Environment.isExternalStorageEmulated(this.f4250g)) {
                ((com.google.android.libraries.navigation.internal.kb.j) ((com.google.android.libraries.navigation.internal.kc.b) this.f4248e.a()).a(com.google.android.libraries.navigation.internal.kd.k.f27519x)).b(com.google.android.libraries.navigation.internal.kd.h.a(3));
            } else if (Environment.isExternalStorageRemovable(this.f4250g)) {
                ((com.google.android.libraries.navigation.internal.kb.j) ((com.google.android.libraries.navigation.internal.kc.b) this.f4248e.a()).a(com.google.android.libraries.navigation.internal.kd.k.f27519x)).b(com.google.android.libraries.navigation.internal.kd.h.a(4));
            } else {
                ((com.google.android.libraries.navigation.internal.kb.j) ((com.google.android.libraries.navigation.internal.kc.b) this.f4248e.a()).a(com.google.android.libraries.navigation.internal.kd.k.f27519x)).b(com.google.android.libraries.navigation.internal.kd.h.a(5));
            }
            file2 = this.f4250g;
            if (file2 != null) {
                return file2;
            }
            File file6 = fileArrL[fileArrL.length - 1];
            this.f4250g = file6;
            return file6;
        }
        for (File file7 : fileArrL) {
            File parentFile = file7;
            while (parentFile != null) {
                try {
                    if (parentFile.exists()) {
                        break;
                    }
                    parentFile = parentFile.getParentFile();
                } catch (SecurityException unused2) {
                    ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1173)).s("Unable to make sqlite cache dir %s", file7);
                }
            }
            if ((parentFile == null || !parentFile.exists() || parentFile.getUsableSpace() >= this.f4260r.f()) && (file7.exists() || file7.mkdirs())) {
                this.f4250g = file7;
                break;
            }
        }
        file = this.f4250g;
        if (file == null) {
            ((com.google.android.libraries.navigation.internal.kb.j) ((com.google.android.libraries.navigation.internal.kc.b) this.f4248e.a()).a(com.google.android.libraries.navigation.internal.kd.k.f27519x)).b(com.google.android.libraries.navigation.internal.kd.h.a(1));
        } else if (file.equals(fileArrL[fileArrL.length - 1])) {
            ((com.google.android.libraries.navigation.internal.kb.j) ((com.google.android.libraries.navigation.internal.kc.b) this.f4248e.a()).a(com.google.android.libraries.navigation.internal.kd.k.f27519x)).b(com.google.android.libraries.navigation.internal.kd.h.a(2));
        } else {
            try {
                if (Environment.isExternalStorageEmulated(this.f4250g)) {
                    ((com.google.android.libraries.navigation.internal.kb.j) ((com.google.android.libraries.navigation.internal.kc.b) this.f4248e.a()).a(com.google.android.libraries.navigation.internal.kd.k.f27519x)).b(com.google.android.libraries.navigation.internal.kd.h.a(3));
                } else {
                    try {
                        if (Environment.isExternalStorageRemovable(this.f4250g)) {
                            ((com.google.android.libraries.navigation.internal.kb.j) ((com.google.android.libraries.navigation.internal.kc.b) this.f4248e.a()).a(com.google.android.libraries.navigation.internal.kd.k.f27519x)).b(com.google.android.libraries.navigation.internal.kd.h.a(4));
                        } else {
                            ((com.google.android.libraries.navigation.internal.kb.j) ((com.google.android.libraries.navigation.internal.kc.b) this.f4248e.a()).a(com.google.android.libraries.navigation.internal.kd.k.f27519x)).b(com.google.android.libraries.navigation.internal.kd.h.a(5));
                        }
                    } catch (IllegalArgumentException unused3) {
                    }
                }
            } catch (IllegalArgumentException unused4) {
            }
        }
        file2 = this.f4250g;
        if (file2 != null) {
            return file2;
        }
        File file8 = fileArrL[fileArrL.length - 1];
        this.f4250g = file8;
        return file8;
        throw th;
    }

    final void h() {
        String[] strArr = f4243a;
        for (int i7 = 0; i7 < 3; i7++) {
            com.google.android.libraries.navigation.internal.hp.f.d(new File(g(), strArr[i7]));
        }
        com.google.android.libraries.navigation.internal.hp.f.d(new File(this.f4246c.b(), "map_cache.key"));
    }

    final void i(final g gVar) {
        com.google.android.libraries.navigation.internal.kb.l lVarA;
        try {
            try {
                long jC = this.f4252j.c();
                lVarA = ((com.google.android.libraries.navigation.internal.kb.m) gVar.f4228d.a(com.google.android.libraries.navigation.internal.kd.k.f27509n)).a();
                try {
                    com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("SqliteDiskCache.deleteExpired");
                    try {
                        try {
                            int iNativeSqliteDiskCacheDeleteExpired = NativeSqliteDiskCacheImpl.nativeSqliteDiskCacheDeleteExpired(((NativeSqliteDiskCacheImpl) gVar.f4227c).f4213b);
                            gVar.f4227c.b();
                            if (dVarB != null) {
                                Trace.endSection();
                            }
                            lVarA.a();
                            long jC2 = this.f4252j.c() - jC;
                            synchronized (this) {
                                this.f4257o += jC2;
                            }
                            if (iNativeSqliteDiskCacheDeleteExpired > 0) {
                                this.f4253k.execute(new Runnable() { // from class: com.google.android.libraries.geo.mapcore.internal.store.diskcache.j
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.f4241a.i(gVar);
                                    }
                                });
                                return;
                            }
                            synchronized (this) {
                                ((com.google.android.libraries.navigation.internal.kb.k) ((com.google.android.libraries.navigation.internal.kc.b) this.f4248e.a()).a(com.google.android.libraries.navigation.internal.kd.k.f27510o)).a(this.f4257o);
                                this.f4257o = 0L;
                            }
                            gVar.l();
                        } catch (com.google.android.apps.gmm.jni.util.c e7) {
                            throw new d(e7);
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
                } catch (d e8) {
                    gVar.j(e8);
                    throw e8;
                }
            } catch (IOException unused) {
                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1179)).p("Failed to delete expired resources:");
                gVar.l();
            }
        } catch (Throwable th3) {
            lVarA.a();
            throw th3;
        }
    }

    final boolean k() {
        String[] strArr = f4243a;
        for (int i7 = 0; i7 < 3; i7++) {
            if (new File(g(), strArr[i7]).exists()) {
                return true;
            }
        }
        return new File(this.f4246c.b(), "map_cache.key").exists();
    }

    protected final File[] l() {
        ArrayList arrayList = new ArrayList(3);
        try {
            for (File file : this.f4245b.getExternalFilesDirs(null)) {
                if (file != null) {
                    arrayList.add(new File(new File(com.google.android.libraries.navigation.internal.hp.f.b(file), "cache"), "diskcache"));
                }
            }
        } catch (RuntimeException unused) {
        }
        arrayList.add(new File(this.f4245b.getCacheDir(), "diskcache"));
        return (File[]) arrayList.toArray(new File[0]);
    }
}
