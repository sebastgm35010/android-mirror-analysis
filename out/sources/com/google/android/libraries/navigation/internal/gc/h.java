package com.google.android.libraries.navigation.internal.gc;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.TrafficStats;
import android.os.Process;
import com.google.android.libraries.navigation.internal.abb.ln;
import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.bz;
import com.google.android.libraries.navigation.internal.aef.bc;
import com.google.android.libraries.navigation.internal.di.aq;
import com.google.android.libraries.navigation.internal.gh.aa;
import com.google.android.libraries.navigation.internal.kd.w;
import com.google.android.libraries.navigation.internal.ya.ao;
import com.google.android.libraries.navigation.internal.yc.cv;
import com.google.android.libraries.navigation.internal.yu.ae;
import com.google.android.libraries.navigation.internal.yu.ag;
import com.google.android.libraries.navigation.internal.yu.am;
import com.google.android.libraries.navigation.internal.yu.an;
import com.google.android.libraries.navigation.internal.yu.cr;
import com.google.android.libraries.navigation.internal.yu.cs;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import net.easyconn.carman.common.httpapi.HttpConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f24737a = TrafficStats.getUidRxBytes(Process.myUid());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f24738b = TrafficStats.getUidTxBytes(Process.myUid());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final SimpleDateFormat f24739c = new SimpleDateFormat("MM-dd HH:mm:ss.SSS", Locale.US);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Context f24740d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f24741e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final l f24742f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f24743g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.kc.a f24744h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f24747k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final IntentFilter f24749m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final o f24750n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private com.google.android.libraries.navigation.internal.df.f f24751o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final cv f24753q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.jt.a f24755s;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f24745i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f24746j = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f24754r = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private c f24748l = new c(false, 0, 6);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f24752p = 0;

    public h(Context context, com.google.android.libraries.navigation.internal.mb.b bVar, l lVar, com.google.android.libraries.navigation.internal.aei.a aVar, com.google.android.libraries.navigation.internal.jt.a aVar2, com.google.android.libraries.navigation.internal.kc.a aVar3) {
        this.f24740d = context;
        this.f24741e = bVar;
        this.f24742f = lVar;
        this.f24743g = aVar;
        this.f24755s = aVar2;
        this.f24744h = aVar3;
        this.f24747k = context.getApplicationInfo().uid;
        new b(this);
        new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        this.f24750n = new o();
        new r(this);
        IntentFilter intentFilter = new IntentFilter();
        this.f24749m = intentFilter;
        intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
        this.f24751o = null;
        this.f24753q = new cv(10);
    }

    @Override // com.google.android.libraries.navigation.internal.gc.e
    public final l a() {
        return this.f24742f;
    }

    @Override // com.google.android.libraries.navigation.internal.gc.e
    public final void b(boolean z6) {
        long j7 = this.f24745i;
        if (z6) {
            if (j7 == 0) {
                this.f24745i = this.f24741e.c();
            }
        } else {
            if (j7 != 0) {
                this.f24746j = Math.max(this.f24746j, this.f24741e.c() - this.f24745i);
            }
            this.f24745i = 0L;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.gc.e
    public final void c(aq aqVar, long j7) {
        this.f24750n.f(aqVar, j7);
    }

    @Override // com.google.android.libraries.navigation.internal.gc.e
    public final void d(com.google.android.libraries.navigation.internal.df.f fVar) {
        this.f24751o = fVar;
    }

    @Override // com.google.android.libraries.navigation.internal.gc.e
    public final synchronized void e(com.google.android.libraries.navigation.internal.aef.f fVar, com.google.android.libraries.navigation.internal.yu.aq aqVar) {
        int iA;
        try {
            bb bbVar = (bb) aqVar.H(5);
            bbVar.z(aqVar);
            an anVar = (an) bbVar;
            if (this.f24750n.g()) {
                ae aeVarB = this.f24750n.b();
                if (!anVar.f15117b.G()) {
                    anVar.x();
                }
                com.google.android.libraries.navigation.internal.yu.aq aqVar2 = (com.google.android.libraries.navigation.internal.yu.aq) anVar.f15117b;
                com.google.android.libraries.navigation.internal.yu.aq aqVar3 = com.google.android.libraries.navigation.internal.yu.aq.f40991a;
                aeVarB.getClass();
                aqVar2.f40997f = aeVarB;
                aqVar2.f40993b |= 8;
                ae aeVarC = this.f24750n.c();
                if (!anVar.f15117b.G()) {
                    anVar.x();
                }
                com.google.android.libraries.navigation.internal.yu.aq aqVar4 = (com.google.android.libraries.navigation.internal.yu.aq) anVar.f15117b;
                aeVarC.getClass();
                aqVar4.f40998g = aeVarC;
                aqVar4.f40993b |= 16;
                ag agVarD = this.f24750n.d();
                if (!anVar.f15117b.G()) {
                    anVar.x();
                }
                com.google.android.libraries.navigation.internal.yu.aq aqVar5 = (com.google.android.libraries.navigation.internal.yu.aq) anVar.f15117b;
                agVarD.getClass();
                aqVar5.f40999h = agVarD;
                aqVar5.f40993b |= 32;
                float fA = this.f24750n.a();
                if (!anVar.f15117b.G()) {
                    anVar.x();
                }
                com.google.android.libraries.navigation.internal.yu.aq aqVar6 = (com.google.android.libraries.navigation.internal.yu.aq) anVar.f15117b;
                aqVar6.f40993b |= 64;
                aqVar6.f41000i = fA;
                this.f24750n.e();
            }
            com.google.android.libraries.navigation.internal.df.f fVar2 = this.f24751o;
            int iB = -1;
            if (fVar2 != null) {
                int i7 = fVar2.f22541a;
                if (i7 == -1 || (iA = am.a(i7)) == 0) {
                    iA = am.f40979e;
                }
                if (!anVar.f15117b.G()) {
                    anVar.x();
                }
                com.google.android.libraries.navigation.internal.yu.aq aqVar7 = (com.google.android.libraries.navigation.internal.yu.aq) anVar.f15117b;
                com.google.android.libraries.navigation.internal.yu.aq aqVar8 = com.google.android.libraries.navigation.internal.yu.aq.f40991a;
                int i8 = iA - 1;
                if (iA == 0) {
                    throw null;
                }
                aqVar7.f41001j = i8;
                aqVar7.f40993b |= 128;
            } else {
                int i9 = am.f40979e;
                if (!anVar.f15117b.G()) {
                    anVar.x();
                }
                com.google.android.libraries.navigation.internal.yu.aq aqVar9 = (com.google.android.libraries.navigation.internal.yu.aq) anVar.f15117b;
                com.google.android.libraries.navigation.internal.yu.aq aqVar10 = com.google.android.libraries.navigation.internal.yu.aq.f40991a;
                int i10 = i9 - 1;
                if (i9 == 0) {
                    throw null;
                }
                aqVar9.f41001j = i10;
                aqVar9.f40993b |= 128;
            }
            try {
                iB = this.f24742f.f24768c.b();
            } catch (SecurityException unused) {
                ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F(483)).p("Failed to read from GServices. Missing READ_GSERVICES permission?");
            }
            if (iB >= 0) {
                if (!anVar.f15117b.G()) {
                    anVar.x();
                }
                com.google.android.libraries.navigation.internal.yu.aq aqVar11 = (com.google.android.libraries.navigation.internal.yu.aq) anVar.f15117b;
                aqVar11.f40993b |= 2048;
                aqVar11.f41002k = iB;
            }
            List listH = this.f24742f.h();
            if (!anVar.f15117b.G()) {
                anVar.x();
            }
            com.google.android.libraries.navigation.internal.yu.aq aqVar12 = (com.google.android.libraries.navigation.internal.yu.aq) anVar.f15117b;
            bz bzVar = aqVar12.f41003l;
            if (!bzVar.c()) {
                aqVar12.f41003l = bi.y(bzVar);
            }
            com.google.android.libraries.navigation.internal.mb.b bVar = this.f24741e;
            com.google.android.libraries.navigation.internal.jt.a aVar = this.f24755s;
            com.google.android.libraries.navigation.internal.adh.b.n(listH, aqVar12.f41003l);
            aVar.a(new com.google.android.libraries.navigation.internal.jv.d(bVar, fVar, null, null, (com.google.android.libraries.navigation.internal.yu.aq) anVar.v()));
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.gc.e
    public final synchronized void f(int i7) {
        if (i7 != this.f24752p) {
            com.google.android.libraries.navigation.internal.kc.a aVar = this.f24744h;
            w wVar = w.f27592a;
            aVar.l();
            this.f24752p = i7;
        }
    }

    /* JADX WARN: Code duplicated, block: B:63:0x017d A[Catch: all -> 0x0044, TryCatch #0 {all -> 0x0044, blocks: (B:3:0x0001, B:6:0x000b, B:14:0x0029, B:16:0x0036, B:18:0x0040, B:21:0x0047, B:23:0x004f, B:36:0x0087, B:38:0x0092, B:39:0x0095, B:42:0x00a5, B:44:0x00b0, B:45:0x00b3, B:46:0x00bf, B:48:0x00d6, B:49:0x00d9, B:51:0x00fb, B:52:0x00fe, B:54:0x0120, B:55:0x0123, B:57:0x0148, B:58:0x014b, B:60:0x016c, B:61:0x016f, B:63:0x017d, B:65:0x0186, B:66:0x018d, B:68:0x0195, B:24:0x0058, B:25:0x0059, B:28:0x0064, B:30:0x0068, B:32:0x0070, B:33:0x0073, B:13:0x0025, B:9:0x001d), top: B:75:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0186 A[Catch: all -> 0x0044, TryCatch #0 {all -> 0x0044, blocks: (B:3:0x0001, B:6:0x000b, B:14:0x0029, B:16:0x0036, B:18:0x0040, B:21:0x0047, B:23:0x004f, B:36:0x0087, B:38:0x0092, B:39:0x0095, B:42:0x00a5, B:44:0x00b0, B:45:0x00b3, B:46:0x00bf, B:48:0x00d6, B:49:0x00d9, B:51:0x00fb, B:52:0x00fe, B:54:0x0120, B:55:0x0123, B:57:0x0148, B:58:0x014b, B:60:0x016c, B:61:0x016f, B:63:0x017d, B:65:0x0186, B:66:0x018d, B:68:0x0195, B:24:0x0058, B:25:0x0059, B:28:0x0064, B:30:0x0068, B:32:0x0070, B:33:0x0073, B:13:0x0025, B:9:0x001d), top: B:75:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0195 A[Catch: all -> 0x0044, TRY_LEAVE, TryCatch #0 {all -> 0x0044, blocks: (B:3:0x0001, B:6:0x000b, B:14:0x0029, B:16:0x0036, B:18:0x0040, B:21:0x0047, B:23:0x004f, B:36:0x0087, B:38:0x0092, B:39:0x0095, B:42:0x00a5, B:44:0x00b0, B:45:0x00b3, B:46:0x00bf, B:48:0x00d6, B:49:0x00d9, B:51:0x00fb, B:52:0x00fe, B:54:0x0120, B:55:0x0123, B:57:0x0148, B:58:0x014b, B:60:0x016c, B:61:0x016f, B:63:0x017d, B:65:0x0186, B:66:0x018d, B:68:0x0195, B:24:0x0058, B:25:0x0059, B:28:0x0064, B:30:0x0068, B:32:0x0070, B:33:0x0073, B:13:0x0025, B:9:0x001d), top: B:75:0x0001 }] */
    @Override // com.google.android.libraries.navigation.internal.gc.e
    public final synchronized void g() {
        cs csVar;
        try {
            c cVarA = this.f24742f.a();
            if (cVarA != null) {
                int i7 = this.f24747k;
                long uidRxBytes = TrafficStats.getUidRxBytes(i7);
                long j7 = -1;
                long uidTxBytes = TrafficStats.getUidTxBytes(i7);
                long j8 = uidRxBytes == -1 ? -1L : uidRxBytes - f24737a;
                if (uidTxBytes != -1) {
                    j7 = uidTxBytes - f24738b;
                }
                cr crVar = (cr) cs.f41197a.q();
                if (cVarA.f24729a) {
                    c cVarA2 = this.f24742f.a();
                    if (cVarA2 == null) {
                        crVar = null;
                    } else {
                        int i8 = cVarA2.f24730b;
                        if (i8 != 0) {
                            if (!crVar.f15117b.G()) {
                                crVar.x();
                            }
                            cs csVar2 = (cs) crVar.f15117b;
                            csVar2.f41200c = i8 - 1;
                            csVar2.f41199b |= 1;
                        }
                    }
                    if (crVar != null) {
                        com.google.android.libraries.navigation.internal.kc.a aVar = this.f24744h;
                        w wVar = w.f27592a;
                        aVar.l();
                    }
                    csVar = crVar != null ? (cs) crVar.v() : null;
                    if (!this.f24748l.equals(cVarA)) {
                        this.f24755s.a(new com.google.android.libraries.navigation.internal.jv.d(this.f24741e, com.google.android.libraries.navigation.internal.aef.f.NETWORK_TYPE_CHANGED, null, csVar, null));
                        this.f24753q.add(new ao(f24739c.format(new Date(this.f24741e.b())), csVar));
                        this.f24748l = cVarA;
                    }
                } else {
                    int i9 = ln.f9339b;
                    if (!crVar.f15117b.G()) {
                        crVar.x();
                    }
                    cs csVar3 = (cs) crVar.f15117b;
                    int i10 = i9 - 1;
                    if (i9 == 0) {
                        throw null;
                    }
                    csVar3.f41200c = i10;
                    csVar3.f41199b |= 1;
                }
                if (j8 >= 0) {
                    int i11 = ((int) j8) / 1024;
                    if (!crVar.f15117b.G()) {
                        crVar.x();
                    }
                    cs csVar4 = (cs) crVar.f15117b;
                    csVar4.f41199b |= 128;
                    csVar4.f41201d = i11;
                }
                if (j7 >= 0) {
                    int i12 = ((int) j7) / 1024;
                    if (!crVar.f15117b.G()) {
                        crVar.x();
                    }
                    cs csVar5 = (cs) crVar.f15117b;
                    csVar5.f41199b |= 256;
                    csVar5.f41202e = i12;
                }
                long jA = ((aa) this.f24743g.a()).a() / 1024;
                if (!crVar.f15117b.G()) {
                    crVar.x();
                }
                cs csVar6 = (cs) crVar.f15117b;
                csVar6.f41199b |= 512;
                csVar6.f41203f = (int) jA;
                long jB = ((aa) this.f24743g.a()).b() / 1024;
                if (!crVar.f15117b.G()) {
                    crVar.x();
                }
                cs csVar7 = (cs) crVar.f15117b;
                csVar7.f41199b |= 1024;
                csVar7.f41204g = (int) jB;
                double dC = ((aa) this.f24743g.a()).c();
                if (!crVar.f15117b.G()) {
                    crVar.x();
                }
                cs csVar8 = (cs) crVar.f15117b;
                csVar8.f41199b |= 2048;
                csVar8.f41205h = (int) (dC / 1024.0d);
                int iE = (int) ((aa) this.f24743g.a()).e();
                if (!crVar.f15117b.G()) {
                    crVar.x();
                }
                cs csVar9 = (cs) crVar.f15117b;
                csVar9.f41199b |= 4096;
                csVar9.f41206i = iE;
                int iD = (int) ((aa) this.f24743g.a()).d();
                if (!crVar.f15117b.G()) {
                    crVar.x();
                }
                cs csVar10 = (cs) crVar.f15117b;
                csVar10.f41199b |= 8192;
                csVar10.f41207j = iD;
                if (crVar != null) {
                    com.google.android.libraries.navigation.internal.kc.a aVar2 = this.f24744h;
                    w wVar2 = w.f27592a;
                    aVar2.l();
                }
                if (crVar != null) {
                }
                if (!this.f24748l.equals(cVarA)) {
                    this.f24755s.a(new com.google.android.libraries.navigation.internal.jv.d(this.f24741e, com.google.android.libraries.navigation.internal.aef.f.NETWORK_TYPE_CHANGED, null, csVar, null));
                    this.f24753q.add(new ao(f24739c.format(new Date(this.f24741e.b())), csVar));
                    this.f24748l = cVarA;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.gc.e
    public final synchronized void h(int i7) {
        int i8;
        try {
            if (i7 == this.f24754r) {
                return;
            }
            Context context = this.f24740d;
            com.google.android.libraries.navigation.internal.yu.n nVar = (com.google.android.libraries.navigation.internal.yu.n) com.google.android.libraries.navigation.internal.yu.o.f41406a.q();
            Intent intentA = a.a(context);
            if (intentA != null) {
                int intExtra = (intentA.getIntExtra(HttpConstants.LEVEL, 0) * 100) / intentA.getIntExtra("scale", 1);
                if (!nVar.f15117b.G()) {
                    nVar.x();
                }
                com.google.android.libraries.navigation.internal.yu.o oVar = (com.google.android.libraries.navigation.internal.yu.o) nVar.f15117b;
                oVar.f41408b |= 4;
                oVar.f41411e = intExtra;
            }
            if (i7 == 3) {
                int i9 = com.google.android.libraries.navigation.internal.aef.j.f17268b;
                if (!nVar.f15117b.G()) {
                    nVar.x();
                }
                com.google.android.libraries.navigation.internal.yu.o oVar2 = (com.google.android.libraries.navigation.internal.yu.o) nVar.f15117b;
                int i10 = i9 - 1;
                if (i9 == 0) {
                    throw null;
                }
                oVar2.f41409c = i10;
                oVar2.f41408b |= 1;
                if (intentA != null) {
                    int intExtra2 = intentA.getIntExtra("plugged", -1);
                    if (intExtra2 == 1) {
                        i8 = bc.f16457b;
                    } else if (intExtra2 != 2) {
                        i8 = intExtra2 != 4 ? bc.f16456a : bc.f16459d;
                    } else {
                        i8 = bc.f16458c;
                    }
                    if (i8 == bc.f16456a) {
                        i8 = bc.f16458c;
                    }
                    if (!nVar.f15117b.G()) {
                        nVar.x();
                    }
                    com.google.android.libraries.navigation.internal.yu.o oVar3 = (com.google.android.libraries.navigation.internal.yu.o) nVar.f15117b;
                    int i11 = i8 - 1;
                    if (i8 == 0) {
                        throw null;
                    }
                    oVar3.f41410d = i11;
                    oVar3.f41408b |= 2;
                }
            } else {
                int i12 = com.google.android.libraries.navigation.internal.aef.j.f17270d;
                if (!nVar.f15117b.G()) {
                    nVar.x();
                }
                bi biVar = nVar.f15117b;
                com.google.android.libraries.navigation.internal.yu.o oVar4 = (com.google.android.libraries.navigation.internal.yu.o) biVar;
                int i13 = i12 - 1;
                if (i12 == 0) {
                    throw null;
                }
                oVar4.f41409c = i13;
                oVar4.f41408b |= 1;
                int i14 = bc.f16456a;
                if (!biVar.G()) {
                    nVar.x();
                }
                com.google.android.libraries.navigation.internal.yu.o oVar5 = (com.google.android.libraries.navigation.internal.yu.o) nVar.f15117b;
                int i15 = i14 - 1;
                if (i14 == 0) {
                    throw null;
                }
                oVar5.f41410d = i15;
                oVar5.f41408b |= 2;
            }
            this.f24755s.a(new com.google.android.libraries.navigation.internal.jv.d(this.f24741e, com.google.android.libraries.navigation.internal.aef.f.CHARGING_STATE_CHANGED, (com.google.android.libraries.navigation.internal.yu.o) nVar.v(), null, null));
            this.f24754r = i7;
        } catch (Throwable th) {
            throw th;
        }
    }
}
