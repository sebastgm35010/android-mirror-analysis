package com.google.android.libraries.navigation.internal.th;

import android.content.res.Resources;
import android.graphics.Point;
import androidx.tracing.Trace;
import com.google.android.libraries.geo.mapcore.api.model.au;
import com.google.android.libraries.geo.mapcore.api.model.r;
import com.google.android.libraries.navigation.internal.acv.al;
import com.google.android.libraries.navigation.internal.bs.bn;
import com.google.android.libraries.navigation.internal.oj.x;
import com.google.android.libraries.navigation.internal.oq.s;
import com.google.android.libraries.navigation.internal.ti.q;
import com.google.android.libraries.navigation.internal.to.t;
import com.google.android.libraries.navigation.internal.wf.bp;
import com.google.android.libraries.navigation.internal.ya.am;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.jy;
import com.google.android.libraries.navigation.internal.yc.lr;
import java.util.EnumMap;
import java.util.Optional;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class m extends e implements n, com.google.android.libraries.navigation.internal.oq.p {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final EnumMap f36577w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final EnumMap f36578x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final EnumMap f36579y;
    private final x A;
    private boolean B;
    private com.google.android.libraries.navigation.internal.rg.b C;
    private com.google.android.libraries.navigation.internal.rg.b[] D;
    private bn E;
    private com.google.android.libraries.navigation.internal.ti.o F;
    private final boolean G;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final boolean f36580z;

    static {
        EnumMap enumMapH = jy.h(al.class);
        f36577w = enumMapH;
        al alVar = al.DRIVE;
        Float fValueOf = Float.valueOf(50000.0f);
        enumMapH.put(alVar, fValueOf);
        al alVar2 = al.TAXICAB;
        enumMapH.put(alVar2, fValueOf);
        al alVar3 = al.TWO_WHEELER;
        enumMapH.put(alVar3, fValueOf);
        al alVar4 = al.BICYCLE;
        enumMapH.put(alVar4, Float.valueOf(12000.0f));
        al alVar5 = al.WALK;
        enumMapH.put(alVar5, Float.valueOf(3000.0f));
        EnumMap enumMapH2 = jy.h(al.class);
        f36578x = enumMapH2;
        Float fValueOf2 = Float.valueOf(250.0f);
        enumMapH2.put(alVar, fValueOf2);
        enumMapH2.put(alVar2, fValueOf2);
        enumMapH2.put(alVar3, fValueOf2);
        enumMapH2.put(alVar4, Float.valueOf(100.0f));
        enumMapH2.put(alVar5, Float.valueOf(50.0f));
        EnumMap enumMapH3 = jy.h(al.class);
        f36579y = enumMapH3;
        Float fValueOf3 = Float.valueOf(2500.0f);
        enumMapH3.put(alVar, fValueOf3);
        enumMapH3.put(alVar2, fValueOf3);
        enumMapH3.put(alVar3, fValueOf3);
        enumMapH3.put(alVar4, Float.valueOf(1000.0f));
        enumMapH3.put(alVar5, Float.valueOf(500.0f));
    }

    public m(com.google.android.libraries.navigation.internal.tj.b bVar, com.google.android.libraries.navigation.internal.ti.f fVar, com.google.android.libraries.navigation.internal.gk.d dVar, com.google.android.libraries.navigation.internal.jp.h hVar, com.google.android.libraries.navigation.internal.my.a aVar, Resources resources, com.google.android.libraries.navigation.internal.no.i iVar, Optional optional, com.google.android.libraries.navigation.internal.q.a aVar2, t tVar, com.google.android.libraries.navigation.internal.dz.c cVar, Executor executor, s sVar, com.google.android.libraries.navigation.internal.tl.d dVar2, float f7, com.google.android.libraries.navigation.internal.ti.t tVar2) {
        super(resources, iVar, optional, aVar2, cVar, executor, sVar, dVar2, tVar, fVar, dVar, hVar, com.google.android.libraries.navigation.internal.rl.f.GUIDED_NAV, f7, new d(), tVar2);
        this.C = null;
        this.D = new com.google.android.libraries.navigation.internal.rg.b[0];
        this.G = true;
        this.f36580z = true;
        this.A = new x(aVar);
    }

    static au B(float f7, com.google.android.libraries.navigation.internal.rg.b bVar) {
        au auVarD = bVar.d(f7);
        return auVarD == null ? bVar.f34054b.C() : auVarD;
    }

    @Override // com.google.android.libraries.navigation.internal.th.e
    protected final void A() {
        ar.q(this.F);
        throw null;
    }

    protected void C() {
        m();
    }

    @Override // com.google.android.libraries.navigation.internal.th.n
    public final void D() {
        this.f36527m = com.google.android.libraries.navigation.internal.ti.g.FREE_MOVEMENT;
        r();
    }

    protected boolean E(r rVar, boolean z6) {
        p();
        this.f36519e.isPresent();
        com.google.android.libraries.navigation.internal.oj.f fVar = new com.google.android.libraries.navigation.internal.oj.f(rVar, this.f36518d.d().f30062k, ((bp) this.f36520f).e());
        fVar.f29927a = true != z6 ? -1 : 0;
        fVar.f29928b = e.f36514a;
        w(fVar);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0034 A[Catch: all -> 0x001d, TryCatch #3 {all -> 0x001d, blocks: (B:3:0x0006, B:5:0x000b, B:7:0x000f, B:11:0x0021, B:13:0x0024, B:17:0x0034, B:19:0x003a, B:20:0x003f, B:22:0x0043, B:24:0x0053, B:26:0x005b, B:43:0x00bc, B:83:0x013f, B:82:0x013c, B:27:0x0081, B:29:0x0085, B:32:0x008b, B:34:0x009b, B:35:0x00a0, B:37:0x00a4, B:39:0x00b2, B:45:0x00c1, B:49:0x00da, B:51:0x00de, B:72:0x0127, B:53:0x00e4, B:55:0x00f0, B:59:0x00ff, B:60:0x0102, B:62:0x010c, B:65:0x0111, B:69:0x0117, B:71:0x011e, B:57:0x00f7, B:38:0x00ac, B:79:0x0137), top: B:96:0x0006, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x003a A[Catch: all -> 0x001d, TryCatch #3 {all -> 0x001d, blocks: (B:3:0x0006, B:5:0x000b, B:7:0x000f, B:11:0x0021, B:13:0x0024, B:17:0x0034, B:19:0x003a, B:20:0x003f, B:22:0x0043, B:24:0x0053, B:26:0x005b, B:43:0x00bc, B:83:0x013f, B:82:0x013c, B:27:0x0081, B:29:0x0085, B:32:0x008b, B:34:0x009b, B:35:0x00a0, B:37:0x00a4, B:39:0x00b2, B:45:0x00c1, B:49:0x00da, B:51:0x00de, B:72:0x0127, B:53:0x00e4, B:55:0x00f0, B:59:0x00ff, B:60:0x0102, B:62:0x010c, B:65:0x0111, B:69:0x0117, B:71:0x011e, B:57:0x00f7, B:38:0x00ac, B:79:0x0137), top: B:96:0x0006, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x005b A[Catch: all -> 0x001d, TRY_LEAVE, TryCatch #3 {all -> 0x001d, blocks: (B:3:0x0006, B:5:0x000b, B:7:0x000f, B:11:0x0021, B:13:0x0024, B:17:0x0034, B:19:0x003a, B:20:0x003f, B:22:0x0043, B:24:0x0053, B:26:0x005b, B:43:0x00bc, B:83:0x013f, B:82:0x013c, B:27:0x0081, B:29:0x0085, B:32:0x008b, B:34:0x009b, B:35:0x00a0, B:37:0x00a4, B:39:0x00b2, B:45:0x00c1, B:49:0x00da, B:51:0x00de, B:72:0x0127, B:53:0x00e4, B:55:0x00f0, B:59:0x00ff, B:60:0x0102, B:62:0x010c, B:65:0x0111, B:69:0x0117, B:71:0x011e, B:57:0x00f7, B:38:0x00ac, B:79:0x0137), top: B:96:0x0006, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0085 A[Catch: all -> 0x0088, TryCatch #1 {all -> 0x0088, blocks: (B:27:0x0081, B:29:0x0085, B:32:0x008b, B:34:0x009b, B:35:0x00a0, B:37:0x00a4, B:39:0x00b2, B:45:0x00c1, B:49:0x00da, B:51:0x00de, B:72:0x0127, B:53:0x00e4, B:55:0x00f0, B:59:0x00ff, B:60:0x0102, B:62:0x010c, B:65:0x0111, B:69:0x0117, B:71:0x011e, B:57:0x00f7, B:38:0x00ac), top: B:92:0x0081, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x009b A[Catch: all -> 0x0088, TryCatch #1 {all -> 0x0088, blocks: (B:27:0x0081, B:29:0x0085, B:32:0x008b, B:34:0x009b, B:35:0x00a0, B:37:0x00a4, B:39:0x00b2, B:45:0x00c1, B:49:0x00da, B:51:0x00de, B:72:0x0127, B:53:0x00e4, B:55:0x00f0, B:59:0x00ff, B:60:0x0102, B:62:0x010c, B:65:0x0111, B:69:0x0117, B:71:0x011e, B:57:0x00f7, B:38:0x00ac), top: B:92:0x0081, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00a4 A[Catch: all -> 0x0088, TryCatch #1 {all -> 0x0088, blocks: (B:27:0x0081, B:29:0x0085, B:32:0x008b, B:34:0x009b, B:35:0x00a0, B:37:0x00a4, B:39:0x00b2, B:45:0x00c1, B:49:0x00da, B:51:0x00de, B:72:0x0127, B:53:0x00e4, B:55:0x00f0, B:59:0x00ff, B:60:0x0102, B:62:0x010c, B:65:0x0111, B:69:0x0117, B:71:0x011e, B:57:0x00f7, B:38:0x00ac), top: B:92:0x0081, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00ac A[Catch: all -> 0x0088, TryCatch #1 {all -> 0x0088, blocks: (B:27:0x0081, B:29:0x0085, B:32:0x008b, B:34:0x009b, B:35:0x00a0, B:37:0x00a4, B:39:0x00b2, B:45:0x00c1, B:49:0x00da, B:51:0x00de, B:72:0x0127, B:53:0x00e4, B:55:0x00f0, B:59:0x00ff, B:60:0x0102, B:62:0x010c, B:65:0x0111, B:69:0x0117, B:71:0x011e, B:57:0x00f7, B:38:0x00ac), top: B:92:0x0081, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00b8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:43:0x00bc A[Catch: all -> 0x001d, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x001d, blocks: (B:3:0x0006, B:5:0x000b, B:7:0x000f, B:11:0x0021, B:13:0x0024, B:17:0x0034, B:19:0x003a, B:20:0x003f, B:22:0x0043, B:24:0x0053, B:26:0x005b, B:43:0x00bc, B:83:0x013f, B:82:0x013c, B:27:0x0081, B:29:0x0085, B:32:0x008b, B:34:0x009b, B:35:0x00a0, B:37:0x00a4, B:39:0x00b2, B:45:0x00c1, B:49:0x00da, B:51:0x00de, B:72:0x0127, B:53:0x00e4, B:55:0x00f0, B:59:0x00ff, B:60:0x0102, B:62:0x010c, B:65:0x0111, B:69:0x0117, B:71:0x011e, B:57:0x00f7, B:38:0x00ac, B:79:0x0137), top: B:96:0x0006, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00c1 A[Catch: all -> 0x0088, TRY_ENTER, TryCatch #1 {all -> 0x0088, blocks: (B:27:0x0081, B:29:0x0085, B:32:0x008b, B:34:0x009b, B:35:0x00a0, B:37:0x00a4, B:39:0x00b2, B:45:0x00c1, B:49:0x00da, B:51:0x00de, B:72:0x0127, B:53:0x00e4, B:55:0x00f0, B:59:0x00ff, B:60:0x0102, B:62:0x010c, B:65:0x0111, B:69:0x0117, B:71:0x011e, B:57:0x00f7, B:38:0x00ac), top: B:92:0x0081, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00d6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:53:0x00e4 A[Catch: all -> 0x0088, TryCatch #1 {all -> 0x0088, blocks: (B:27:0x0081, B:29:0x0085, B:32:0x008b, B:34:0x009b, B:35:0x00a0, B:37:0x00a4, B:39:0x00b2, B:45:0x00c1, B:49:0x00da, B:51:0x00de, B:72:0x0127, B:53:0x00e4, B:55:0x00f0, B:59:0x00ff, B:60:0x0102, B:62:0x010c, B:65:0x0111, B:69:0x0117, B:71:0x011e, B:57:0x00f7, B:38:0x00ac), top: B:92:0x0081, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00f0 A[Catch: all -> 0x0088, TryCatch #1 {all -> 0x0088, blocks: (B:27:0x0081, B:29:0x0085, B:32:0x008b, B:34:0x009b, B:35:0x00a0, B:37:0x00a4, B:39:0x00b2, B:45:0x00c1, B:49:0x00da, B:51:0x00de, B:72:0x0127, B:53:0x00e4, B:55:0x00f0, B:59:0x00ff, B:60:0x0102, B:62:0x010c, B:65:0x0111, B:69:0x0117, B:71:0x011e, B:57:0x00f7, B:38:0x00ac), top: B:92:0x0081, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00f5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:57:0x00f7 A[Catch: all -> 0x0088, TryCatch #1 {all -> 0x0088, blocks: (B:27:0x0081, B:29:0x0085, B:32:0x008b, B:34:0x009b, B:35:0x00a0, B:37:0x00a4, B:39:0x00b2, B:45:0x00c1, B:49:0x00da, B:51:0x00de, B:72:0x0127, B:53:0x00e4, B:55:0x00f0, B:59:0x00ff, B:60:0x0102, B:62:0x010c, B:65:0x0111, B:69:0x0117, B:71:0x011e, B:57:0x00f7, B:38:0x00ac), top: B:92:0x0081, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00ff A[Catch: all -> 0x0088, TryCatch #1 {all -> 0x0088, blocks: (B:27:0x0081, B:29:0x0085, B:32:0x008b, B:34:0x009b, B:35:0x00a0, B:37:0x00a4, B:39:0x00b2, B:45:0x00c1, B:49:0x00da, B:51:0x00de, B:72:0x0127, B:53:0x00e4, B:55:0x00f0, B:59:0x00ff, B:60:0x0102, B:62:0x010c, B:65:0x0111, B:69:0x0117, B:71:0x011e, B:57:0x00f7, B:38:0x00ac), top: B:92:0x0081, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x010c A[Catch: all -> 0x0088, TryCatch #1 {all -> 0x0088, blocks: (B:27:0x0081, B:29:0x0085, B:32:0x008b, B:34:0x009b, B:35:0x00a0, B:37:0x00a4, B:39:0x00b2, B:45:0x00c1, B:49:0x00da, B:51:0x00de, B:72:0x0127, B:53:0x00e4, B:55:0x00f0, B:59:0x00ff, B:60:0x0102, B:62:0x010c, B:65:0x0111, B:69:0x0117, B:71:0x011e, B:57:0x00f7, B:38:0x00ac), top: B:92:0x0081, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x011e A[Catch: all -> 0x0088, TryCatch #1 {all -> 0x0088, blocks: (B:27:0x0081, B:29:0x0085, B:32:0x008b, B:34:0x009b, B:35:0x00a0, B:37:0x00a4, B:39:0x00b2, B:45:0x00c1, B:49:0x00da, B:51:0x00de, B:72:0x0127, B:53:0x00e4, B:55:0x00f0, B:59:0x00ff, B:60:0x0102, B:62:0x010c, B:65:0x0111, B:69:0x0117, B:71:0x011e, B:57:0x00f7, B:38:0x00ac), top: B:92:0x0081, outer: #3 }] */
    @Override // com.google.android.libraries.navigation.internal.to.s
    public final void aE(com.google.android.libraries.navigation.internal.tp.a aVar, com.google.android.libraries.navigation.internal.tp.a aVar2) {
        com.google.android.libraries.navigation.internal.ti.k kVar;
        boolean z6;
        boolean z7;
        com.google.android.libraries.navigation.internal.di.o oVar;
        com.google.android.libraries.navigation.internal.nk.d dVarB;
        com.google.android.libraries.navigation.internal.ti.g gVar;
        boolean zB;
        com.google.android.libraries.navigation.internal.ti.g gVar2;
        com.google.android.libraries.navigation.internal.ti.g gVar3;
        com.google.android.libraries.navigation.internal.ti.g gVar4;
        r rVarN;
        com.google.android.libraries.navigation.internal.nk.d dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("NavigationCameraController.onNavigationUiStateChanged");
        try {
            com.google.android.libraries.navigation.internal.sn.h hVar = aVar.f36738h;
            boolean z8 = true;
            if (hVar == null) {
                if (aVar.f36742l != null) {
                    throw null;
                }
                C();
                ((com.google.android.libraries.navigation.internal.dy.k) this.f36522h).f23357g.m(true);
            } else if (aVar2 != null) {
                com.google.android.libraries.navigation.internal.sn.h hVar2 = aVar2.f36738h;
                boolean z9 = aVar.f23980g;
                boolean z10 = aVar2.f23980g;
                com.google.android.libraries.navigation.internal.ti.k kVar2 = aVar.f23976c;
                com.google.android.libraries.navigation.internal.ti.k kVar3 = aVar2.f23976c;
                if (hVar != hVar2 || z9 != z10 || kVar2 != kVar3) {
                    kVar = aVar.f23976c;
                    z6 = kVar instanceof com.google.android.libraries.navigation.internal.ti.o;
                    if (z6) {
                        this.F = (com.google.android.libraries.navigation.internal.ti.o) kVar;
                    }
                    if (hVar.f35872h || (rVarN = hVar.c().f34054b.y().n()) == null || !E(rVarN, kVar.f36633d)) {
                        this.C = hVar.c();
                        this.D = hVar.g();
                        al alVar = this.C.f34054b.f20980h;
                        this.f36531q = alVar;
                        this.B = hVar.f35870f;
                        this.E = aVar.f36740j;
                        z7 = aVar.f23980g;
                        oVar = hVar.f35853a;
                        dVarB = com.google.android.libraries.navigation.internal.nk.e.b("AbstractCameraController.updateInternalState");
                        try {
                            this.f36531q = alVar;
                            if (oVar != null) {
                                this.f36532r = oVar;
                            }
                            u(alVar);
                            ((com.google.android.libraries.navigation.internal.dy.k) this.f36522h).f23357g.x();
                            if (kVar instanceof com.google.android.libraries.navigation.internal.ti.p) {
                                this.f36525k = (com.google.android.libraries.navigation.internal.ti.p) kVar;
                            }
                            if (kVar instanceof q) {
                                this.f36524j = ((q) kVar).f36636f;
                            } else {
                                int i7 = er.f39868d;
                                this.f36524j = lr.f40142a;
                            }
                            gVar = kVar.f36630a;
                            if (gVar == com.google.android.libraries.navigation.internal.ti.g.INSPECT_POINT_ON_ROUTE || z6) {
                                zB = gVar.b();
                                boolean z11 = !am.a(kVar.d(), this.f36533s);
                                gVar2 = this.f36527m;
                                gVar3 = kVar.f36630a;
                                if (gVar2 == gVar3 || ((zB && z11) || this.f36534t != z7 || this.f36529o != kVar.f36634e)) {
                                    this.f36527m = gVar3;
                                    this.f36529o = kVar.f36634e;
                                    this.f36534t = z7;
                                    gVar4 = com.google.android.libraries.navigation.internal.ti.g.FOLLOWING;
                                    if (z7) {
                                        this.f36533s = e.f36516c;
                                    } else if (zB) {
                                        this.f36533s = kVar.d();
                                    }
                                    if (gVar3 != gVar4) {
                                        m();
                                    }
                                    com.google.android.libraries.navigation.internal.dz.i iVar = ((com.google.android.libraries.navigation.internal.dy.k) this.f36522h).f23357g;
                                    if (!this.f36534t && this.f36527m == gVar4 && this.f36535u) {
                                        z8 = false;
                                    }
                                    iVar.m(z8);
                                    if (this.f36534t) {
                                        ((com.google.android.libraries.navigation.internal.dy.k) this.f36522h).f23357g.w();
                                    }
                                }
                                super.k(kVar.f36633d);
                                if (dVarB != null) {
                                    Trace.endSection();
                                }
                            } else if (dVarB != null) {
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
                    }
                }
            } else {
                kVar = aVar.f23976c;
                z6 = kVar instanceof com.google.android.libraries.navigation.internal.ti.o;
                if (z6) {
                    this.F = (com.google.android.libraries.navigation.internal.ti.o) kVar;
                }
                if (hVar.f35872h) {
                    this.C = hVar.c();
                    this.D = hVar.g();
                    al alVar2 = this.C.f34054b.f20980h;
                    this.f36531q = alVar2;
                    this.B = hVar.f35870f;
                    this.E = aVar.f36740j;
                    z7 = aVar.f23980g;
                    oVar = hVar.f35853a;
                    dVarB = com.google.android.libraries.navigation.internal.nk.e.b("AbstractCameraController.updateInternalState");
                    this.f36531q = alVar2;
                    if (oVar != null) {
                        this.f36532r = oVar;
                    }
                    u(alVar2);
                    ((com.google.android.libraries.navigation.internal.dy.k) this.f36522h).f23357g.x();
                    if (kVar instanceof com.google.android.libraries.navigation.internal.ti.p) {
                        this.f36525k = (com.google.android.libraries.navigation.internal.ti.p) kVar;
                    }
                    if (kVar instanceof q) {
                        this.f36524j = ((q) kVar).f36636f;
                    } else {
                        int i8 = er.f39868d;
                        this.f36524j = lr.f40142a;
                    }
                    gVar = kVar.f36630a;
                    if (gVar == com.google.android.libraries.navigation.internal.ti.g.INSPECT_POINT_ON_ROUTE) {
                        zB = gVar.b();
                        boolean z12 = !am.a(kVar.d(), this.f36533s);
                        gVar2 = this.f36527m;
                        gVar3 = kVar.f36630a;
                        if (gVar2 == gVar3) {
                            this.f36527m = gVar3;
                            this.f36529o = kVar.f36634e;
                            this.f36534t = z7;
                            gVar4 = com.google.android.libraries.navigation.internal.ti.g.FOLLOWING;
                            if (z7) {
                                this.f36533s = e.f36516c;
                            } else if (zB) {
                                this.f36533s = kVar.d();
                            }
                            if (gVar3 != gVar4) {
                                m();
                            }
                            com.google.android.libraries.navigation.internal.dz.i iVar2 = ((com.google.android.libraries.navigation.internal.dy.k) this.f36522h).f23357g;
                            if (!this.f36534t) {
                                z8 = false;
                            }
                            iVar2.m(z8);
                            if (this.f36534t) {
                                ((com.google.android.libraries.navigation.internal.dy.k) this.f36522h).f23357g.w();
                            }
                        } else {
                            this.f36527m = gVar3;
                            this.f36529o = kVar.f36634e;
                            this.f36534t = z7;
                            gVar4 = com.google.android.libraries.navigation.internal.ti.g.FOLLOWING;
                            if (z7) {
                                this.f36533s = e.f36516c;
                            } else if (zB) {
                                this.f36533s = kVar.d();
                            }
                            if (gVar3 != gVar4) {
                                m();
                            }
                            com.google.android.libraries.navigation.internal.dz.i iVar3 = ((com.google.android.libraries.navigation.internal.dy.k) this.f36522h).f23357g;
                            if (!this.f36534t) {
                                z8 = false;
                            }
                            iVar3.m(z8);
                            if (this.f36534t) {
                                ((com.google.android.libraries.navigation.internal.dy.k) this.f36522h).f23357g.w();
                            }
                        }
                        super.k(kVar.f36633d);
                        if (dVarB != null) {
                            Trace.endSection();
                        }
                    } else {
                        zB = gVar.b();
                        boolean z13 = !am.a(kVar.d(), this.f36533s);
                        gVar2 = this.f36527m;
                        gVar3 = kVar.f36630a;
                        if (gVar2 == gVar3) {
                            this.f36527m = gVar3;
                            this.f36529o = kVar.f36634e;
                            this.f36534t = z7;
                            gVar4 = com.google.android.libraries.navigation.internal.ti.g.FOLLOWING;
                            if (z7) {
                                this.f36533s = e.f36516c;
                            } else if (zB) {
                                this.f36533s = kVar.d();
                            }
                            if (gVar3 != gVar4) {
                                m();
                            }
                            com.google.android.libraries.navigation.internal.dz.i iVar4 = ((com.google.android.libraries.navigation.internal.dy.k) this.f36522h).f23357g;
                            if (!this.f36534t) {
                                z8 = false;
                            }
                            iVar4.m(z8);
                            if (this.f36534t) {
                                ((com.google.android.libraries.navigation.internal.dy.k) this.f36522h).f23357g.w();
                            }
                        } else {
                            this.f36527m = gVar3;
                            this.f36529o = kVar.f36634e;
                            this.f36534t = z7;
                            gVar4 = com.google.android.libraries.navigation.internal.ti.g.FOLLOWING;
                            if (z7) {
                                this.f36533s = e.f36516c;
                            } else if (zB) {
                                this.f36533s = kVar.d();
                            }
                            if (gVar3 != gVar4) {
                                m();
                            }
                            com.google.android.libraries.navigation.internal.dz.i iVar5 = ((com.google.android.libraries.navigation.internal.dy.k) this.f36522h).f23357g;
                            if (!this.f36534t) {
                                z8 = false;
                            }
                            iVar5.m(z8);
                            if (this.f36534t) {
                                ((com.google.android.libraries.navigation.internal.dy.k) this.f36522h).f23357g.w();
                            }
                        }
                        super.k(kVar.f36633d);
                        if (dVarB != null) {
                            Trace.endSection();
                        }
                    }
                } else {
                    this.C = hVar.c();
                    this.D = hVar.g();
                    al alVar3 = this.C.f34054b.f20980h;
                    this.f36531q = alVar3;
                    this.B = hVar.f35870f;
                    this.E = aVar.f36740j;
                    z7 = aVar.f23980g;
                    oVar = hVar.f35853a;
                    dVarB = com.google.android.libraries.navigation.internal.nk.e.b("AbstractCameraController.updateInternalState");
                    this.f36531q = alVar3;
                    if (oVar != null) {
                        this.f36532r = oVar;
                    }
                    u(alVar3);
                    ((com.google.android.libraries.navigation.internal.dy.k) this.f36522h).f23357g.x();
                    if (kVar instanceof com.google.android.libraries.navigation.internal.ti.p) {
                        this.f36525k = (com.google.android.libraries.navigation.internal.ti.p) kVar;
                    }
                    if (kVar instanceof q) {
                        this.f36524j = ((q) kVar).f36636f;
                    } else {
                        int i9 = er.f39868d;
                        this.f36524j = lr.f40142a;
                    }
                    gVar = kVar.f36630a;
                    if (gVar == com.google.android.libraries.navigation.internal.ti.g.INSPECT_POINT_ON_ROUTE) {
                        zB = gVar.b();
                        boolean z14 = !am.a(kVar.d(), this.f36533s);
                        gVar2 = this.f36527m;
                        gVar3 = kVar.f36630a;
                        if (gVar2 == gVar3) {
                            this.f36527m = gVar3;
                            this.f36529o = kVar.f36634e;
                            this.f36534t = z7;
                            gVar4 = com.google.android.libraries.navigation.internal.ti.g.FOLLOWING;
                            if (z7) {
                                this.f36533s = e.f36516c;
                            } else if (zB) {
                                this.f36533s = kVar.d();
                            }
                            if (gVar3 != gVar4) {
                                m();
                            }
                            com.google.android.libraries.navigation.internal.dz.i iVar6 = ((com.google.android.libraries.navigation.internal.dy.k) this.f36522h).f23357g;
                            if (!this.f36534t) {
                                z8 = false;
                            }
                            iVar6.m(z8);
                            if (this.f36534t) {
                                ((com.google.android.libraries.navigation.internal.dy.k) this.f36522h).f23357g.w();
                            }
                        } else {
                            this.f36527m = gVar3;
                            this.f36529o = kVar.f36634e;
                            this.f36534t = z7;
                            gVar4 = com.google.android.libraries.navigation.internal.ti.g.FOLLOWING;
                            if (z7) {
                                this.f36533s = e.f36516c;
                            } else if (zB) {
                                this.f36533s = kVar.d();
                            }
                            if (gVar3 != gVar4) {
                                m();
                            }
                            com.google.android.libraries.navigation.internal.dz.i iVar7 = ((com.google.android.libraries.navigation.internal.dy.k) this.f36522h).f23357g;
                            if (!this.f36534t) {
                                z8 = false;
                            }
                            iVar7.m(z8);
                            if (this.f36534t) {
                                ((com.google.android.libraries.navigation.internal.dy.k) this.f36522h).f23357g.w();
                            }
                        }
                        super.k(kVar.f36633d);
                        if (dVarB != null) {
                            Trace.endSection();
                        }
                    } else {
                        zB = gVar.b();
                        boolean z15 = !am.a(kVar.d(), this.f36533s);
                        gVar2 = this.f36527m;
                        gVar3 = kVar.f36630a;
                        if (gVar2 == gVar3) {
                            this.f36527m = gVar3;
                            this.f36529o = kVar.f36634e;
                            this.f36534t = z7;
                            gVar4 = com.google.android.libraries.navigation.internal.ti.g.FOLLOWING;
                            if (z7) {
                                this.f36533s = e.f36516c;
                            } else if (zB) {
                                this.f36533s = kVar.d();
                            }
                            if (gVar3 != gVar4) {
                                m();
                            }
                            com.google.android.libraries.navigation.internal.dz.i iVar8 = ((com.google.android.libraries.navigation.internal.dy.k) this.f36522h).f23357g;
                            if (!this.f36534t) {
                                z8 = false;
                            }
                            iVar8.m(z8);
                            if (this.f36534t) {
                                ((com.google.android.libraries.navigation.internal.dy.k) this.f36522h).f23357g.w();
                            }
                        } else {
                            this.f36527m = gVar3;
                            this.f36529o = kVar.f36634e;
                            this.f36534t = z7;
                            gVar4 = com.google.android.libraries.navigation.internal.ti.g.FOLLOWING;
                            if (z7) {
                                this.f36533s = e.f36516c;
                            } else if (zB) {
                                this.f36533s = kVar.d();
                            }
                            if (gVar3 != gVar4) {
                                m();
                            }
                            com.google.android.libraries.navigation.internal.dz.i iVar9 = ((com.google.android.libraries.navigation.internal.dy.k) this.f36522h).f23357g;
                            if (!this.f36534t) {
                                z8 = false;
                            }
                            iVar9.m(z8);
                            if (this.f36534t) {
                                ((com.google.android.libraries.navigation.internal.dy.k) this.f36522h).f23357g.w();
                            }
                        }
                        super.k(kVar.f36633d);
                        if (dVarB != null) {
                            Trace.endSection();
                        }
                    }
                }
            }
            if (dVarB2 != null) {
                Trace.endSection();
            }
        } catch (Throwable th3) {
            if (dVarB2 != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
            }
            throw th3;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.th.e
    protected com.google.android.libraries.navigation.internal.ti.n l(boolean z6) {
        if (this.f36532r == null) {
            return com.google.android.libraries.navigation.internal.ti.n.f36635b;
        }
        Point pointA = this.f36520f.a();
        com.google.android.libraries.navigation.internal.ti.l lVarJ = j();
        com.google.android.libraries.navigation.internal.di.o oVar = this.f36532r;
        com.google.android.libraries.navigation.internal.rg.b bVar = this.C;
        com.google.android.libraries.navigation.internal.ti.n nVarB = lVarJ.b(oVar, bVar != null ? bVar.f34055c : null, bVar, ((bp) this.f36520f).e(), this.f36533s, pointA.x, pointA.y, this.f36521g.getDisplayMetrics().density);
        com.google.android.libraries.navigation.internal.ol.i iVar = ((com.google.android.libraries.navigation.internal.ti.d) nVarB).f36611a;
        iVar.a(this.f36532r.p(), this.f36532r.f());
        this.f36522h.f(iVar, z6);
        return nVarB;
    }

    @Override // com.google.android.libraries.navigation.internal.th.e
    protected final void s(boolean z6) {
        er erVarG;
        com.google.android.libraries.navigation.internal.rg.b[] bVarArr;
        Float f7 = (Float) f36577w.get(this.f36531q);
        float fFloatValue = f7 != null ? f7.floatValue() : -1.0f;
        if (this.f36532r == null || (bVarArr = this.D) == null || bVarArr.length == 0 || this.B) {
            int i7 = er.f39868d;
            erVarG = lr.f40142a;
        } else {
            em emVar = new em();
            for (com.google.android.libraries.navigation.internal.rg.b bVar : this.D) {
                emVar.h(B(fFloatValue, bVar));
            }
            erVarG = emVar.g();
        }
        com.google.android.libraries.navigation.internal.ol.d dVarB = b(true, erVarG);
        if (dVarB != null) {
            x(z6, dVarB, e.f36514a);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.th.e
    protected final void t(boolean z6) {
        bn bnVar = this.E;
        ar.q(bnVar);
        Point pointA = this.f36520f.a();
        super.y(j().a(bnVar, ((bp) this.f36520f).e(), pointA.x, pointA.y), true != z6 ? -1 : 0, null);
    }
}
