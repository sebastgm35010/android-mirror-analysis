package com.google.android.libraries.navigation.internal.to;

import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.abd.cq;
import com.google.android.libraries.navigation.internal.aco.ig;
import com.google.android.libraries.navigation.internal.acv.al;
import com.google.android.libraries.navigation.internal.bs.be;
import com.google.android.libraries.navigation.internal.bs.bn;
import com.google.android.libraries.navigation.internal.bs.cg;
import com.google.android.libraries.navigation.internal.cs.bb;
import com.google.android.libraries.navigation.internal.cs.bc;
import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.ya.am;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.fv;
import com.google.android.libraries.navigation.internal.yc.ht;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class p extends q {
    private final i A;
    private final com.google.android.libraries.navigation.internal.da.b B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final com.google.android.libraries.navigation.internal.th.n f36706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.no.i f36707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.rc.k f36708c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ir.e f36709d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.jp.h f36710e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public bb f36711f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public bc f36712g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.bc.e f36713h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final br f36714i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.tp.a f36715j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f36716k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f36717l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.kc.b f36718n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f36719o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final j f36720p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.t.b f36721q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.hi.d f36722r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final an f36723s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final br f36724t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.hi.n f36725u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.nh.t f36726v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ig f36727w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f36728x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f36729y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Executor f36730z;

    public p(r rVar, com.google.android.libraries.navigation.internal.oq.s sVar, com.google.android.libraries.navigation.internal.rc.k kVar, com.google.android.libraries.navigation.internal.ir.e eVar, com.google.android.libraries.navigation.internal.hi.d dVar, com.google.android.libraries.navigation.internal.jp.h hVar, t tVar, com.google.android.libraries.navigation.internal.th.n nVar, com.google.android.libraries.navigation.internal.kc.b bVar, com.google.android.libraries.navigation.internal.aei.a aVar, com.google.android.libraries.navigation.internal.no.i iVar, Optional optional, com.google.android.libraries.navigation.internal.t.b bVar2, com.google.android.libraries.navigation.internal.bc.e eVar2, com.google.android.libraries.navigation.internal.aei.a aVar2, com.google.android.libraries.navigation.internal.aei.a aVar3, com.google.android.libraries.navigation.internal.aei.a aVar4, com.google.android.libraries.navigation.internal.hi.n nVar2, Executor executor, com.google.android.libraries.navigation.internal.da.b bVar3) {
        super(rVar, tVar);
        this.f36723s = com.google.android.libraries.navigation.internal.ya.a.f39427a;
        this.f36724t = new m(this);
        this.f36714i = new n(this);
        this.f36726v = new com.google.android.libraries.navigation.internal.nh.t() { // from class: com.google.android.libraries.navigation.internal.to.l
            @Override // com.google.android.libraries.navigation.internal.nh.t
            public final void a(com.google.android.libraries.navigation.internal.nh.m mVar) {
            }
        };
        o oVar = new o(this);
        this.A = oVar;
        this.f36708c = kVar;
        this.f36709d = eVar;
        this.f36710e = hVar;
        this.f36718n = bVar;
        this.f36706a = nVar;
        this.f36719o = aVar;
        this.f36720p = new j(rVar, iVar, optional, sVar, executor, oVar);
        this.f36713h = eVar2;
        this.f36707b = iVar;
        this.f36721q = bVar2;
        this.f36716k = aVar2;
        this.f36729y = aVar4;
        this.f36722r = dVar;
        this.f36725u = nVar2;
        this.f36717l = aVar3;
        this.f36730z = executor;
        this.B = bVar3;
    }

    private static ig j(com.google.android.libraries.navigation.internal.sn.h hVar) {
        if (hVar == null || hVar.c() == null || hVar.c().f34054b == null) {
            return null;
        }
        return hVar.c().f34054b.f20991s;
    }

    private static boolean k(com.google.android.libraries.navigation.internal.tp.a aVar) {
        return aVar.f23978e != com.google.android.libraries.navigation.internal.ej.d.NO_SEARCH;
    }

    public final void a() {
        bb bbVarA = ((m) this.f36724t).a();
        ap.UI_THREAD.f();
        com.google.android.libraries.navigation.internal.bp.ap apVar = ((com.google.android.libraries.navigation.internal.bp.n) this.f36713h).f20692e;
        synchronized (apVar.T) {
            try {
                com.google.android.libraries.navigation.internal.bp.an anVar = apVar.U;
                if (anVar != null) {
                    anVar.f20607a.d(bbVarA);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.to.q, com.google.android.libraries.navigation.internal.to.c
    public final void aA() {
        j jVar = this.f36720p;
        jVar.f36693b.f30161a.b(jVar, com.google.android.libraries.navigation.internal.ze.ac.INSTANCE);
        jVar.f36693b.d(jVar, jVar.f36694c);
        jVar.f36693b.f30163c.b(jVar, jVar.f36694c);
        jVar.f36693b.a(jVar, jVar.f36694c);
        jVar.f36693b.b(jVar, jVar.f36694c);
        jVar.f36693b.c(jVar);
        fv fvVar = new fv();
        ap apVar = ap.UI_THREAD;
        fvVar.b(com.google.android.libraries.navigation.internal.rw.e.class, new k(0, com.google.android.libraries.navigation.internal.rw.e.class, jVar, apVar));
        fvVar.b(com.google.android.libraries.navigation.internal.rl.g.class, new k(1, com.google.android.libraries.navigation.internal.rl.g.class, jVar, apVar));
        this.f36709d.c(jVar, fvVar.a());
        this.f36722r.d(this.f36725u).e(this.f36726v, this.f36730z);
    }

    @Override // com.google.android.libraries.navigation.internal.to.q, com.google.android.libraries.navigation.internal.to.c
    public final void aB() {
        this.f36722r.d(this.f36725u).h(this.f36726v);
        j jVar = this.f36720p;
        jVar.f36693b.f30161a.e(jVar);
        jVar.f36693b.n(jVar);
        jVar.f36693b.f30163c.e(jVar);
        jVar.f36693b.k(jVar);
        jVar.f36693b.l(jVar);
        jVar.f36693b.m(jVar);
        this.f36709d.e(jVar);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0169  */
    /* JADX WARN: Code duplicated, block: B:131:0x01c5 A[Catch: all -> 0x0020, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0020, blocks: (B:4:0x000e, B:6:0x0014, B:8:0x001a, B:14:0x002c, B:16:0x0032, B:18:0x0036, B:20:0x0046, B:26:0x0060, B:28:0x0066, B:41:0x00b3, B:51:0x00c7, B:56:0x00d2, B:62:0x00df, B:68:0x00ec, B:74:0x00fd, B:79:0x0108, B:87:0x011d, B:89:0x0121, B:114:0x018e, B:122:0x01a5, B:131:0x01c5, B:135:0x01d4, B:139:0x01e2, B:33:0x008a, B:35:0x0090, B:37:0x0094, B:39:0x00a4), top: B:197:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:133:0x01ce A[Catch: all -> 0x02e1, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x02e1, blocks: (B:12:0x0026, B:22:0x0057, B:83:0x0115, B:95:0x014a, B:107:0x016d, B:109:0x0177, B:112:0x017c, B:120:0x01a1, B:129:0x01bf, B:142:0x01e7, B:137:0x01de, B:141:0x01e5, B:133:0x01ce, B:117:0x019c, B:30:0x0082), top: B:202:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:135:0x01d4 A[Catch: all -> 0x0020, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0020, blocks: (B:4:0x000e, B:6:0x0014, B:8:0x001a, B:14:0x002c, B:16:0x0032, B:18:0x0036, B:20:0x0046, B:26:0x0060, B:28:0x0066, B:41:0x00b3, B:51:0x00c7, B:56:0x00d2, B:62:0x00df, B:68:0x00ec, B:74:0x00fd, B:79:0x0108, B:87:0x011d, B:89:0x0121, B:114:0x018e, B:122:0x01a5, B:131:0x01c5, B:135:0x01d4, B:139:0x01e2, B:33:0x008a, B:35:0x0090, B:37:0x0094, B:39:0x00a4), top: B:197:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:137:0x01de A[Catch: all -> 0x02e1, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x02e1, blocks: (B:12:0x0026, B:22:0x0057, B:83:0x0115, B:95:0x014a, B:107:0x016d, B:109:0x0177, B:112:0x017c, B:120:0x01a1, B:129:0x01bf, B:142:0x01e7, B:137:0x01de, B:141:0x01e5, B:133:0x01ce, B:117:0x019c, B:30:0x0082), top: B:202:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x01e2 A[Catch: all -> 0x0020, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0020, blocks: (B:4:0x000e, B:6:0x0014, B:8:0x001a, B:14:0x002c, B:16:0x0032, B:18:0x0036, B:20:0x0046, B:26:0x0060, B:28:0x0066, B:41:0x00b3, B:51:0x00c7, B:56:0x00d2, B:62:0x00df, B:68:0x00ec, B:74:0x00fd, B:79:0x0108, B:87:0x011d, B:89:0x0121, B:114:0x018e, B:122:0x01a5, B:131:0x01c5, B:135:0x01d4, B:139:0x01e2, B:33:0x008a, B:35:0x0090, B:37:0x0094, B:39:0x00a4), top: B:197:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:141:0x01e5 A[Catch: all -> 0x02e1, TRY_ENTER, TryCatch #3 {all -> 0x02e1, blocks: (B:12:0x0026, B:22:0x0057, B:83:0x0115, B:95:0x014a, B:107:0x016d, B:109:0x0177, B:112:0x017c, B:120:0x01a1, B:129:0x01bf, B:142:0x01e7, B:137:0x01de, B:141:0x01e5, B:133:0x01ce, B:117:0x019c, B:30:0x0082), top: B:202:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x023f  */
    /* JADX WARN: Code duplicated, block: B:156:0x0250  */
    /* JADX WARN: Code duplicated, block: B:157:0x0252  */
    /* JADX WARN: Code duplicated, block: B:160:0x0264 A[Catch: all -> 0x0241, TryCatch #2 {all -> 0x0241, blocks: (B:184:0x02e6, B:187:0x02f2, B:144:0x01eb, B:146:0x0231, B:148:0x0235, B:154:0x0245, B:158:0x0253, B:160:0x0264, B:161:0x0268, B:163:0x0271, B:165:0x0277, B:166:0x0280, B:168:0x0284, B:170:0x0294, B:174:0x02a9, B:173:0x02a7, B:175:0x02c0, B:177:0x02c4, B:178:0x02cc, B:180:0x02d0, B:181:0x02d4), top: B:200:0x01eb }] */
    /* JADX WARN: Code duplicated, block: B:163:0x0271 A[Catch: all -> 0x0241, TryCatch #2 {all -> 0x0241, blocks: (B:184:0x02e6, B:187:0x02f2, B:144:0x01eb, B:146:0x0231, B:148:0x0235, B:154:0x0245, B:158:0x0253, B:160:0x0264, B:161:0x0268, B:163:0x0271, B:165:0x0277, B:166:0x0280, B:168:0x0284, B:170:0x0294, B:174:0x02a9, B:173:0x02a7, B:175:0x02c0, B:177:0x02c4, B:178:0x02cc, B:180:0x02d0, B:181:0x02d4), top: B:200:0x01eb }] */
    /* JADX WARN: Code duplicated, block: B:165:0x0277 A[Catch: all -> 0x0241, TryCatch #2 {all -> 0x0241, blocks: (B:184:0x02e6, B:187:0x02f2, B:144:0x01eb, B:146:0x0231, B:148:0x0235, B:154:0x0245, B:158:0x0253, B:160:0x0264, B:161:0x0268, B:163:0x0271, B:165:0x0277, B:166:0x0280, B:168:0x0284, B:170:0x0294, B:174:0x02a9, B:173:0x02a7, B:175:0x02c0, B:177:0x02c4, B:178:0x02cc, B:180:0x02d0, B:181:0x02d4), top: B:200:0x01eb }] */
    /* JADX WARN: Code duplicated, block: B:166:0x0280 A[Catch: all -> 0x0241, TryCatch #2 {all -> 0x0241, blocks: (B:184:0x02e6, B:187:0x02f2, B:144:0x01eb, B:146:0x0231, B:148:0x0235, B:154:0x0245, B:158:0x0253, B:160:0x0264, B:161:0x0268, B:163:0x0271, B:165:0x0277, B:166:0x0280, B:168:0x0284, B:170:0x0294, B:174:0x02a9, B:173:0x02a7, B:175:0x02c0, B:177:0x02c4, B:178:0x02cc, B:180:0x02d0, B:181:0x02d4), top: B:200:0x01eb }] */
    /* JADX WARN: Code duplicated, block: B:168:0x0284 A[Catch: all -> 0x0241, TryCatch #2 {all -> 0x0241, blocks: (B:184:0x02e6, B:187:0x02f2, B:144:0x01eb, B:146:0x0231, B:148:0x0235, B:154:0x0245, B:158:0x0253, B:160:0x0264, B:161:0x0268, B:163:0x0271, B:165:0x0277, B:166:0x0280, B:168:0x0284, B:170:0x0294, B:174:0x02a9, B:173:0x02a7, B:175:0x02c0, B:177:0x02c4, B:178:0x02cc, B:180:0x02d0, B:181:0x02d4), top: B:200:0x01eb }] */
    /* JADX WARN: Code duplicated, block: B:170:0x0294 A[Catch: all -> 0x0241, TryCatch #2 {all -> 0x0241, blocks: (B:184:0x02e6, B:187:0x02f2, B:144:0x01eb, B:146:0x0231, B:148:0x0235, B:154:0x0245, B:158:0x0253, B:160:0x0264, B:161:0x0268, B:163:0x0271, B:165:0x0277, B:166:0x0280, B:168:0x0284, B:170:0x0294, B:174:0x02a9, B:173:0x02a7, B:175:0x02c0, B:177:0x02c4, B:178:0x02cc, B:180:0x02d0, B:181:0x02d4), top: B:200:0x01eb }] */
    /* JADX WARN: Code duplicated, block: B:172:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:173:0x02a7 A[Catch: all -> 0x0241, TryCatch #2 {all -> 0x0241, blocks: (B:184:0x02e6, B:187:0x02f2, B:144:0x01eb, B:146:0x0231, B:148:0x0235, B:154:0x0245, B:158:0x0253, B:160:0x0264, B:161:0x0268, B:163:0x0271, B:165:0x0277, B:166:0x0280, B:168:0x0284, B:170:0x0294, B:174:0x02a9, B:173:0x02a7, B:175:0x02c0, B:177:0x02c4, B:178:0x02cc, B:180:0x02d0, B:181:0x02d4), top: B:200:0x01eb }] */
    /* JADX WARN: Code duplicated, block: B:177:0x02c4 A[Catch: all -> 0x0241, TryCatch #2 {all -> 0x0241, blocks: (B:184:0x02e6, B:187:0x02f2, B:144:0x01eb, B:146:0x0231, B:148:0x0235, B:154:0x0245, B:158:0x0253, B:160:0x0264, B:161:0x0268, B:163:0x0271, B:165:0x0277, B:166:0x0280, B:168:0x0284, B:170:0x0294, B:174:0x02a9, B:173:0x02a7, B:175:0x02c0, B:177:0x02c4, B:178:0x02cc, B:180:0x02d0, B:181:0x02d4), top: B:200:0x01eb }] */
    /* JADX WARN: Code duplicated, block: B:180:0x02d0 A[Catch: all -> 0x0241, TryCatch #2 {all -> 0x0241, blocks: (B:184:0x02e6, B:187:0x02f2, B:144:0x01eb, B:146:0x0231, B:148:0x0235, B:154:0x0245, B:158:0x0253, B:160:0x0264, B:161:0x0268, B:163:0x0271, B:165:0x0277, B:166:0x0280, B:168:0x0284, B:170:0x0294, B:174:0x02a9, B:173:0x02a7, B:175:0x02c0, B:177:0x02c4, B:178:0x02cc, B:180:0x02d0, B:181:0x02d4), top: B:200:0x01eb }] */
    /* JADX WARN: Code duplicated, block: B:181:0x02d4 A[Catch: all -> 0x0241, TryCatch #2 {all -> 0x0241, blocks: (B:184:0x02e6, B:187:0x02f2, B:144:0x01eb, B:146:0x0231, B:148:0x0235, B:154:0x0245, B:158:0x0253, B:160:0x0264, B:161:0x0268, B:163:0x0271, B:165:0x0277, B:166:0x0280, B:168:0x0284, B:170:0x0294, B:174:0x02a9, B:173:0x02a7, B:175:0x02c0, B:177:0x02c4, B:178:0x02cc, B:180:0x02d0, B:181:0x02d4), top: B:200:0x01eb }] */
    /* JADX WARN: Code duplicated, block: B:187:0x02f2 A[Catch: all -> 0x0241, TRY_LEAVE, TryCatch #2 {all -> 0x0241, blocks: (B:184:0x02e6, B:187:0x02f2, B:144:0x01eb, B:146:0x0231, B:148:0x0235, B:154:0x0245, B:158:0x0253, B:160:0x0264, B:161:0x0268, B:163:0x0271, B:165:0x0277, B:166:0x0280, B:168:0x0284, B:170:0x0294, B:174:0x02a9, B:173:0x02a7, B:175:0x02c0, B:177:0x02c4, B:178:0x02cc, B:180:0x02d0, B:181:0x02d4), top: B:200:0x01eb }] */
    /* JADX WARN: Code duplicated, block: B:198:0x02fd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:205:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x0147  */
    @Override // com.google.android.libraries.navigation.internal.to.s
    public final void aE(com.google.android.libraries.navigation.internal.tp.a aVar, com.google.android.libraries.navigation.internal.tp.a aVar2) throws Throwable {
        com.google.android.libraries.navigation.internal.nk.d dVar;
        Throwable th;
        boolean z6;
        com.google.android.libraries.navigation.internal.sn.h hVar;
        an anVar;
        boolean z7;
        boolean z8;
        er erVarG;
        com.google.android.libraries.navigation.internal.bw.e eVar;
        com.google.android.libraries.navigation.internal.bw.d dVarO;
        boolean z9;
        boolean z10;
        com.google.android.libraries.navigation.internal.sn.h hVar2;
        cg cgVarY;
        com.google.android.libraries.navigation.internal.aei.a aVar3;
        com.google.android.libraries.geo.mapcore.api.model.j jVarM;
        long j7;
        com.google.android.libraries.navigation.internal.sn.h hVar3;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("NavigationMapController.onNavigationUiStateChanged");
        if (aVar2 != null) {
            try {
                if (!aVar.c() && aVar2.c()) {
                    this.f36713h.d();
                }
            } catch (Throwable th2) {
                th = th2;
                dVar = dVarB;
                if (dVar != null) {
                    throw th;
                }
                try {
                    Trace.endSection();
                    throw th;
                } catch (Throwable th3) {
                    th.addSuppressed(th3);
                    throw th;
                }
            }
        }
        try {
            if (aVar.c()) {
                if (k(aVar) && aVar2 != null && !k(aVar2)) {
                    com.google.android.libraries.navigation.internal.db.c cVar = (com.google.android.libraries.navigation.internal.db.c) this.f36719o.a();
                    com.google.android.libraries.navigation.internal.db.a aVar4 = com.google.android.libraries.navigation.internal.db.a.TRAFFIC;
                    this.f36728x = cVar.b(aVar4);
                    ((com.google.android.libraries.navigation.internal.db.c) this.f36719o.a()).c(aVar4, false);
                } else if (!k(aVar) && aVar2 != null && k(aVar2) && this.f36728x) {
                    com.google.android.libraries.navigation.internal.db.c cVar2 = (com.google.android.libraries.navigation.internal.db.c) this.f36719o.a();
                    com.google.android.libraries.navigation.internal.db.a aVar5 = com.google.android.libraries.navigation.internal.db.a.TRAFFIC;
                    if (!cVar2.b(aVar5)) {
                        ((com.google.android.libraries.navigation.internal.db.c) this.f36719o.a()).c(aVar5, this.f36728x);
                    }
                }
                boolean z11 = aVar2 != null && aVar2.c();
                boolean z12 = aVar2 == null || !z11;
                boolean z13 = (aVar2 != null && z11 && aVar.f36740j == aVar2.f36740j) ? false : true;
                boolean z14 = aVar2 == null || aVar.f36739i != aVar2.f36739i;
                boolean z15 = (aVar2 != null && z11 && aVar.f23977d == aVar2.f23977d) ? false : true;
                boolean z16 = (aVar2 != null && z11 && am.a(aVar.f23978e, aVar2.f23978e)) ? false : true;
                boolean z17 = (aVar2 != null && z11 && aVar.f23980g == aVar2.f23980g) ? false : true;
                boolean z18 = aVar2 == null || aVar.f23976c.f36630a != aVar2.f23976c.f36630a;
                com.google.android.libraries.navigation.internal.sn.h hVar4 = aVar.f36738h;
                if (z11) {
                    if (hVar4 != null && aVar2 != null && (hVar3 = aVar2.f36738h) != null) {
                        z6 = hVar4.c().f34054b != hVar3.c().f34054b || (ht.i(hVar4.b().b(), hVar3.b().b()) ^ true);
                    }
                }
                boolean z19 = !am.a(j(hVar4), this.f36727w);
                if (z6 || z12 || z13 || z19 || z14 || z15 || z16 || z17 || z18) {
                    if (!ay().c() || (hVar = aVar.f36738h) == null) {
                        dVar = dVarB;
                    } else {
                        be beVarB = hVar.b();
                        com.google.android.libraries.navigation.internal.ej.d dVar2 = aVar.f23978e;
                        com.google.android.libraries.navigation.internal.ej.d dVar3 = com.google.android.libraries.navigation.internal.ej.d.NO_SEARCH;
                        com.google.android.libraries.navigation.internal.ej.g gVar = aVar.f23977d;
                        al alVarB = aVar.b();
                        al alVar = al.WALK;
                        boolean z20 = ((alVarB == alVar && ((com.google.android.libraries.navigation.internal.aef.al) this.f36716k.a()).f16367d) || aVar.f23980g) ? false : true;
                        an anVar2 = com.google.android.libraries.navigation.internal.ya.a.f39427a;
                        try {
                            if (gVar != null) {
                                beVarB = ((com.google.android.libraries.navigation.internal.ej.b) gVar).f23954a;
                                z7 = ((com.google.android.libraries.navigation.internal.ej.b) gVar).f23958e;
                                anVar = ((com.google.android.libraries.navigation.internal.ej.b) gVar).f23959f;
                            } else {
                                anVar = anVar2;
                                if (dVar2 != dVar3) {
                                    z7 = true;
                                    z8 = false;
                                } else {
                                    z7 = true;
                                }
                                if (beVarB.k()) {
                                    erVarG = beVarB.f().G();
                                } else {
                                    int i7 = er.f39868d;
                                    erVarG = lr.f40142a;
                                }
                                if (gVar != null) {
                                    eVar = ((com.google.android.libraries.navigation.internal.ej.b) gVar).f23956c;
                                    anVar2 = ((com.google.android.libraries.navigation.internal.ej.b) gVar).f23957d;
                                } else if (hVar.f35873i) {
                                    eVar = com.google.android.libraries.navigation.internal.bw.e.NONE;
                                } else {
                                    eVar = com.google.android.libraries.navigation.internal.bw.e.FIRST_DESTINATION;
                                }
                                bn bnVar = aVar.f36740j;
                                dVar = dVarB;
                                dVarO = com.google.android.libraries.navigation.internal.bw.h.O();
                                dVarO.n();
                                dVarO.F();
                                dVarO.u(beVarB);
                                dVarO.C(com.google.android.libraries.navigation.internal.bt.d.f21233a);
                                dVarO.j();
                                dVarO.x(z20);
                                dVarO.y(z7);
                                dVarO.z(z8);
                                dVarO.m(erVarG);
                                dVarO.s(eVar);
                                dVarO.r(anVar2);
                                dVarO.q(true);
                                ((com.google.android.libraries.navigation.internal.bw.a) dVarO).f21333b = bnVar;
                                dVarO.p(true);
                                dVarO.k(this.f36724t);
                                dVarO.l(this.f36714i);
                                dVarO.v(true);
                                if (aVar.c() || aVar.f23980g || this.f36706a.v()) {
                                    z9 = false;
                                } else {
                                    z9 = true;
                                }
                                dVarO.A(z9);
                                if (aVar.b() == al.DRIVE) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                dVarO.B(z10);
                                Objects.requireNonNull(anVar);
                                ((com.google.android.libraries.navigation.internal.bw.a) dVarO).f21339h = anVar;
                                if (aVar.b() == alVar) {
                                    dVarO.E(false);
                                }
                                ap.UI_THREAD.f();
                                hVar2 = aVar.f36738h;
                                if (hVar2 != null) {
                                    if (hVar2.c() == null) {
                                        this.f36713h.a();
                                        org.joda.time.k.f();
                                    } else if (hVar2.f35872h) {
                                        cgVarY = hVar2.c().f34054b.y();
                                        if (cgVarY.n() != null) {
                                            com.google.android.libraries.navigation.internal.t.b bVar = this.f36721q;
                                            jVarM = cgVarY.m();
                                            com.google.android.libraries.geo.mapcore.api.model.z zVarZ = com.google.android.libraries.geo.mapcore.api.model.z.z(cgVarY.n());
                                            if (jVarM == null) {
                                                j7 = 0;
                                            } else {
                                                j7 = jVarM.f3756c;
                                            }
                                            com.google.android.libraries.navigation.internal.np.o oVarR = com.google.android.libraries.navigation.internal.np.p.r();
                                            oVarR.f(zVarZ.t());
                                            oVarR.b(j7);
                                            ((com.google.android.libraries.navigation.internal.s.g) bVar).e(oVarR.g());
                                        }
                                        aVar3 = this.f36729y;
                                        if (aVar3 != null) {
                                            boolean z21 = ((cq) aVar3.a()).f10112f;
                                        }
                                        if (aVar.f36745o) {
                                            aVar.b();
                                        }
                                    } else {
                                        this.f36713h.c(dVarO.G());
                                        org.joda.time.k.f();
                                    }
                                }
                            }
                            dVarO = com.google.android.libraries.navigation.internal.bw.h.O();
                            dVarO.n();
                            dVarO.F();
                            dVarO.u(beVarB);
                            dVarO.C(com.google.android.libraries.navigation.internal.bt.d.f21233a);
                            dVarO.j();
                            dVarO.x(z20);
                            dVarO.y(z7);
                            dVarO.z(z8);
                            dVarO.m(erVarG);
                            dVarO.s(eVar);
                            dVarO.r(anVar2);
                            dVarO.q(true);
                            ((com.google.android.libraries.navigation.internal.bw.a) dVarO).f21333b = bnVar;
                            dVarO.p(true);
                            dVarO.k(this.f36724t);
                            dVarO.l(this.f36714i);
                            dVarO.v(true);
                            if (aVar.c()) {
                                z9 = false;
                            } else {
                                z9 = false;
                            }
                            dVarO.A(z9);
                            if (aVar.b() == al.DRIVE) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            dVarO.B(z10);
                            Objects.requireNonNull(anVar);
                            ((com.google.android.libraries.navigation.internal.bw.a) dVarO).f21339h = anVar;
                            if (aVar.b() == alVar) {
                                dVarO.E(false);
                            }
                            ap.UI_THREAD.f();
                            hVar2 = aVar.f36738h;
                            if (hVar2 != null) {
                                if (hVar2.c() == null) {
                                    this.f36713h.a();
                                    org.joda.time.k.f();
                                } else if (hVar2.f35872h) {
                                    cgVarY = hVar2.c().f34054b.y();
                                    if (cgVarY.n() != null) {
                                        com.google.android.libraries.navigation.internal.t.b bVar2 = this.f36721q;
                                        jVarM = cgVarY.m();
                                        com.google.android.libraries.geo.mapcore.api.model.z zVarZ2 = com.google.android.libraries.geo.mapcore.api.model.z.z(cgVarY.n());
                                        if (jVarM == null) {
                                            j7 = 0;
                                        } else {
                                            j7 = jVarM.f3756c;
                                        }
                                        com.google.android.libraries.navigation.internal.np.o oVarR2 = com.google.android.libraries.navigation.internal.np.p.r();
                                        oVarR2.f(zVarZ2.t());
                                        oVarR2.b(j7);
                                        ((com.google.android.libraries.navigation.internal.s.g) bVar2).e(oVarR2.g());
                                    }
                                    aVar3 = this.f36729y;
                                    if (aVar3 != null) {
                                        boolean z22 = ((cq) aVar3.a()).f10112f;
                                    }
                                    if (aVar.f36745o) {
                                        aVar.b();
                                    }
                                } else {
                                    this.f36713h.c(dVarO.G());
                                    org.joda.time.k.f();
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            th = th;
                            if (dVar != null) {
                                throw th;
                            }
                            Trace.endSection();
                            throw th;
                        }
                        z8 = true;
                        if (beVarB.k()) {
                            erVarG = beVarB.f().G();
                        } else {
                            int i8 = er.f39868d;
                            erVarG = lr.f40142a;
                        }
                        if (gVar != null) {
                            eVar = ((com.google.android.libraries.navigation.internal.ej.b) gVar).f23956c;
                            anVar2 = ((com.google.android.libraries.navigation.internal.ej.b) gVar).f23957d;
                        } else if (hVar.f35873i) {
                            eVar = com.google.android.libraries.navigation.internal.bw.e.NONE;
                        } else {
                            eVar = com.google.android.libraries.navigation.internal.bw.e.FIRST_DESTINATION;
                        }
                        bn bnVar2 = aVar.f36740j;
                        dVar = dVarB;
                    }
                    this.f36715j = aVar;
                    this.f36727w = j(hVar4);
                    if (aVar2 != null || z18) {
                        a();
                    }
                } else {
                    dVar = dVarB;
                    this.f36715j = aVar;
                    this.f36727w = j(hVar4);
                    if (aVar2 != null) {
                        a();
                    } else {
                        a();
                    }
                }
            } else {
                if (k(aVar) && this.f36728x) {
                    com.google.android.libraries.navigation.internal.db.c cVar3 = (com.google.android.libraries.navigation.internal.db.c) this.f36719o.a();
                    com.google.android.libraries.navigation.internal.db.a aVar6 = com.google.android.libraries.navigation.internal.db.a.TRAFFIC;
                    if (!cVar3.b(aVar6)) {
                        ((com.google.android.libraries.navigation.internal.db.c) this.f36719o.a()).c(aVar6, this.f36728x);
                    }
                }
                dVar = dVarB;
            }
            if (dVar != null) {
                Trace.endSection();
            }
        } catch (Throwable th5) {
            th = th5;
            dVar = dVarB;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.to.q, com.google.android.libraries.navigation.internal.to.c
    public final void e() {
        this.f36720p.f36692a = null;
        com.google.android.libraries.navigation.internal.tp.a aVar = this.f36715j;
        if (aVar != null && k(aVar) && this.f36728x) {
            com.google.android.libraries.navigation.internal.db.c cVar = (com.google.android.libraries.navigation.internal.db.c) this.f36719o.a();
            com.google.android.libraries.navigation.internal.db.a aVar2 = com.google.android.libraries.navigation.internal.db.a.TRAFFIC;
            if (!cVar.b(aVar2)) {
                ((com.google.android.libraries.navigation.internal.db.c) this.f36719o.a()).c(aVar2, this.f36728x);
            }
        }
        super.e();
    }
}
