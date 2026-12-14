package com.google.android.libraries.geo.mapcore.renderer;

import android.content.Context;
import android.content.res.Resources;
import android.opengl.GLES20;
import android.os.Process;
import android.view.accessibility.AccessibilityManager;
import androidx.tracing.Trace;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.google.android.libraries.navigation.internal.yc.nk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import net.easyconn.carman.common.httpapi.HttpUrlConnectionApi;

/* JADX INFO: loaded from: classes4.dex */
public final class ax implements bt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Comparator f4545a = new at();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Comparator f4546b = new au();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Comparator f4547c = new av();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Comparator f4548d = new aw();
    public AccessibilityManager A;
    public AccessibilityManager.AccessibilityStateChangeListener B;
    private final long C;
    private final Set D;
    private Set E;
    private Set F;
    private final List G;
    private final CopyOnWriteArraySet H;
    private final CopyOnWriteArraySet I;
    private final ee J;
    private final ee K;
    private final dd L;
    private final ee M;
    private final ee N;
    private final dd O;
    private final ee P;
    private final ee Q;
    private final ee R;
    private final ee S;
    private final ee T;
    private final ee U;
    private final dd V;
    private final ee W;
    private final com.google.android.libraries.navigation.internal.yc.er X;
    private Runnable Y;
    private Runnable Z;
    private final AtomicBoolean aa;
    private final com.google.android.libraries.navigation.internal.nh.p ab;
    private LabelRenderer ac;
    private int ad;
    private de ae;
    private l af;
    private final n ag;
    private com.google.android.libraries.navigation.internal.yc.er ah;
    private bs ai;
    private final AtomicBoolean aj;
    private final FrameTimeOverlay ak;
    private boolean al;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final an f4549e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile cv f4550f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.yc.er f4551g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CopyOnWriteArraySet f4552h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ee f4553i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dd f4554j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public dy f4555k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public w f4556l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final em f4557m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final em f4558n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final em f4559o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f4560p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public dm f4561q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final br f4562r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.kc.b f4563s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public eg f4564t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f4565u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final List f4566v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public List f4567w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final az f4568x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.my.a f4569y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public String f4570z;

    /* JADX WARN: Code duplicated, block: B:72:0x0266 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x0276 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:? A[Catch: all -> 0x0251, SYNTHETIC, TRY_LEAVE, TryCatch #1 {all -> 0x0251, blocks: (B:41:0x024d, B:58:0x026f, B:57:0x026c, B:53:0x0266), top: B:67:0x008d, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:83:? A[SYNTHETIC] */
    public ax(Context context, com.google.android.libraries.navigation.internal.kc.b bVar, com.google.android.libraries.navigation.internal.my.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, Resources resources) throws Throwable {
        com.google.android.libraries.navigation.internal.nk.d dVar;
        Throwable th;
        com.google.android.libraries.navigation.internal.nk.a aVar3;
        Throwable th2;
        br brVar = new br(context.getResources(), ((com.google.android.libraries.navigation.internal.nv.l) aVar2.a()).a());
        this.D = new HashSet();
        this.E = new LinkedHashSet();
        this.F = new HashSet();
        this.G = new ArrayList();
        int i7 = com.google.android.libraries.navigation.internal.yc.er.f39868d;
        com.google.android.libraries.navigation.internal.yc.er erVar = lr.f40142a;
        this.f4551g = erVar;
        this.f4552h = new CopyOnWriteArraySet();
        this.H = new CopyOnWriteArraySet();
        this.I = new CopyOnWriteArraySet();
        this.f4560p = true;
        this.aa = new AtomicBoolean(true);
        this.ab = new com.google.android.libraries.navigation.internal.nh.p(Boolean.TRUE);
        this.ag = new n();
        this.ai = bs.f4679a;
        this.f4568x = new az(false);
        this.aj = new AtomicBoolean(false);
        this.f4570z = "";
        this.B = null;
        this.al = false;
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("EntityRenderer");
        try {
            try {
                com.google.android.libraries.navigation.internal.nk.a aVarA = com.google.android.libraries.navigation.internal.nk.b.a("EntityRenderer");
                try {
                    this.f4562r = brVar;
                    this.f4563s = bVar;
                    this.f4569y = aVar;
                    AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
                    this.A = accessibilityManager;
                    try {
                        if (accessibilityManager != null) {
                            boolean z6 = accessibilityManager.isEnabled() || this.A.isTouchExplorationEnabled();
                            this.al = z6;
                            if (bVar != null) {
                                bVar.b(com.google.android.libraries.navigation.internal.kd.q.aA, z6);
                            }
                        } else {
                            this.al = false;
                            if (bVar != null) {
                                bVar.b(com.google.android.libraries.navigation.internal.kd.q.aA, false);
                            }
                        }
                        Comparator comparator = f4547c;
                        ee eeVar = new ee(comparator);
                        this.J = eeVar;
                        ee eeVar2 = new ee(comparator);
                        this.K = eeVar2;
                        dc dcVar = new dc() { // from class: com.google.android.libraries.geo.mapcore.renderer.ap
                            @Override // com.google.android.libraries.geo.mapcore.renderer.dc
                            public final int a(ak akVar) {
                                return akVar.h();
                            }
                        };
                        Comparator comparator2 = f4545a;
                        dd ddVar = new dd(22, dcVar, comparator2);
                        this.L = ddVar;
                        ee eeVar3 = new ee(comparator2);
                        this.M = eeVar3;
                        ee eeVar4 = new ee(com.umeng.analytics.pro.f.F);
                        this.N = eeVar4;
                        dd ddVar2 = new dd(cd.values().length, new dc() { // from class: com.google.android.libraries.geo.mapcore.renderer.aq
                            @Override // com.google.android.libraries.geo.mapcore.renderer.dc
                            public final int a(ak akVar) {
                                return akVar.i().b();
                            }
                        }, null);
                        this.O = ddVar2;
                        ee eeVar5 = new ee("transit");
                        this.P = eeVar5;
                        ee eeVar6 = new ee("bicycling");
                        this.Q = eeVar6;
                        Comparator comparator3 = f4546b;
                        ee eeVar7 = new ee(comparator3);
                        this.f4553i = eeVar7;
                        dVar = dVarB;
                        try {
                            Comparator comparator4 = f4548d;
                            ee eeVar8 = new ee(comparator4);
                            this.R = eeVar8;
                            aVar3 = aVarA;
                            try {
                                ee eeVar9 = new ee(comparator4);
                                this.S = eeVar9;
                                ee eeVar10 = new ee(comparator3);
                                this.T = eeVar10;
                                ee eeVar11 = new ee(comparator3);
                                this.U = eeVar11;
                                dd ddVar3 = new dd(22, new dc() { // from class: com.google.android.libraries.geo.mapcore.renderer.ar
                                    @Override // com.google.android.libraries.geo.mapcore.renderer.dc
                                    public final int a(ak akVar) {
                                        return akVar.h();
                                    }
                                }, comparator2);
                                this.V = ddVar3;
                                dd ddVar4 = new dd(cg.values().length, new dc() { // from class: com.google.android.libraries.geo.mapcore.renderer.as
                                    @Override // com.google.android.libraries.geo.mapcore.renderer.dc
                                    public final int a(ak akVar) {
                                        return akVar.i().b();
                                    }
                                }, comparator3);
                                this.f4554j = ddVar4;
                                ee eeVar12 = new ee(comparator4);
                                this.W = eeVar12;
                                this.X = com.google.android.libraries.navigation.internal.yc.er.u(eeVar, eeVar2, ddVar, eeVar3, eeVar4, ddVar2, eeVar5, eeVar6, eeVar7, eeVar8, eeVar9, eeVar10, eeVar11, ddVar3, ddVar4, eeVar12);
                                int i8 = ((double) context.getResources().getDisplayMetrics().density) > 2.0d ? 2 : 1;
                                boolean zC = ((com.google.android.libraries.navigation.internal.nv.l) aVar2.a()).C();
                                this.f4557m = new em("label_atlas_2", 2048, 256, 2, 4, 4, zC);
                                this.f4558n = new em("callout_atlas_2", i8 * 1024, i8 * 512, 2, 8, 32, zC);
                                boolean zD = ((com.google.android.libraries.navigation.internal.nv.l) aVar2.a()).D();
                                this.f4565u = zD;
                                if (zD) {
                                    this.f4559o = new em("area_atlas_2", 2048, 256, 2, 4, 4, zC);
                                } else {
                                    this.f4559o = null;
                                }
                                this.f4566v = new ArrayList();
                                this.ah = erVar;
                                this.f4567w = new ArrayList();
                                this.ak = null;
                                if (((com.google.android.libraries.navigation.internal.nv.l) aVar2.a()).j()) {
                                    this.f4549e = new ay();
                                } else {
                                    this.f4549e = new ao();
                                }
                                this.C = ((com.google.android.libraries.navigation.internal.nv.l) aVar2.a()).b() * 1000000;
                                if (aVar3 != null) {
                                    aVar3.close();
                                }
                                if (dVar != null) {
                                    Trace.endSection();
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                th2 = th;
                                if (aVar3 != null) {
                                    throw th2;
                                }
                                try {
                                    aVar3.close();
                                    throw th2;
                                } catch (Throwable th4) {
                                    th2.addSuppressed(th4);
                                    throw th2;
                                }
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            aVar3 = aVarA;
                        }
                    } catch (Throwable th6) {
                        th2 = th6;
                        aVar3 = aVarA;
                        dVar = dVarB;
                        if (aVar3 != null) {
                            throw th2;
                        }
                        aVar3.close();
                        throw th2;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    aVar3 = aVarA;
                    dVar = dVarB;
                }
            } catch (Throwable th8) {
                th = th8;
                dVar = dVarB;
                th = th;
                if (dVar != null) {
                    throw th;
                }
                try {
                    Trace.endSection();
                    throw th;
                } catch (Throwable th9) {
                    th.addSuppressed(th9);
                    throw th;
                }
            }
        } catch (Throwable th10) {
            th = th10;
            th = th;
            if (dVar != null) {
                throw th;
            }
            Trace.endSection();
            throw th;
        }
    }

    private final void A(boolean z6) {
        Runnable runnable;
        Runnable runnable2 = this.Y;
        if (runnable2 != null) {
            runnable2.run();
        }
        if (!z6 || (runnable = this.Z) == null) {
            return;
        }
        runnable.run();
    }

    private final synchronized com.google.android.libraries.navigation.internal.yc.er z() {
        return this.f4551g;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bt
    public final ax a() {
        return this;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bt
    public final br b() {
        return this.f4562r;
    }

    public final void c(ak akVar) {
        d(akVar, null);
    }

    public final void d(ak akVar, com.google.android.libraries.navigation.internal.nu.ar arVar) {
        an anVar = this.f4549e;
        boolean zE = anVar.e();
        anVar.b(akVar, arVar);
        A(zE);
    }

    public final synchronized void e(bx bxVar) {
        if (this.f4551g.contains(bxVar)) {
            return;
        }
        com.google.android.libraries.navigation.internal.yc.em emVar = new com.google.android.libraries.navigation.internal.yc.em();
        emVar.j(this.f4551g);
        emVar.h(bxVar);
        this.f4551g = emVar.g();
    }

    public final void f(Runnable runnable) {
        this.H.add(runnable);
    }

    /* JADX WARN: Code duplicated, block: B:1115:0x0a31 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1121:0x0935 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1150:0x0c4e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1152:0x0a51 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1154:0x0955 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1163:0x0c5a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1188:0x0a71 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1193:0x0975 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1203:0x0b7b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1219:0x0b8c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1224:0x0a91 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1228:0x0995 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1236:0x0b9d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1249:0x0ca6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1254:0x0bae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1260:0x0cb2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1265:0x09b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1303:0x09d5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1305:0x08d5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1334:0x09f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1336:0x08f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1350:0x0c06 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1362:0x0c12 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1364:0x0a15 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1366:0x0915 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1419:? A[Catch: all -> 0x08c0, SYNTHETIC, TRY_LEAVE, TryCatch #105 {all -> 0x08c0, blocks: (B:546:0x08bb, B:565:0x08de, B:564:0x08db, B:583:0x08fe, B:582:0x08fb, B:601:0x091e, B:600:0x091b, B:619:0x093e, B:618:0x093b, B:637:0x095e, B:636:0x095b, B:655:0x097e, B:654:0x097b, B:673:0x099e, B:672:0x099b, B:691:0x09be, B:690:0x09bb, B:709:0x09de, B:708:0x09db, B:727:0x09fe, B:726:0x09fb, B:745:0x0a1e, B:744:0x0a1b, B:761:0x0a3a, B:760:0x0a37, B:779:0x0a5a, B:778:0x0a57, B:797:0x0a7a, B:796:0x0a77, B:815:0x0a9a, B:814:0x0a97, B:756:0x0a31, B:614:0x0935, B:774:0x0a51, B:632:0x0955, B:792:0x0a71, B:650:0x0975, B:810:0x0a91, B:668:0x0995, B:686:0x09b5, B:704:0x09d5, B:560:0x08d5, B:722:0x09f5, B:578:0x08f5, B:740:0x0a15, B:596:0x0915), top: B:1277:0x0384, inners: #10, #13, #31, #32, #52, #55, #72, #74, #98, #120, #121, #139, #140, #155, #156 }] */
    /* JADX WARN: Code duplicated, block: B:1423:? A[Catch: all -> 0x08c0, SYNTHETIC, TRY_LEAVE, TryCatch #105 {all -> 0x08c0, blocks: (B:546:0x08bb, B:565:0x08de, B:564:0x08db, B:583:0x08fe, B:582:0x08fb, B:601:0x091e, B:600:0x091b, B:619:0x093e, B:618:0x093b, B:637:0x095e, B:636:0x095b, B:655:0x097e, B:654:0x097b, B:673:0x099e, B:672:0x099b, B:691:0x09be, B:690:0x09bb, B:709:0x09de, B:708:0x09db, B:727:0x09fe, B:726:0x09fb, B:745:0x0a1e, B:744:0x0a1b, B:761:0x0a3a, B:760:0x0a37, B:779:0x0a5a, B:778:0x0a57, B:797:0x0a7a, B:796:0x0a77, B:815:0x0a9a, B:814:0x0a97, B:756:0x0a31, B:614:0x0935, B:774:0x0a51, B:632:0x0955, B:792:0x0a71, B:650:0x0975, B:810:0x0a91, B:668:0x0995, B:686:0x09b5, B:704:0x09d5, B:560:0x08d5, B:722:0x09f5, B:578:0x08f5, B:740:0x0a15, B:596:0x0915), top: B:1277:0x0384, inners: #10, #13, #31, #32, #52, #55, #72, #74, #98, #120, #121, #139, #140, #155, #156 }] */
    /* JADX WARN: Code duplicated, block: B:1427:? A[Catch: all -> 0x08c0, SYNTHETIC, TRY_LEAVE, TryCatch #105 {all -> 0x08c0, blocks: (B:546:0x08bb, B:565:0x08de, B:564:0x08db, B:583:0x08fe, B:582:0x08fb, B:601:0x091e, B:600:0x091b, B:619:0x093e, B:618:0x093b, B:637:0x095e, B:636:0x095b, B:655:0x097e, B:654:0x097b, B:673:0x099e, B:672:0x099b, B:691:0x09be, B:690:0x09bb, B:709:0x09de, B:708:0x09db, B:727:0x09fe, B:726:0x09fb, B:745:0x0a1e, B:744:0x0a1b, B:761:0x0a3a, B:760:0x0a37, B:779:0x0a5a, B:778:0x0a57, B:797:0x0a7a, B:796:0x0a77, B:815:0x0a9a, B:814:0x0a97, B:756:0x0a31, B:614:0x0935, B:774:0x0a51, B:632:0x0955, B:792:0x0a71, B:650:0x0975, B:810:0x0a91, B:668:0x0995, B:686:0x09b5, B:704:0x09d5, B:560:0x08d5, B:722:0x09f5, B:578:0x08f5, B:740:0x0a15, B:596:0x0915), top: B:1277:0x0384, inners: #10, #13, #31, #32, #52, #55, #72, #74, #98, #120, #121, #139, #140, #155, #156 }] */
    /* JADX WARN: Code duplicated, block: B:1431:? A[Catch: all -> 0x08c0, SYNTHETIC, TRY_LEAVE, TryCatch #105 {all -> 0x08c0, blocks: (B:546:0x08bb, B:565:0x08de, B:564:0x08db, B:583:0x08fe, B:582:0x08fb, B:601:0x091e, B:600:0x091b, B:619:0x093e, B:618:0x093b, B:637:0x095e, B:636:0x095b, B:655:0x097e, B:654:0x097b, B:673:0x099e, B:672:0x099b, B:691:0x09be, B:690:0x09bb, B:709:0x09de, B:708:0x09db, B:727:0x09fe, B:726:0x09fb, B:745:0x0a1e, B:744:0x0a1b, B:761:0x0a3a, B:760:0x0a37, B:779:0x0a5a, B:778:0x0a57, B:797:0x0a7a, B:796:0x0a77, B:815:0x0a9a, B:814:0x0a97, B:756:0x0a31, B:614:0x0935, B:774:0x0a51, B:632:0x0955, B:792:0x0a71, B:650:0x0975, B:810:0x0a91, B:668:0x0995, B:686:0x09b5, B:704:0x09d5, B:560:0x08d5, B:722:0x09f5, B:578:0x08f5, B:740:0x0a15, B:596:0x0915), top: B:1277:0x0384, inners: #10, #13, #31, #32, #52, #55, #72, #74, #98, #120, #121, #139, #140, #155, #156 }] */
    /* JADX WARN: Code duplicated, block: B:1435:? A[Catch: all -> 0x08c0, SYNTHETIC, TRY_LEAVE, TryCatch #105 {all -> 0x08c0, blocks: (B:546:0x08bb, B:565:0x08de, B:564:0x08db, B:583:0x08fe, B:582:0x08fb, B:601:0x091e, B:600:0x091b, B:619:0x093e, B:618:0x093b, B:637:0x095e, B:636:0x095b, B:655:0x097e, B:654:0x097b, B:673:0x099e, B:672:0x099b, B:691:0x09be, B:690:0x09bb, B:709:0x09de, B:708:0x09db, B:727:0x09fe, B:726:0x09fb, B:745:0x0a1e, B:744:0x0a1b, B:761:0x0a3a, B:760:0x0a37, B:779:0x0a5a, B:778:0x0a57, B:797:0x0a7a, B:796:0x0a77, B:815:0x0a9a, B:814:0x0a97, B:756:0x0a31, B:614:0x0935, B:774:0x0a51, B:632:0x0955, B:792:0x0a71, B:650:0x0975, B:810:0x0a91, B:668:0x0995, B:686:0x09b5, B:704:0x09d5, B:560:0x08d5, B:722:0x09f5, B:578:0x08f5, B:740:0x0a15, B:596:0x0915), top: B:1277:0x0384, inners: #10, #13, #31, #32, #52, #55, #72, #74, #98, #120, #121, #139, #140, #155, #156 }] */
    /* JADX WARN: Code duplicated, block: B:1439:? A[Catch: all -> 0x08c0, SYNTHETIC, TRY_LEAVE, TryCatch #105 {all -> 0x08c0, blocks: (B:546:0x08bb, B:565:0x08de, B:564:0x08db, B:583:0x08fe, B:582:0x08fb, B:601:0x091e, B:600:0x091b, B:619:0x093e, B:618:0x093b, B:637:0x095e, B:636:0x095b, B:655:0x097e, B:654:0x097b, B:673:0x099e, B:672:0x099b, B:691:0x09be, B:690:0x09bb, B:709:0x09de, B:708:0x09db, B:727:0x09fe, B:726:0x09fb, B:745:0x0a1e, B:744:0x0a1b, B:761:0x0a3a, B:760:0x0a37, B:779:0x0a5a, B:778:0x0a57, B:797:0x0a7a, B:796:0x0a77, B:815:0x0a9a, B:814:0x0a97, B:756:0x0a31, B:614:0x0935, B:774:0x0a51, B:632:0x0955, B:792:0x0a71, B:650:0x0975, B:810:0x0a91, B:668:0x0995, B:686:0x09b5, B:704:0x09d5, B:560:0x08d5, B:722:0x09f5, B:578:0x08f5, B:740:0x0a15, B:596:0x0915), top: B:1277:0x0384, inners: #10, #13, #31, #32, #52, #55, #72, #74, #98, #120, #121, #139, #140, #155, #156 }] */
    /* JADX WARN: Code duplicated, block: B:1443:? A[Catch: all -> 0x08c0, SYNTHETIC, TRY_LEAVE, TryCatch #105 {all -> 0x08c0, blocks: (B:546:0x08bb, B:565:0x08de, B:564:0x08db, B:583:0x08fe, B:582:0x08fb, B:601:0x091e, B:600:0x091b, B:619:0x093e, B:618:0x093b, B:637:0x095e, B:636:0x095b, B:655:0x097e, B:654:0x097b, B:673:0x099e, B:672:0x099b, B:691:0x09be, B:690:0x09bb, B:709:0x09de, B:708:0x09db, B:727:0x09fe, B:726:0x09fb, B:745:0x0a1e, B:744:0x0a1b, B:761:0x0a3a, B:760:0x0a37, B:779:0x0a5a, B:778:0x0a57, B:797:0x0a7a, B:796:0x0a77, B:815:0x0a9a, B:814:0x0a97, B:756:0x0a31, B:614:0x0935, B:774:0x0a51, B:632:0x0955, B:792:0x0a71, B:650:0x0975, B:810:0x0a91, B:668:0x0995, B:686:0x09b5, B:704:0x09d5, B:560:0x08d5, B:722:0x09f5, B:578:0x08f5, B:740:0x0a15, B:596:0x0915), top: B:1277:0x0384, inners: #10, #13, #31, #32, #52, #55, #72, #74, #98, #120, #121, #139, #140, #155, #156 }] */
    /* JADX WARN: Code duplicated, block: B:1447:? A[Catch: all -> 0x08c0, SYNTHETIC, TRY_LEAVE, TryCatch #105 {all -> 0x08c0, blocks: (B:546:0x08bb, B:565:0x08de, B:564:0x08db, B:583:0x08fe, B:582:0x08fb, B:601:0x091e, B:600:0x091b, B:619:0x093e, B:618:0x093b, B:637:0x095e, B:636:0x095b, B:655:0x097e, B:654:0x097b, B:673:0x099e, B:672:0x099b, B:691:0x09be, B:690:0x09bb, B:709:0x09de, B:708:0x09db, B:727:0x09fe, B:726:0x09fb, B:745:0x0a1e, B:744:0x0a1b, B:761:0x0a3a, B:760:0x0a37, B:779:0x0a5a, B:778:0x0a57, B:797:0x0a7a, B:796:0x0a77, B:815:0x0a9a, B:814:0x0a97, B:756:0x0a31, B:614:0x0935, B:774:0x0a51, B:632:0x0955, B:792:0x0a71, B:650:0x0975, B:810:0x0a91, B:668:0x0995, B:686:0x09b5, B:704:0x09d5, B:560:0x08d5, B:722:0x09f5, B:578:0x08f5, B:740:0x0a15, B:596:0x0915), top: B:1277:0x0384, inners: #10, #13, #31, #32, #52, #55, #72, #74, #98, #120, #121, #139, #140, #155, #156 }] */
    /* JADX WARN: Code duplicated, block: B:1451:? A[Catch: all -> 0x08c0, SYNTHETIC, TRY_LEAVE, TryCatch #105 {all -> 0x08c0, blocks: (B:546:0x08bb, B:565:0x08de, B:564:0x08db, B:583:0x08fe, B:582:0x08fb, B:601:0x091e, B:600:0x091b, B:619:0x093e, B:618:0x093b, B:637:0x095e, B:636:0x095b, B:655:0x097e, B:654:0x097b, B:673:0x099e, B:672:0x099b, B:691:0x09be, B:690:0x09bb, B:709:0x09de, B:708:0x09db, B:727:0x09fe, B:726:0x09fb, B:745:0x0a1e, B:744:0x0a1b, B:761:0x0a3a, B:760:0x0a37, B:779:0x0a5a, B:778:0x0a57, B:797:0x0a7a, B:796:0x0a77, B:815:0x0a9a, B:814:0x0a97, B:756:0x0a31, B:614:0x0935, B:774:0x0a51, B:632:0x0955, B:792:0x0a71, B:650:0x0975, B:810:0x0a91, B:668:0x0995, B:686:0x09b5, B:704:0x09d5, B:560:0x08d5, B:722:0x09f5, B:578:0x08f5, B:740:0x0a15, B:596:0x0915), top: B:1277:0x0384, inners: #10, #13, #31, #32, #52, #55, #72, #74, #98, #120, #121, #139, #140, #155, #156 }] */
    /* JADX WARN: Code duplicated, block: B:1455:? A[Catch: all -> 0x08c0, SYNTHETIC, TRY_LEAVE, TryCatch #105 {all -> 0x08c0, blocks: (B:546:0x08bb, B:565:0x08de, B:564:0x08db, B:583:0x08fe, B:582:0x08fb, B:601:0x091e, B:600:0x091b, B:619:0x093e, B:618:0x093b, B:637:0x095e, B:636:0x095b, B:655:0x097e, B:654:0x097b, B:673:0x099e, B:672:0x099b, B:691:0x09be, B:690:0x09bb, B:709:0x09de, B:708:0x09db, B:727:0x09fe, B:726:0x09fb, B:745:0x0a1e, B:744:0x0a1b, B:761:0x0a3a, B:760:0x0a37, B:779:0x0a5a, B:778:0x0a57, B:797:0x0a7a, B:796:0x0a77, B:815:0x0a9a, B:814:0x0a97, B:756:0x0a31, B:614:0x0935, B:774:0x0a51, B:632:0x0955, B:792:0x0a71, B:650:0x0975, B:810:0x0a91, B:668:0x0995, B:686:0x09b5, B:704:0x09d5, B:560:0x08d5, B:722:0x09f5, B:578:0x08f5, B:740:0x0a15, B:596:0x0915), top: B:1277:0x0384, inners: #10, #13, #31, #32, #52, #55, #72, #74, #98, #120, #121, #139, #140, #155, #156 }] */
    /* JADX WARN: Code duplicated, block: B:1459:? A[Catch: all -> 0x08c0, SYNTHETIC, TRY_LEAVE, TryCatch #105 {all -> 0x08c0, blocks: (B:546:0x08bb, B:565:0x08de, B:564:0x08db, B:583:0x08fe, B:582:0x08fb, B:601:0x091e, B:600:0x091b, B:619:0x093e, B:618:0x093b, B:637:0x095e, B:636:0x095b, B:655:0x097e, B:654:0x097b, B:673:0x099e, B:672:0x099b, B:691:0x09be, B:690:0x09bb, B:709:0x09de, B:708:0x09db, B:727:0x09fe, B:726:0x09fb, B:745:0x0a1e, B:744:0x0a1b, B:761:0x0a3a, B:760:0x0a37, B:779:0x0a5a, B:778:0x0a57, B:797:0x0a7a, B:796:0x0a77, B:815:0x0a9a, B:814:0x0a97, B:756:0x0a31, B:614:0x0935, B:774:0x0a51, B:632:0x0955, B:792:0x0a71, B:650:0x0975, B:810:0x0a91, B:668:0x0995, B:686:0x09b5, B:704:0x09d5, B:560:0x08d5, B:722:0x09f5, B:578:0x08f5, B:740:0x0a15, B:596:0x0915), top: B:1277:0x0384, inners: #10, #13, #31, #32, #52, #55, #72, #74, #98, #120, #121, #139, #140, #155, #156 }] */
    /* JADX WARN: Code duplicated, block: B:1463:? A[Catch: all -> 0x08c0, SYNTHETIC, TRY_LEAVE, TryCatch #105 {all -> 0x08c0, blocks: (B:546:0x08bb, B:565:0x08de, B:564:0x08db, B:583:0x08fe, B:582:0x08fb, B:601:0x091e, B:600:0x091b, B:619:0x093e, B:618:0x093b, B:637:0x095e, B:636:0x095b, B:655:0x097e, B:654:0x097b, B:673:0x099e, B:672:0x099b, B:691:0x09be, B:690:0x09bb, B:709:0x09de, B:708:0x09db, B:727:0x09fe, B:726:0x09fb, B:745:0x0a1e, B:744:0x0a1b, B:761:0x0a3a, B:760:0x0a37, B:779:0x0a5a, B:778:0x0a57, B:797:0x0a7a, B:796:0x0a77, B:815:0x0a9a, B:814:0x0a97, B:756:0x0a31, B:614:0x0935, B:774:0x0a51, B:632:0x0955, B:792:0x0a71, B:650:0x0975, B:810:0x0a91, B:668:0x0995, B:686:0x09b5, B:704:0x09d5, B:560:0x08d5, B:722:0x09f5, B:578:0x08f5, B:740:0x0a15, B:596:0x0915), top: B:1277:0x0384, inners: #10, #13, #31, #32, #52, #55, #72, #74, #98, #120, #121, #139, #140, #155, #156 }] */
    /* JADX WARN: Code duplicated, block: B:1467:? A[Catch: all -> 0x08c0, SYNTHETIC, TRY_LEAVE, TryCatch #105 {all -> 0x08c0, blocks: (B:546:0x08bb, B:565:0x08de, B:564:0x08db, B:583:0x08fe, B:582:0x08fb, B:601:0x091e, B:600:0x091b, B:619:0x093e, B:618:0x093b, B:637:0x095e, B:636:0x095b, B:655:0x097e, B:654:0x097b, B:673:0x099e, B:672:0x099b, B:691:0x09be, B:690:0x09bb, B:709:0x09de, B:708:0x09db, B:727:0x09fe, B:726:0x09fb, B:745:0x0a1e, B:744:0x0a1b, B:761:0x0a3a, B:760:0x0a37, B:779:0x0a5a, B:778:0x0a57, B:797:0x0a7a, B:796:0x0a77, B:815:0x0a9a, B:814:0x0a97, B:756:0x0a31, B:614:0x0935, B:774:0x0a51, B:632:0x0955, B:792:0x0a71, B:650:0x0975, B:810:0x0a91, B:668:0x0995, B:686:0x09b5, B:704:0x09d5, B:560:0x08d5, B:722:0x09f5, B:578:0x08f5, B:740:0x0a15, B:596:0x0915), top: B:1277:0x0384, inners: #10, #13, #31, #32, #52, #55, #72, #74, #98, #120, #121, #139, #140, #155, #156 }] */
    /* JADX WARN: Code duplicated, block: B:1471:? A[Catch: all -> 0x08c0, SYNTHETIC, TRY_LEAVE, TryCatch #105 {all -> 0x08c0, blocks: (B:546:0x08bb, B:565:0x08de, B:564:0x08db, B:583:0x08fe, B:582:0x08fb, B:601:0x091e, B:600:0x091b, B:619:0x093e, B:618:0x093b, B:637:0x095e, B:636:0x095b, B:655:0x097e, B:654:0x097b, B:673:0x099e, B:672:0x099b, B:691:0x09be, B:690:0x09bb, B:709:0x09de, B:708:0x09db, B:727:0x09fe, B:726:0x09fb, B:745:0x0a1e, B:744:0x0a1b, B:761:0x0a3a, B:760:0x0a37, B:779:0x0a5a, B:778:0x0a57, B:797:0x0a7a, B:796:0x0a77, B:815:0x0a9a, B:814:0x0a97, B:756:0x0a31, B:614:0x0935, B:774:0x0a51, B:632:0x0955, B:792:0x0a71, B:650:0x0975, B:810:0x0a91, B:668:0x0995, B:686:0x09b5, B:704:0x09d5, B:560:0x08d5, B:722:0x09f5, B:578:0x08f5, B:740:0x0a15, B:596:0x0915), top: B:1277:0x0384, inners: #10, #13, #31, #32, #52, #55, #72, #74, #98, #120, #121, #139, #140, #155, #156 }] */
    /* JADX WARN: Code duplicated, block: B:1475:? A[Catch: all -> 0x08c0, SYNTHETIC, TRY_LEAVE, TryCatch #105 {all -> 0x08c0, blocks: (B:546:0x08bb, B:565:0x08de, B:564:0x08db, B:583:0x08fe, B:582:0x08fb, B:601:0x091e, B:600:0x091b, B:619:0x093e, B:618:0x093b, B:637:0x095e, B:636:0x095b, B:655:0x097e, B:654:0x097b, B:673:0x099e, B:672:0x099b, B:691:0x09be, B:690:0x09bb, B:709:0x09de, B:708:0x09db, B:727:0x09fe, B:726:0x09fb, B:745:0x0a1e, B:744:0x0a1b, B:761:0x0a3a, B:760:0x0a37, B:779:0x0a5a, B:778:0x0a57, B:797:0x0a7a, B:796:0x0a77, B:815:0x0a9a, B:814:0x0a97, B:756:0x0a31, B:614:0x0935, B:774:0x0a51, B:632:0x0955, B:792:0x0a71, B:650:0x0975, B:810:0x0a91, B:668:0x0995, B:686:0x09b5, B:704:0x09d5, B:560:0x08d5, B:722:0x09f5, B:578:0x08f5, B:740:0x0a15, B:596:0x0915), top: B:1277:0x0384, inners: #10, #13, #31, #32, #52, #55, #72, #74, #98, #120, #121, #139, #140, #155, #156 }] */
    /* JADX WARN: Code duplicated, block: B:1485:? A[Catch: all -> 0x0aa1, SYNTHETIC, TRY_LEAVE, TryCatch #79 {all -> 0x0aa1, blocks: (B:817:0x0a9d, B:900:0x0b84, B:899:0x0b81, B:895:0x0b7b), top: B:1211:0x036e, inners: #60 }] */
    /* JADX WARN: Code duplicated, block: B:1487:? A[Catch: all -> 0x0aab, SYNTHETIC, TRY_LEAVE, TryCatch #88 {all -> 0x0aab, blocks: (B:822:0x0aa7, B:909:0x0b95, B:908:0x0b92, B:904:0x0b8c), top: B:1226:0x035f, inners: #69 }] */
    /* JADX WARN: Code duplicated, block: B:1489:? A[Catch: all -> 0x0ab5, SYNTHETIC, TRY_LEAVE, TryCatch #94 {all -> 0x0ab5, blocks: (B:827:0x0ab1, B:918:0x0ba6, B:917:0x0ba3, B:913:0x0b9d), top: B:1240:0x0359, inners: #78 }] */
    /* JADX WARN: Code duplicated, block: B:1491:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1505:? A[Catch: all -> 0x0345, SYNTHETIC, TRY_LEAVE, TryCatch #21 {all -> 0x0345, blocks: (B:171:0x0273, B:244:0x0341, B:979:0x0c0f, B:978:0x0c0c, B:172:0x0279, B:191:0x02b9, B:194:0x02c1, B:203:0x02de, B:204:0x02e1, B:213:0x02fe, B:214:0x0301, B:216:0x0305, B:225:0x0321, B:242:0x033e, B:241:0x033b, B:942:0x0bd1, B:941:0x0bce, B:958:0x0beb, B:957:0x0be8, B:972:0x0c03, B:971:0x0c00, B:974:0x0c06), top: B:1136:0x0273, inners: #101, #147 }] */
    /* JADX WARN: Code duplicated, block: B:1507:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1517:? A[Catch: all -> 0x01e4, SYNTHETIC, TRY_LEAVE, TryCatch #126 {all -> 0x01e4, blocks: (B:90:0x0185, B:125:0x01e0, B:1020:0x0c57, B:1019:0x0c54, B:1015:0x0c4e, B:91:0x018b, B:92:0x0191, B:94:0x0197, B:103:0x01b7, B:122:0x01d8, B:121:0x01d5, B:123:0x01d9, B:95:0x01a3, B:98:0x01ae, B:115:0x01cc, B:114:0x01c9, B:96:0x01a9, B:110:0x01c3, B:117:0x01cf), top: B:1314:0x0185, outer: #133, inners: #30, #99 }] */
    /* JADX WARN: Code duplicated, block: B:1519:? A[Catch: all -> 0x00ed, SYNTHETIC, TRY_LEAVE, TryCatch #133 {all -> 0x00ed, blocks: (B:22:0x0080, B:52:0x00e9, B:55:0x00f1, B:64:0x010e, B:65:0x0112, B:67:0x0118, B:68:0x0122, B:70:0x012a, B:73:0x0141, B:74:0x0147, B:76:0x014d, B:77:0x0157, B:88:0x017c, B:89:0x017f, B:130:0x01ea, B:131:0x01ed, B:146:0x021f, B:147:0x0222, B:162:0x0254, B:999:0x0c33, B:998:0x0c30, B:1013:0x0c4b, B:1012:0x0c48, B:1027:0x0c63, B:1026:0x0c60, B:1047:0x0c81, B:1046:0x0c7e, B:72:0x0132, B:1049:0x0c83, B:1067:0x0ca3, B:1066:0x0ca0, B:994:0x0c2a, B:1008:0x0c42, B:148:0x0228, B:157:0x024a, B:992:0x0c27, B:991:0x0c24, B:987:0x0c1e, B:149:0x022e, B:150:0x0234, B:152:0x023a, B:1022:0x0c5a, B:78:0x015d, B:83:0x0172, B:1040:0x0c75, B:1039:0x0c72, B:79:0x0163, B:1031:0x0c67, B:80:0x0164, B:81:0x016f, B:1035:0x0c6c, B:1042:0x0c78, B:1062:0x0c9a, B:23:0x0086, B:47:0x00df, B:1060:0x0c97, B:1059:0x0c94, B:1055:0x0c8e, B:24:0x008c, B:26:0x0090, B:43:0x00d6, B:45:0x00da, B:1050:0x0c84, B:1052:0x0c88, B:1053:0x0c8b, B:30:0x0098, B:32:0x00a0, B:34:0x00a8, B:37:0x00b7, B:38:0x00bd, B:40:0x00c5, B:90:0x0185, B:125:0x01e0, B:1020:0x0c57, B:1019:0x0c54, B:1015:0x0c4e, B:91:0x018b, B:92:0x0191, B:94:0x0197, B:103:0x01b7, B:122:0x01d8, B:121:0x01d5, B:123:0x01d9, B:95:0x01a3, B:98:0x01ae, B:115:0x01cc, B:114:0x01c9, B:96:0x01a9, B:110:0x01c3, B:117:0x01cf, B:56:0x00f2, B:58:0x00fa, B:62:0x010b, B:132:0x01f3, B:141:0x0215, B:1006:0x0c3f, B:1005:0x0c3c), top: B:1326:0x0080, outer: #36, inners: #7, #22, #27, #37, #54, #58, #76, #125, #126, #144, #157 }] */
    /* JADX WARN: Code duplicated, block: B:1530:? A[Catch: all -> 0x025d, SYNTHETIC, TRY_LEAVE, TryCatch #36 {all -> 0x025d, blocks: (B:21:0x007a, B:164:0x0259, B:1074:0x0caf, B:1073:0x0cac, B:1069:0x0ca6, B:22:0x0080, B:52:0x00e9, B:55:0x00f1, B:64:0x010e, B:65:0x0112, B:67:0x0118, B:68:0x0122, B:70:0x012a, B:73:0x0141, B:74:0x0147, B:76:0x014d, B:77:0x0157, B:88:0x017c, B:89:0x017f, B:130:0x01ea, B:131:0x01ed, B:146:0x021f, B:147:0x0222, B:162:0x0254, B:999:0x0c33, B:998:0x0c30, B:1013:0x0c4b, B:1012:0x0c48, B:1027:0x0c63, B:1026:0x0c60, B:1047:0x0c81, B:1046:0x0c7e, B:72:0x0132, B:1049:0x0c83, B:1067:0x0ca3, B:1066:0x0ca0), top: B:1162:0x007a, inners: #86, #133 }] */
    /* JADX WARN: Code duplicated, block: B:1532:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:0x037d  */
    /* JADX WARN: Code duplicated, block: B:541:0x08b2 A[Catch: all -> 0x08b6, TRY_ENTER, TRY_LEAVE, TryCatch #96 {all -> 0x08b6, blocks: (B:541:0x08b2, B:556:0x08ce, B:555:0x08cb, B:551:0x08c5), top: B:1262:0x0629, inners: #111 }] */
    /* JADX WARN: Code duplicated, block: B:546:0x08bb A[Catch: all -> 0x08c0, TRY_ENTER, TRY_LEAVE, TryCatch #105 {all -> 0x08c0, blocks: (B:546:0x08bb, B:565:0x08de, B:564:0x08db, B:583:0x08fe, B:582:0x08fb, B:601:0x091e, B:600:0x091b, B:619:0x093e, B:618:0x093b, B:637:0x095e, B:636:0x095b, B:655:0x097e, B:654:0x097b, B:673:0x099e, B:672:0x099b, B:691:0x09be, B:690:0x09bb, B:709:0x09de, B:708:0x09db, B:727:0x09fe, B:726:0x09fb, B:745:0x0a1e, B:744:0x0a1b, B:761:0x0a3a, B:760:0x0a37, B:779:0x0a5a, B:778:0x0a57, B:797:0x0a7a, B:796:0x0a77, B:815:0x0a9a, B:814:0x0a97, B:756:0x0a31, B:614:0x0935, B:774:0x0a51, B:632:0x0955, B:792:0x0a71, B:650:0x0975, B:810:0x0a91, B:668:0x0995, B:686:0x09b5, B:704:0x09d5, B:560:0x08d5, B:722:0x09f5, B:578:0x08f5, B:740:0x0a15, B:596:0x0915), top: B:1277:0x0384, inners: #10, #13, #31, #32, #52, #55, #72, #74, #98, #120, #121, #139, #140, #155, #156 }] */
    @Override // com.google.android.libraries.geo.mapcore.renderer.bt
    public final void g() throws Throwable {
        com.google.android.libraries.navigation.internal.yc.er erVarO;
        Throwable th;
        Throwable th2;
        Throwable th3;
        Throwable th4;
        lr lrVar;
        int i7;
        Throwable th5;
        Throwable th6;
        Throwable th7;
        Throwable th8;
        Throwable th9;
        Throwable th10;
        Throwable th11;
        Throwable th12;
        Throwable th13;
        Throwable th14;
        Throwable th15;
        Throwable th16;
        Throwable th17;
        Throwable th18;
        Throwable th19;
        l lVar;
        com.google.android.libraries.navigation.internal.yc.er erVarZ = z();
        lr lrVar2 = (lr) erVarZ;
        int i8 = lrVar2.f40144c;
        for (int i9 = 0; i9 < i8; i9++) {
            ((bx) erVarZ.get(i9)).b();
        }
        if (this.f4555k == null || this.f4556l == null) {
            return;
        }
        dx dxVar = dx.IDLE;
        dx dxVar2 = dx.BEGIN_FRAME;
        dx.a(dxVar, dxVar2);
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("beginFrame");
        try {
            com.google.android.libraries.navigation.internal.nk.a aVarA = com.google.android.libraries.navigation.internal.nk.b.a("beginFrame");
            try {
                this.aa.set(false);
                this.ab.c(Boolean.FALSE);
                long jA = this.f4569y.a();
                int iP = this.f4555k.p();
                int iO = this.f4555k.o();
                this.f4556l.b(iP, iO);
                this.f4562r.p();
                if (aVarA != null) {
                    aVarA.close();
                }
                if (dVarB != null) {
                    Trace.endSection();
                }
                dx.a(dxVar2, dx.UPDATE);
                com.google.android.libraries.navigation.internal.nk.d dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("update");
                try {
                    com.google.android.libraries.navigation.internal.nk.a aVarA2 = com.google.android.libraries.navigation.internal.nk.b.a("update");
                    try {
                        com.google.android.libraries.navigation.internal.nk.d dVarB3 = com.google.android.libraries.navigation.internal.nk.e.b("applyPending");
                        try {
                            com.google.android.libraries.navigation.internal.nk.a aVarA3 = com.google.android.libraries.navigation.internal.nk.b.a("applyPending");
                            try {
                                dm dmVar = this.f4561q;
                                if (dmVar != null) {
                                    dmVar.a();
                                }
                                try {
                                    long j7 = this.C;
                                    if (j7 > 0) {
                                        long jNanoTime = System.nanoTime() + j7;
                                        do {
                                            dj djVarA = this.f4549e.a();
                                            if (djVarA == null) {
                                                break;
                                            } else {
                                                djVarA.a(this.f4562r, this.X, this.f4561q);
                                            }
                                        } while (System.nanoTime() <= jNanoTime);
                                    } else {
                                        while (true) {
                                            dj djVarA2 = this.f4549e.a();
                                            if (djVarA2 == null) {
                                                break;
                                            } else {
                                                djVarA2.a(this.f4562r, this.X, this.f4561q);
                                            }
                                        }
                                    }
                                    dm dmVar2 = this.f4561q;
                                    if (dmVar2 != null) {
                                        dmVar2.d();
                                    }
                                    if (aVarA3 != null) {
                                        aVarA3.close();
                                    }
                                    if (dVarB3 != null) {
                                        Trace.endSection();
                                    }
                                    synchronized (this) {
                                        try {
                                            if (this.G.isEmpty()) {
                                                erVarO = null;
                                            } else {
                                                erVarO = com.google.android.libraries.navigation.internal.yc.er.o(this.G);
                                                this.G.clear();
                                            }
                                        } catch (Throwable th20) {
                                            throw th20;
                                        }
                                    }
                                    if (erVarO != null) {
                                        nk it = erVarO.iterator();
                                        while (it.hasNext()) {
                                            ((Runnable) it.next()).run();
                                        }
                                    }
                                    if (!this.f4567w.isEmpty() || !this.ah.isEmpty()) {
                                        this.ah = com.google.android.libraries.navigation.internal.yc.er.o(this.f4567w);
                                        this.f4567w = new ArrayList();
                                    }
                                    Iterator it2 = this.f4552h.iterator();
                                    while (it2.hasNext()) {
                                        ((Runnable) it2.next()).run();
                                    }
                                    com.google.android.libraries.navigation.internal.nk.d dVarB4 = com.google.android.libraries.navigation.internal.nk.e.b("swap scheduledBehaviors - activeBehaviors");
                                    try {
                                        com.google.android.libraries.navigation.internal.nk.a aVarA4 = com.google.android.libraries.navigation.internal.nk.b.a("swap scheduledBehaviors - activeBehaviors");
                                        try {
                                            synchronized (this) {
                                                try {
                                                    Set set = this.F;
                                                    this.F = this.E;
                                                    this.E = set;
                                                    set.clear();
                                                } catch (Throwable th21) {
                                                    throw th21;
                                                }
                                            }
                                            if (aVarA4 != null) {
                                                aVarA4.close();
                                            }
                                            if (dVarB4 != null) {
                                                Trace.endSection();
                                            }
                                            com.google.android.libraries.navigation.internal.nk.d dVarB5 = com.google.android.libraries.navigation.internal.nk.e.b("runScheduledBehaviors");
                                            try {
                                                com.google.android.libraries.navigation.internal.nk.a aVarA5 = com.google.android.libraries.navigation.internal.nk.b.a("runScheduledBehaviors");
                                                try {
                                                    for (Runnable runnable : this.F) {
                                                        com.google.android.libraries.navigation.internal.nk.d dVarB6 = com.google.android.libraries.navigation.internal.nk.e.b("runActiveBehavior");
                                                        try {
                                                            com.google.android.libraries.navigation.internal.nk.a aVarA6 = com.google.android.libraries.navigation.internal.nk.b.a("runActiveBehavior");
                                                            try {
                                                                runnable.run();
                                                                if (aVarA6 != null) {
                                                                    aVarA6.close();
                                                                }
                                                                if (dVarB6 != null) {
                                                                    Trace.endSection();
                                                                }
                                                            } catch (Throwable th22) {
                                                                if (aVarA6 == null) {
                                                                    throw th22;
                                                                }
                                                                try {
                                                                    aVarA6.close();
                                                                    throw th22;
                                                                } catch (Throwable th23) {
                                                                    th22.addSuppressed(th23);
                                                                    throw th22;
                                                                }
                                                                if (aVarA5 != null) {
                                                                    throw th;
                                                                }
                                                                try {
                                                                    aVarA5.close();
                                                                    throw th;
                                                                } catch (Throwable th24) {
                                                                    th.addSuppressed(th24);
                                                                    throw th;
                                                                }
                                                                if (aVarA2 == null) {
                                                                    throw th;
                                                                }
                                                                try {
                                                                    aVarA2.close();
                                                                    throw th;
                                                                } catch (Throwable th25) {
                                                                    th.addSuppressed(th25);
                                                                    throw th;
                                                                }
                                                            }
                                                        } catch (Throwable th26) {
                                                            if (dVarB6 == null) {
                                                                throw th26;
                                                            }
                                                            try {
                                                                Trace.endSection();
                                                                throw th26;
                                                            } catch (Throwable th27) {
                                                                th26.addSuppressed(th27);
                                                                throw th26;
                                                            }
                                                            if (dVarB5 != null) {
                                                                throw th;
                                                            }
                                                            try {
                                                                Trace.endSection();
                                                                throw th;
                                                            } catch (Throwable th28) {
                                                                th.addSuppressed(th28);
                                                                throw th;
                                                            }
                                                            if (dVarB2 == null) {
                                                                throw th;
                                                            }
                                                            try {
                                                                Trace.endSection();
                                                                throw th;
                                                            } catch (Throwable th29) {
                                                                th.addSuppressed(th29);
                                                                throw th;
                                                            }
                                                        }
                                                    }
                                                    this.F.clear();
                                                    if (aVarA5 != null) {
                                                        aVarA5.close();
                                                    }
                                                    if (dVarB5 != null) {
                                                        Trace.endSection();
                                                    }
                                                    com.google.android.libraries.navigation.internal.nk.d dVarB7 = com.google.android.libraries.navigation.internal.nk.e.b("onViewportChanged");
                                                    try {
                                                        com.google.android.libraries.navigation.internal.nk.a aVarA7 = com.google.android.libraries.navigation.internal.nk.b.a("onViewportChanged");
                                                        try {
                                                            Iterator it3 = this.H.iterator();
                                                            while (it3.hasNext()) {
                                                                ((Runnable) it3.next()).run();
                                                            }
                                                            if (aVarA7 != null) {
                                                                aVarA7.close();
                                                            }
                                                            if (dVarB7 != null) {
                                                                Trace.endSection();
                                                            }
                                                            com.google.android.libraries.navigation.internal.nk.d dVarB8 = com.google.android.libraries.navigation.internal.nk.e.b("updateEntities");
                                                            try {
                                                                com.google.android.libraries.navigation.internal.nk.a aVarA8 = com.google.android.libraries.navigation.internal.nk.b.a("updateEntities");
                                                                try {
                                                                    nk it4 = this.X.iterator();
                                                                    while (it4.hasNext()) {
                                                                        ((du) it4.next()).f(jA);
                                                                    }
                                                                    if (aVarA8 != null) {
                                                                        aVarA8.close();
                                                                    }
                                                                    if (dVarB8 != null) {
                                                                        Trace.endSection();
                                                                    }
                                                                    if (aVarA2 != null) {
                                                                        aVarA2.close();
                                                                    }
                                                                    if (dVarB2 != null) {
                                                                        Trace.endSection();
                                                                    }
                                                                    dx dxVar3 = dx.UPDATE;
                                                                    dx dxVar4 = dx.PRE_DRAW;
                                                                    dx.a(dxVar3, dxVar4);
                                                                    com.google.android.libraries.navigation.internal.nk.d dVarB9 = com.google.android.libraries.navigation.internal.nk.e.b("preDraw");
                                                                    try {
                                                                        com.google.android.libraries.navigation.internal.nk.a aVarA9 = com.google.android.libraries.navigation.internal.nk.b.a("preDraw");
                                                                        try {
                                                                            com.google.android.libraries.navigation.internal.nk.d dVarB10 = com.google.android.libraries.navigation.internal.nk.e.b("updateLabelingBehavior");
                                                                            try {
                                                                                com.google.android.libraries.navigation.internal.nk.a aVarA10 = com.google.android.libraries.navigation.internal.nk.b.a("updateLabelingBehavior");
                                                                                try {
                                                                                    if (this.f4550f != null && this.ac != null && this.f4555k != null) {
                                                                                        this.f4550f.f(this.ac, this.f4555k.p(), this.f4555k.o());
                                                                                    }
                                                                                    if (aVarA10 != null) {
                                                                                        aVarA10.close();
                                                                                    }
                                                                                    if (dVarB10 != null) {
                                                                                        Trace.endSection();
                                                                                    }
                                                                                    com.google.android.libraries.navigation.internal.nk.d dVarB11 = com.google.android.libraries.navigation.internal.nk.e.b("labelAtlas2.uploadPendingBlocks");
                                                                                    try {
                                                                                        com.google.android.libraries.navigation.internal.nk.a aVarA11 = com.google.android.libraries.navigation.internal.nk.b.a("labelAtlas2.uploadPendingBlocks");
                                                                                        try {
                                                                                            this.f4557m.i();
                                                                                            if (aVarA11 != null) {
                                                                                                aVarA11.close();
                                                                                            }
                                                                                            if (dVarB11 != null) {
                                                                                                Trace.endSection();
                                                                                            }
                                                                                            com.google.android.libraries.navigation.internal.nk.d dVarB12 = com.google.android.libraries.navigation.internal.nk.e.b("calloutAtlas2.uploadPendingBlocks");
                                                                                            try {
                                                                                                com.google.android.libraries.navigation.internal.nk.a aVarA12 = com.google.android.libraries.navigation.internal.nk.b.a("calloutAtlas2.uploadPendingBlocks");
                                                                                                try {
                                                                                                    this.f4558n.i();
                                                                                                    if (aVarA12 != null) {
                                                                                                        aVarA12.close();
                                                                                                    }
                                                                                                    if (dVarB12 != null) {
                                                                                                        Trace.endSection();
                                                                                                    }
                                                                                                    if (this.f4559o != null) {
                                                                                                        com.google.android.libraries.navigation.internal.nk.d dVarB13 = com.google.android.libraries.navigation.internal.nk.e.b("areaAtlas2.uploadPendingBlocks");
                                                                                                        try {
                                                                                                            com.google.android.libraries.navigation.internal.nk.a aVarA13 = com.google.android.libraries.navigation.internal.nk.b.a("areaAtlas2.uploadPendingBlocks");
                                                                                                            try {
                                                                                                                this.f4559o.i();
                                                                                                                if (aVarA13 != null) {
                                                                                                                    aVarA13.close();
                                                                                                                }
                                                                                                                if (dVarB13 != null) {
                                                                                                                    Trace.endSection();
                                                                                                                }
                                                                                                            } catch (Throwable th30) {
                                                                                                                if (aVarA13 == null) {
                                                                                                                    throw th30;
                                                                                                                }
                                                                                                                try {
                                                                                                                    aVarA13.close();
                                                                                                                    throw th30;
                                                                                                                } catch (Throwable th31) {
                                                                                                                    th30.addSuppressed(th31);
                                                                                                                    throw th30;
                                                                                                                }
                                                                                                                if (aVarA9 == null) {
                                                                                                                    throw th;
                                                                                                                }
                                                                                                                try {
                                                                                                                    aVarA9.close();
                                                                                                                    throw th;
                                                                                                                } catch (Throwable th32) {
                                                                                                                    th.addSuppressed(th32);
                                                                                                                    throw th;
                                                                                                                }
                                                                                                            }
                                                                                                        } catch (Throwable th33) {
                                                                                                            if (dVarB13 == null) {
                                                                                                                throw th33;
                                                                                                            }
                                                                                                            try {
                                                                                                                Trace.endSection();
                                                                                                                throw th33;
                                                                                                            } catch (Throwable th34) {
                                                                                                                th33.addSuppressed(th34);
                                                                                                                throw th33;
                                                                                                            }
                                                                                                            if (dVarB9 == null) {
                                                                                                                throw th;
                                                                                                            }
                                                                                                            try {
                                                                                                                Trace.endSection();
                                                                                                                throw th;
                                                                                                            } catch (Throwable th35) {
                                                                                                                th.addSuppressed(th35);
                                                                                                                throw th;
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                    if (aVarA9 != null) {
                                                                                                        aVarA9.close();
                                                                                                    }
                                                                                                    if (dVarB9 != null) {
                                                                                                        Trace.endSection();
                                                                                                    }
                                                                                                    dx.a(dxVar4, dx.DRAW);
                                                                                                    com.google.android.libraries.navigation.internal.nk.d dVarB14 = com.google.android.libraries.navigation.internal.nk.e.b("draw");
                                                                                                    try {
                                                                                                        try {
                                                                                                            com.google.android.libraries.navigation.internal.nk.a aVarA14 = com.google.android.libraries.navigation.internal.nk.b.a("draw");
                                                                                                            try {
                                                                                                                try {
                                                                                                                    this.f4562r.K(this.f4555k.f4942s, iP, iO);
                                                                                                                    com.google.android.libraries.navigation.internal.nk.d dVarB15 = com.google.android.libraries.navigation.internal.nk.e.b("drawMap");
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            com.google.android.libraries.navigation.internal.nk.a aVarA15 = com.google.android.libraries.navigation.internal.nk.b.a("drawMap");
                                                                                                                            try {
                                                                                                                                if (this.f4556l == null || this.f4555k == null) {
                                                                                                                                    dVarB14 = dVarB14;
                                                                                                                                    lrVar = lrVar2;
                                                                                                                                    i7 = 0;
                                                                                                                                } else {
                                                                                                                                    try {
                                                                                                                                        com.google.android.libraries.navigation.internal.nk.d dVarB16 = com.google.android.libraries.navigation.internal.nk.e.b("drawUnderlays");
                                                                                                                                        try {
                                                                                                                                            com.google.android.libraries.navigation.internal.nk.a aVarA16 = com.google.android.libraries.navigation.internal.nk.b.a("drawUnderlays");
                                                                                                                                            try {
                                                                                                                                                this.J.c(this.f4556l);
                                                                                                                                                if (aVarA16 != null) {
                                                                                                                                                    aVarA16.close();
                                                                                                                                                }
                                                                                                                                                if (dVarB16 != null) {
                                                                                                                                                    Trace.endSection();
                                                                                                                                                }
                                                                                                                                                com.google.android.libraries.navigation.internal.nk.d dVarB17 = com.google.android.libraries.navigation.internal.nk.e.b("drawStencils");
                                                                                                                                                try {
                                                                                                                                                    com.google.android.libraries.navigation.internal.nk.a aVarA17 = com.google.android.libraries.navigation.internal.nk.b.a("drawStencils");
                                                                                                                                                    try {
                                                                                                                                                        this.K.c(this.f4556l);
                                                                                                                                                        if (aVarA17 != null) {
                                                                                                                                                            aVarA17.close();
                                                                                                                                                        }
                                                                                                                                                        if (dVarB17 != null) {
                                                                                                                                                            Trace.endSection();
                                                                                                                                                        }
                                                                                                                                                        com.google.android.libraries.navigation.internal.nk.d dVarB18 = com.google.android.libraries.navigation.internal.nk.e.b("drawBaseTiles");
                                                                                                                                                        try {
                                                                                                                                                            com.google.android.libraries.navigation.internal.nk.a aVarA18 = com.google.android.libraries.navigation.internal.nk.b.a("drawBaseTiles");
                                                                                                                                                            try {
                                                                                                                                                                this.L.c(this.f4556l);
                                                                                                                                                                if (aVarA18 != null) {
                                                                                                                                                                    aVarA18.close();
                                                                                                                                                                }
                                                                                                                                                                if (dVarB18 != null) {
                                                                                                                                                                    Trace.endSection();
                                                                                                                                                                }
                                                                                                                                                                com.google.android.libraries.navigation.internal.nk.d dVarB19 = com.google.android.libraries.navigation.internal.nk.e.b("drawIndoor");
                                                                                                                                                                try {
                                                                                                                                                                    com.google.android.libraries.navigation.internal.nk.a aVarA19 = com.google.android.libraries.navigation.internal.nk.b.a("drawIndoor");
                                                                                                                                                                    try {
                                                                                                                                                                        this.O.c(this.f4556l);
                                                                                                                                                                        double dA = this.f4568x.a(jA);
                                                                                                                                                                        if (dA != 0.0d && (lVar = this.af) != null) {
                                                                                                                                                                            lVar.a(this.ai, dA);
                                                                                                                                                                            if (!this.f4568x.c(jA)) {
                                                                                                                                                                                o();
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                        if (aVarA19 != null) {
                                                                                                                                                                            aVarA19.close();
                                                                                                                                                                        }
                                                                                                                                                                        if (dVarB19 != null) {
                                                                                                                                                                            Trace.endSection();
                                                                                                                                                                        }
                                                                                                                                                                        com.google.android.libraries.navigation.internal.nk.d dVarB20 = com.google.android.libraries.navigation.internal.nk.e.b("drawOverlayTiles");
                                                                                                                                                                        try {
                                                                                                                                                                            com.google.android.libraries.navigation.internal.nk.a aVarA20 = com.google.android.libraries.navigation.internal.nk.b.a("drawOverlayTiles");
                                                                                                                                                                            try {
                                                                                                                                                                                this.M.c(this.f4556l);
                                                                                                                                                                                if (aVarA20 != null) {
                                                                                                                                                                                    aVarA20.close();
                                                                                                                                                                                }
                                                                                                                                                                                if (dVarB20 != null) {
                                                                                                                                                                                    Trace.endSection();
                                                                                                                                                                                }
                                                                                                                                                                                com.google.android.libraries.navigation.internal.nk.d dVarB21 = com.google.android.libraries.navigation.internal.nk.e.b("drawTrafficTiles");
                                                                                                                                                                                try {
                                                                                                                                                                                    com.google.android.libraries.navigation.internal.nk.a aVarA21 = com.google.android.libraries.navigation.internal.nk.b.a("drawTrafficTiles");
                                                                                                                                                                                    try {
                                                                                                                                                                                        this.N.c(this.f4556l);
                                                                                                                                                                                        if (aVarA21 != null) {
                                                                                                                                                                                            aVarA21.close();
                                                                                                                                                                                        }
                                                                                                                                                                                        if (dVarB21 != null) {
                                                                                                                                                                                            Trace.endSection();
                                                                                                                                                                                        }
                                                                                                                                                                                        com.google.android.libraries.navigation.internal.nk.d dVarB22 = com.google.android.libraries.navigation.internal.nk.e.b("drawTransit");
                                                                                                                                                                                        try {
                                                                                                                                                                                            com.google.android.libraries.navigation.internal.nk.a aVarA22 = com.google.android.libraries.navigation.internal.nk.b.a("drawTransit");
                                                                                                                                                                                            try {
                                                                                                                                                                                                this.P.c(this.f4556l);
                                                                                                                                                                                                if (aVarA22 != null) {
                                                                                                                                                                                                    aVarA22.close();
                                                                                                                                                                                                }
                                                                                                                                                                                                if (dVarB22 != null) {
                                                                                                                                                                                                    Trace.endSection();
                                                                                                                                                                                                }
                                                                                                                                                                                                com.google.android.libraries.navigation.internal.nk.d dVarB23 = com.google.android.libraries.navigation.internal.nk.e.b("drawBicycling");
                                                                                                                                                                                                try {
                                                                                                                                                                                                    com.google.android.libraries.navigation.internal.nk.a aVarA23 = com.google.android.libraries.navigation.internal.nk.b.a("drawBicycling");
                                                                                                                                                                                                    try {
                                                                                                                                                                                                        this.Q.c(this.f4556l);
                                                                                                                                                                                                        if (aVarA23 != null) {
                                                                                                                                                                                                            aVarA23.close();
                                                                                                                                                                                                        }
                                                                                                                                                                                                        if (dVarB23 != null) {
                                                                                                                                                                                                            Trace.endSection();
                                                                                                                                                                                                        }
                                                                                                                                                                                                        com.google.android.libraries.navigation.internal.nk.d dVarB24 = com.google.android.libraries.navigation.internal.nk.e.b("drawClientInjected");
                                                                                                                                                                                                        try {
                                                                                                                                                                                                            com.google.android.libraries.navigation.internal.nk.a aVarA24 = com.google.android.libraries.navigation.internal.nk.b.a("drawClientInjected");
                                                                                                                                                                                                            try {
                                                                                                                                                                                                                this.f4553i.c(this.f4556l);
                                                                                                                                                                                                                if (aVarA24 != null) {
                                                                                                                                                                                                                    aVarA24.close();
                                                                                                                                                                                                                }
                                                                                                                                                                                                                if (dVarB24 != null) {
                                                                                                                                                                                                                    Trace.endSection();
                                                                                                                                                                                                                }
                                                                                                                                                                                                                com.google.android.libraries.navigation.internal.nk.d dVarB25 = com.google.android.libraries.navigation.internal.nk.e.b("drawPolylineOverlays");
                                                                                                                                                                                                                try {
                                                                                                                                                                                                                    com.google.android.libraries.navigation.internal.nk.a aVarA25 = com.google.android.libraries.navigation.internal.nk.b.a("drawPolylineOverlays");
                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                        this.R.c(this.f4556l);
                                                                                                                                                                                                                        if (aVarA25 != null) {
                                                                                                                                                                                                                            aVarA25.close();
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        if (dVarB25 != null) {
                                                                                                                                                                                                                            Trace.endSection();
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        if (this.f4560p && !this.S.f4954a.isEmpty()) {
                                                                                                                                                                                                                            com.google.android.libraries.navigation.internal.nk.d dVarB26 = com.google.android.libraries.navigation.internal.nk.e.b("drawBuildings");
                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                com.google.android.libraries.navigation.internal.nk.a aVarA26 = com.google.android.libraries.navigation.internal.nk.b.a("drawBuildings");
                                                                                                                                                                                                                                try {
                                                                                                                                                                                                                                    com.google.android.libraries.navigation.internal.kc.b bVar = this.f4563s;
                                                                                                                                                                                                                                    com.google.android.libraries.navigation.internal.kd.v vVar = com.google.android.libraries.navigation.internal.kd.q.f27553f;
                                                                                                                                                                                                                                    ((com.google.android.libraries.navigation.internal.kd.u) bVar.a(vVar)).b();
                                                                                                                                                                                                                                    n.c(this.S, jA);
                                                                                                                                                                                                                                    this.ag.a(this.S, this.f4556l);
                                                                                                                                                                                                                                    ((com.google.android.libraries.navigation.internal.kd.u) this.f4563s.a(vVar)).c();
                                                                                                                                                                                                                                    ((com.google.android.libraries.navigation.internal.kd.u) this.f4563s.a(vVar)).a();
                                                                                                                                                                                                                                    if (aVarA26 != null) {
                                                                                                                                                                                                                                        aVarA26.close();
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                    if (dVarB26 != null) {
                                                                                                                                                                                                                                        Trace.endSection();
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                } catch (Throwable th36) {
                                                                                                                                                                                                                                    if (aVarA26 == null) {
                                                                                                                                                                                                                                        throw th36;
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                                        aVarA26.close();
                                                                                                                                                                                                                                        throw th36;
                                                                                                                                                                                                                                    } catch (Throwable th37) {
                                                                                                                                                                                                                                        th36.addSuppressed(th37);
                                                                                                                                                                                                                                        throw th36;
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                    th = th;
                                                                                                                                                                                                                                    dVarB14 = dVarB14;
                                                                                                                                                                                                                                    th4 = th;
                                                                                                                                                                                                                                    if (aVarA15 == null) {
                                                                                                                                                                                                                                        throw th4;
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                                        aVarA15.close();
                                                                                                                                                                                                                                        throw th4;
                                                                                                                                                                                                                                    } catch (Throwable th38) {
                                                                                                                                                                                                                                        th4.addSuppressed(th38);
                                                                                                                                                                                                                                        throw th4;
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                            } catch (Throwable th39) {
                                                                                                                                                                                                                                if (dVarB26 == null) {
                                                                                                                                                                                                                                    throw th39;
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                try {
                                                                                                                                                                                                                                    Trace.endSection();
                                                                                                                                                                                                                                    throw th39;
                                                                                                                                                                                                                                } catch (Throwable th40) {
                                                                                                                                                                                                                                    th39.addSuppressed(th40);
                                                                                                                                                                                                                                    throw th39;
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        com.google.android.libraries.navigation.internal.nk.d dVarB27 = com.google.android.libraries.navigation.internal.nk.e.b("drawOccludedRoutes");
                                                                                                                                                                                                                        try {
                                                                                                                                                                                                                            com.google.android.libraries.navigation.internal.nk.a aVarA27 = com.google.android.libraries.navigation.internal.nk.b.a("drawOccludedRoutes");
                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                this.T.c(this.f4556l);
                                                                                                                                                                                                                                if (aVarA27 != null) {
                                                                                                                                                                                                                                    aVarA27.close();
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                if (dVarB27 != null) {
                                                                                                                                                                                                                                    Trace.endSection();
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                com.google.android.libraries.navigation.internal.nk.d dVarB28 = com.google.android.libraries.navigation.internal.nk.e.b("drawGenericLabels");
                                                                                                                                                                                                                                try {
                                                                                                                                                                                                                                    com.google.android.libraries.navigation.internal.nk.a aVarA28 = com.google.android.libraries.navigation.internal.nk.b.a("drawGenericLabels");
                                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                                        this.U.c(this.f4556l);
                                                                                                                                                                                                                                        if (aVarA28 != null) {
                                                                                                                                                                                                                                            aVarA28.close();
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                        if (dVarB28 != null) {
                                                                                                                                                                                                                                            Trace.endSection();
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                        com.google.android.libraries.navigation.internal.nk.d dVarB29 = com.google.android.libraries.navigation.internal.nk.e.b("drawMyMaps");
                                                                                                                                                                                                                                        try {
                                                                                                                                                                                                                                            com.google.android.libraries.navigation.internal.nk.a aVarA29 = com.google.android.libraries.navigation.internal.nk.b.a("drawMyMaps");
                                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                                this.V.c(this.f4556l);
                                                                                                                                                                                                                                                if (aVarA29 != null) {
                                                                                                                                                                                                                                                    aVarA29.close();
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                if (dVarB29 != null) {
                                                                                                                                                                                                                                                    Trace.endSection();
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                com.google.android.libraries.navigation.internal.nk.d dVarB30 = com.google.android.libraries.navigation.internal.nk.e.b("drawNonPortedEntities");
                                                                                                                                                                                                                                                try {
                                                                                                                                                                                                                                                    com.google.android.libraries.navigation.internal.nk.a aVarA30 = com.google.android.libraries.navigation.internal.nk.b.a("drawNonPortedEntities");
                                                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                                                        this.f4554j.c(this.f4556l);
                                                                                                                                                                                                                                                        if (aVarA30 != null) {
                                                                                                                                                                                                                                                            aVarA30.close();
                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                        if (dVarB30 != null) {
                                                                                                                                                                                                                                                            Trace.endSection();
                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                        if (this.ae != null) {
                                                                                                                                                                                                                                                            com.google.android.libraries.navigation.internal.nk.d dVarB31 = com.google.android.libraries.navigation.internal.nk.e.b("drawMeshPainter");
                                                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                                                try {
                                                                                                                                                                                                                                                                    com.google.android.libraries.navigation.internal.nk.a aVarA31 = com.google.android.libraries.navigation.internal.nk.b.a("drawMeshPainter");
                                                                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                                                                        de deVar = this.ae;
                                                                                                                                                                                                                                                                        w wVar = this.f4556l;
                                                                                                                                                                                                                                                                        if (deVar.f4866b.isEmpty() && deVar.f4867c.isEmpty()) {
                                                                                                                                                                                                                                                                            dVarB14 = dVarB14;
                                                                                                                                                                                                                                                                            lrVar = lrVar2;
                                                                                                                                                                                                                                                                        } else {
                                                                                                                                                                                                                                                                            GLES20.glDisable(2884);
                                                                                                                                                                                                                                                                            GLES20.glEnable(HttpUrlConnectionApi.NOT_CONFIG_PROJECT);
                                                                                                                                                                                                                                                                            GLES20.glEnable(2929);
                                                                                                                                                                                                                                                                            GLES20.glDepthMask(true);
                                                                                                                                                                                                                                                                            GLES20.glDepthFunc(513);
                                                                                                                                                                                                                                                                            GLES20.glDisable(2960);
                                                                                                                                                                                                                                                                            GLES20.glClearDepthf(1.0f);
                                                                                                                                                                                                                                                                            GLES20.glClear(256);
                                                                                                                                                                                                                                                                            float[] fArr = ((x) wVar.f5171g.get()).f5196v;
                                                                                                                                                                                                                                                                            GLES20.glEnableVertexAttribArray(0);
                                                                                                                                                                                                                                                                            GLES20.glEnableVertexAttribArray(1);
                                                                                                                                                                                                                                                                            GLES20.glEnableVertexAttribArray(2);
                                                                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                                                                if (deVar.f4866b != null) {
                                                                                                                                                                                                                                                                                    com.google.android.libraries.navigation.internal.nk.d dVarB32 = com.google.android.libraries.navigation.internal.nk.e.b("drawStaticMeshes");
                                                                                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                                                                                        GLES20.glUseProgram(deVar.f4870f);
                                                                                                                                                                                                                                                                                        GLES20.glUniform1i(deVar.f4875k, 0);
                                                                                                                                                                                                                                                                                        GLES20.glUniform3f(deVar.f4876l, -fArr[8], fArr[9], fArr[10]);
                                                                                                                                                                                                                                                                                        GLES20.glUniformMatrix4fv(deVar.f4874j, 1, false, wVar.E(), 0);
                                                                                                                                                                                                                                                                                        ArrayList arrayList = deVar.f4866b;
                                                                                                                                                                                                                                                                                        int size = arrayList.size();
                                                                                                                                                                                                                                                                                        int i10 = 0;
                                                                                                                                                                                                                                                                                        byte b7 = -1;
                                                                                                                                                                                                                                                                                        while (i10 < size) {
                                                                                                                                                                                                                                                                                            ea eaVar = (ea) arrayList.get(i10);
                                                                                                                                                                                                                                                                                            ArrayList arrayList2 = arrayList;
                                                                                                                                                                                                                                                                                            com.google.android.libraries.navigation.internal.qu.b bVarA = eaVar.a();
                                                                                                                                                                                                                                                                                            if (bVarA.a()) {
                                                                                                                                                                                                                                                                                                eaVar.b();
                                                                                                                                                                                                                                                                                                float[] fArrC = eaVar.c();
                                                                                                                                                                                                                                                                                                byte b8 = b7;
                                                                                                                                                                                                                                                                                                dVarB14 = dVarB14;
                                                                                                                                                                                                                                                                                                try {
                                                                                                                                                                                                                                                                                                    System.arraycopy(fArrC, 0, deVar.f4872h, 0, 16);
                                                                                                                                                                                                                                                                                                    GLES20.glUniformMatrix4fv(deVar.f4873i, 1, false, deVar.f4872h, 0);
                                                                                                                                                                                                                                                                                                    ArrayList arrayList3 = bVarA.f33895b;
                                                                                                                                                                                                                                                                                                    int size2 = arrayList3.size();
                                                                                                                                                                                                                                                                                                    int i11 = 0;
                                                                                                                                                                                                                                                                                                    while (i11 < size2) {
                                                                                                                                                                                                                                                                                                        int i12 = ((com.google.android.libraries.navigation.internal.qu.a) arrayList3.get(i11)).f33889b;
                                                                                                                                                                                                                                                                                                        if (b8 != 0) {
                                                                                                                                                                                                                                                                                                            GLES20.glBindBuffer(34962, 0);
                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                        GLES20.glVertexAttribPointer(0, 3, 5126, false, 32, 0);
                                                                                                                                                                                                                                                                                                        GLES20.glVertexAttribPointer(1, 2, 5126, false, 32, 12);
                                                                                                                                                                                                                                                                                                        GLES20.glVertexAttribPointer(2, 3, 5126, false, 32, 20);
                                                                                                                                                                                                                                                                                                        GLES20.glDrawArrays(4, 0, 0);
                                                                                                                                                                                                                                                                                                        i11++;
                                                                                                                                                                                                                                                                                                        b8 = 0;
                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                    b7 = b8;
                                                                                                                                                                                                                                                                                                } catch (Throwable th41) {
                                                                                                                                                                                                                                                                                                    th = th41;
                                                                                                                                                                                                                                                                                                    Throwable th42 = th;
                                                                                                                                                                                                                                                                                                    if (dVarB32 == null) {
                                                                                                                                                                                                                                                                                                        throw th42;
                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                                                                                                        Trace.endSection();
                                                                                                                                                                                                                                                                                                        throw th42;
                                                                                                                                                                                                                                                                                                    } catch (Throwable th43) {
                                                                                                                                                                                                                                                                                                        th42.addSuppressed(th43);
                                                                                                                                                                                                                                                                                                        throw th42;
                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                                                                                                dVarB14 = dVarB14;
                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                            i10++;
                                                                                                                                                                                                                                                                                            arrayList = arrayList2;
                                                                                                                                                                                                                                                                                            size = size;
                                                                                                                                                                                                                                                                                            lrVar2 = lrVar2;
                                                                                                                                                                                                                                                                                            dVarB14 = dVarB14;
                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                        dVarB14 = dVarB14;
                                                                                                                                                                                                                                                                                        lrVar = lrVar2;
                                                                                                                                                                                                                                                                                        if (dVarB32 != null) {
                                                                                                                                                                                                                                                                                            Trace.endSection();
                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                    } catch (Throwable th44) {
                                                                                                                                                                                                                                                                                        th = th44;
                                                                                                                                                                                                                                                                                        dVarB14 = dVarB14;
                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                } else {
                                                                                                                                                                                                                                                                                    dVarB14 = dVarB14;
                                                                                                                                                                                                                                                                                    lrVar = lrVar2;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                if (deVar.f4867c != null) {
                                                                                                                                                                                                                                                                                    com.google.android.libraries.navigation.internal.nk.d dVarB33 = com.google.android.libraries.navigation.internal.nk.e.b("drawAnimatedMeshes");
                                                                                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                                                                                        GLES20.glUseProgram(deVar.f4871g);
                                                                                                                                                                                                                                                                                        GLES20.glEnableVertexAttribArray(3);
                                                                                                                                                                                                                                                                                        GLES20.glUniform1i(deVar.f4879o, 0);
                                                                                                                                                                                                                                                                                        GLES20.glUniformMatrix4fv(deVar.f4878n, 1, false, wVar.E(), 0);
                                                                                                                                                                                                                                                                                        ArrayList arrayList4 = deVar.f4867c;
                                                                                                                                                                                                                                                                                        int size3 = arrayList4.size();
                                                                                                                                                                                                                                                                                        boolean z6 = false;
                                                                                                                                                                                                                                                                                        byte b9 = -1;
                                                                                                                                                                                                                                                                                        int i13 = 0;
                                                                                                                                                                                                                                                                                        while (i13 < size3) {
                                                                                                                                                                                                                                                                                            dz dzVar = (dz) arrayList4.get(i13);
                                                                                                                                                                                                                                                                                            ArrayList arrayList5 = arrayList4;
                                                                                                                                                                                                                                                                                            int i14 = size3;
                                                                                                                                                                                                                                                                                            byte b10 = b9;
                                                                                                                                                                                                                                                                                            GLES20.glUniform3fv(deVar.f4880p, 1, dzVar.g(), 0);
                                                                                                                                                                                                                                                                                            GLES20.glUniform3fv(deVar.f4881q, 2, dzVar.f(), 0);
                                                                                                                                                                                                                                                                                            dzVar.k();
                                                                                                                                                                                                                                                                                            dzVar.i();
                                                                                                                                                                                                                                                                                            dzVar.i();
                                                                                                                                                                                                                                                                                            dzVar.j();
                                                                                                                                                                                                                                                                                            float fA = dzVar.a();
                                                                                                                                                                                                                                                                                            int iB = dzVar.b();
                                                                                                                                                                                                                                                                                            com.google.android.libraries.navigation.internal.qu.b bVarC = dzVar.c();
                                                                                                                                                                                                                                                                                            if (bVarC.a() && iB != -1) {
                                                                                                                                                                                                                                                                                                boolean zE = dzVar.e() | z6;
                                                                                                                                                                                                                                                                                                dzVar.d();
                                                                                                                                                                                                                                                                                                System.arraycopy(dzVar.h(), 0, deVar.f4872h, 0, 16);
                                                                                                                                                                                                                                                                                                GLES20.glUniformMatrix4fv(deVar.f4877m, 1, false, deVar.f4872h, 0);
                                                                                                                                                                                                                                                                                                GLES20.glUniform1f(deVar.f4882r, fA);
                                                                                                                                                                                                                                                                                                ArrayList arrayList6 = bVarC.f33895b;
                                                                                                                                                                                                                                                                                                int size4 = arrayList6.size();
                                                                                                                                                                                                                                                                                                int i15 = 0;
                                                                                                                                                                                                                                                                                                while (i15 < size4) {
                                                                                                                                                                                                                                                                                                    int i16 = ((com.google.android.libraries.navigation.internal.qu.a) arrayList6.get(i15)).f33892e;
                                                                                                                                                                                                                                                                                                    if (b10 != 0) {
                                                                                                                                                                                                                                                                                                        GLES20.glBindBuffer(34962, 0);
                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                    GLES20.glVertexAttribPointer(0, 4, 5126, false, 32, 0);
                                                                                                                                                                                                                                                                                                    GLES20.glVertexAttribPointer(1, 4, 5126, false, 32, 16);
                                                                                                                                                                                                                                                                                                    GLES20.glVertexAttribPointer(2, 4, 5126, false, 32, 0);
                                                                                                                                                                                                                                                                                                    GLES20.glVertexAttribPointer(3, 4, 5126, false, 32, 16);
                                                                                                                                                                                                                                                                                                    GLES20.glDrawArrays(4, 0, 0);
                                                                                                                                                                                                                                                                                                    i15++;
                                                                                                                                                                                                                                                                                                    b10 = 0;
                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                z6 = zE;
                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                            i13++;
                                                                                                                                                                                                                                                                                            arrayList4 = arrayList5;
                                                                                                                                                                                                                                                                                            size3 = i14;
                                                                                                                                                                                                                                                                                            b9 = b10;
                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                        i7 = 0;
                                                                                                                                                                                                                                                                                        if (z6) {
                                                                                                                                                                                                                                                                                            deVar.f4865a.o();
                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                        if (dVarB33 != null) {
                                                                                                                                                                                                                                                                                            Trace.endSection();
                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                    } catch (Throwable th45) {
                                                                                                                                                                                                                                                                                        if (dVarB33 == null) {
                                                                                                                                                                                                                                                                                            throw th45;
                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                        try {
                                                                                                                                                                                                                                                                                            Trace.endSection();
                                                                                                                                                                                                                                                                                            throw th45;
                                                                                                                                                                                                                                                                                        } catch (Throwable th46) {
                                                                                                                                                                                                                                                                                            th45.addSuppressed(th46);
                                                                                                                                                                                                                                                                                            throw th45;
                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                if (aVarA31 != null) {
                                                                                                                                                                                                                                                                                    aVarA31.close();
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                if (dVarB31 != null) {
                                                                                                                                                                                                                                                                                    Trace.endSection();
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                            } catch (Throwable th47) {
                                                                                                                                                                                                                                                                                th = th47;
                                                                                                                                                                                                                                                                                Throwable th48 = th;
                                                                                                                                                                                                                                                                                if (aVarA31 == null) {
                                                                                                                                                                                                                                                                                    throw th48;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                try {
                                                                                                                                                                                                                                                                                    aVarA31.close();
                                                                                                                                                                                                                                                                                    throw th48;
                                                                                                                                                                                                                                                                                } catch (Throwable th49) {
                                                                                                                                                                                                                                                                                    th48.addSuppressed(th49);
                                                                                                                                                                                                                                                                                    throw th48;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                        i7 = 0;
                                                                                                                                                                                                                                                                        if (aVarA31 != null) {
                                                                                                                                                                                                                                                                            aVarA31.close();
                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                        if (dVarB31 != null) {
                                                                                                                                                                                                                                                                            Trace.endSection();
                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                    } catch (Throwable th50) {
                                                                                                                                                                                                                                                                        th = th50;
                                                                                                                                                                                                                                                                        dVarB14 = dVarB14;
                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                } catch (Throwable th51) {
                                                                                                                                                                                                                                                                    th = th51;
                                                                                                                                                                                                                                                                    th19 = th;
                                                                                                                                                                                                                                                                    if (dVarB31 != null) {
                                                                                                                                                                                                                                                                        throw th19;
                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                                                                        Trace.endSection();
                                                                                                                                                                                                                                                                        throw th19;
                                                                                                                                                                                                                                                                    } catch (Throwable th52) {
                                                                                                                                                                                                                                                                        th19.addSuppressed(th52);
                                                                                                                                                                                                                                                                        throw th19;
                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                            } catch (Throwable th53) {
                                                                                                                                                                                                                                                                th = th53;
                                                                                                                                                                                                                                                                dVarB14 = dVarB14;
                                                                                                                                                                                                                                                                th19 = th;
                                                                                                                                                                                                                                                                if (dVarB31 != null) {
                                                                                                                                                                                                                                                                    throw th19;
                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                Trace.endSection();
                                                                                                                                                                                                                                                                throw th19;
                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                        } else {
                                                                                                                                                                                                                                                            dVarB14 = dVarB14;
                                                                                                                                                                                                                                                            lrVar = lrVar2;
                                                                                                                                                                                                                                                            i7 = 0;
                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                    } catch (Throwable th54) {
                                                                                                                                                                                                                                                        if (aVarA30 == null) {
                                                                                                                                                                                                                                                            throw th54;
                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                        try {
                                                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                                                aVarA30.close();
                                                                                                                                                                                                                                                                throw th54;
                                                                                                                                                                                                                                                            } catch (Throwable th55) {
                                                                                                                                                                                                                                                                th54.addSuppressed(th55);
                                                                                                                                                                                                                                                                throw th54;
                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                        } catch (Throwable th56) {
                                                                                                                                                                                                                                                            th = th56;
                                                                                                                                                                                                                                                            th18 = th;
                                                                                                                                                                                                                                                            if (dVarB30 != null) {
                                                                                                                                                                                                                                                                throw th18;
                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                                                Trace.endSection();
                                                                                                                                                                                                                                                                throw th18;
                                                                                                                                                                                                                                                            } catch (Throwable th57) {
                                                                                                                                                                                                                                                                th18.addSuppressed(th57);
                                                                                                                                                                                                                                                                throw th18;
                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                        th = th56;
                                                                                                                                                                                                                                                        th18 = th;
                                                                                                                                                                                                                                                        if (dVarB30 != null) {
                                                                                                                                                                                                                                                            throw th18;
                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                        Trace.endSection();
                                                                                                                                                                                                                                                        throw th18;
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                } catch (Throwable th58) {
                                                                                                                                                                                                                                                    th = th58;
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                            } catch (Throwable th59) {
                                                                                                                                                                                                                                                if (aVarA29 == null) {
                                                                                                                                                                                                                                                    throw th59;
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                try {
                                                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                                                        aVarA29.close();
                                                                                                                                                                                                                                                        throw th59;
                                                                                                                                                                                                                                                    } catch (Throwable th60) {
                                                                                                                                                                                                                                                        th59.addSuppressed(th60);
                                                                                                                                                                                                                                                        throw th59;
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                } catch (Throwable th61) {
                                                                                                                                                                                                                                                    th = th61;
                                                                                                                                                                                                                                                    th17 = th;
                                                                                                                                                                                                                                                    if (dVarB29 != null) {
                                                                                                                                                                                                                                                        throw th17;
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                                                        Trace.endSection();
                                                                                                                                                                                                                                                        throw th17;
                                                                                                                                                                                                                                                    } catch (Throwable th62) {
                                                                                                                                                                                                                                                        th17.addSuppressed(th62);
                                                                                                                                                                                                                                                        throw th17;
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                th = th61;
                                                                                                                                                                                                                                                th17 = th;
                                                                                                                                                                                                                                                if (dVarB29 != null) {
                                                                                                                                                                                                                                                    throw th17;
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                Trace.endSection();
                                                                                                                                                                                                                                                throw th17;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                        } catch (Throwable th63) {
                                                                                                                                                                                                                                            th = th63;
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                    } catch (Throwable th64) {
                                                                                                                                                                                                                                        if (aVarA28 == null) {
                                                                                                                                                                                                                                            throw th64;
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                        try {
                                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                                aVarA28.close();
                                                                                                                                                                                                                                                throw th64;
                                                                                                                                                                                                                                            } catch (Throwable th65) {
                                                                                                                                                                                                                                                th64.addSuppressed(th65);
                                                                                                                                                                                                                                                throw th64;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                        } catch (Throwable th66) {
                                                                                                                                                                                                                                            th = th66;
                                                                                                                                                                                                                                            th16 = th;
                                                                                                                                                                                                                                            if (dVarB28 != null) {
                                                                                                                                                                                                                                                throw th16;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                                Trace.endSection();
                                                                                                                                                                                                                                                throw th16;
                                                                                                                                                                                                                                            } catch (Throwable th67) {
                                                                                                                                                                                                                                                th16.addSuppressed(th67);
                                                                                                                                                                                                                                                throw th16;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                        th = th66;
                                                                                                                                                                                                                                        th16 = th;
                                                                                                                                                                                                                                        if (dVarB28 != null) {
                                                                                                                                                                                                                                            throw th16;
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                        Trace.endSection();
                                                                                                                                                                                                                                        throw th16;
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                } catch (Throwable th68) {
                                                                                                                                                                                                                                    th = th68;
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                            } catch (Throwable th69) {
                                                                                                                                                                                                                                if (aVarA27 == null) {
                                                                                                                                                                                                                                    throw th69;
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                try {
                                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                                        aVarA27.close();
                                                                                                                                                                                                                                        throw th69;
                                                                                                                                                                                                                                    } catch (Throwable th70) {
                                                                                                                                                                                                                                        th69.addSuppressed(th70);
                                                                                                                                                                                                                                        throw th69;
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                } catch (Throwable th71) {
                                                                                                                                                                                                                                    th = th71;
                                                                                                                                                                                                                                    th15 = th;
                                                                                                                                                                                                                                    if (dVarB27 != null) {
                                                                                                                                                                                                                                        throw th15;
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                                        Trace.endSection();
                                                                                                                                                                                                                                        throw th15;
                                                                                                                                                                                                                                    } catch (Throwable th72) {
                                                                                                                                                                                                                                        th15.addSuppressed(th72);
                                                                                                                                                                                                                                        throw th15;
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                th = th71;
                                                                                                                                                                                                                                th15 = th;
                                                                                                                                                                                                                                if (dVarB27 != null) {
                                                                                                                                                                                                                                    throw th15;
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                Trace.endSection();
                                                                                                                                                                                                                                throw th15;
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                        } catch (Throwable th73) {
                                                                                                                                                                                                                            th = th73;
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                    } catch (Throwable th74) {
                                                                                                                                                                                                                        if (aVarA25 == null) {
                                                                                                                                                                                                                            throw th74;
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        try {
                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                aVarA25.close();
                                                                                                                                                                                                                                throw th74;
                                                                                                                                                                                                                            } catch (Throwable th75) {
                                                                                                                                                                                                                                th74.addSuppressed(th75);
                                                                                                                                                                                                                                throw th74;
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                        } catch (Throwable th76) {
                                                                                                                                                                                                                            th = th76;
                                                                                                                                                                                                                            th14 = th;
                                                                                                                                                                                                                            if (dVarB25 != null) {
                                                                                                                                                                                                                                throw th14;
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                Trace.endSection();
                                                                                                                                                                                                                                throw th14;
                                                                                                                                                                                                                            } catch (Throwable th77) {
                                                                                                                                                                                                                                th14.addSuppressed(th77);
                                                                                                                                                                                                                                throw th14;
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        th = th76;
                                                                                                                                                                                                                        th14 = th;
                                                                                                                                                                                                                        if (dVarB25 != null) {
                                                                                                                                                                                                                            throw th14;
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        Trace.endSection();
                                                                                                                                                                                                                        throw th14;
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                } catch (Throwable th78) {
                                                                                                                                                                                                                    th = th78;
                                                                                                                                                                                                                }
                                                                                                                                                                                                            } catch (Throwable th79) {
                                                                                                                                                                                                                if (aVarA24 == null) {
                                                                                                                                                                                                                    throw th79;
                                                                                                                                                                                                                }
                                                                                                                                                                                                                try {
                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                        aVarA24.close();
                                                                                                                                                                                                                        throw th79;
                                                                                                                                                                                                                    } catch (Throwable th80) {
                                                                                                                                                                                                                        th79.addSuppressed(th80);
                                                                                                                                                                                                                        throw th79;
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                } catch (Throwable th81) {
                                                                                                                                                                                                                    th = th81;
                                                                                                                                                                                                                    th13 = th;
                                                                                                                                                                                                                    if (dVarB24 != null) {
                                                                                                                                                                                                                        throw th13;
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                        Trace.endSection();
                                                                                                                                                                                                                        throw th13;
                                                                                                                                                                                                                    } catch (Throwable th82) {
                                                                                                                                                                                                                        th13.addSuppressed(th82);
                                                                                                                                                                                                                        throw th13;
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                }
                                                                                                                                                                                                                th = th81;
                                                                                                                                                                                                                th13 = th;
                                                                                                                                                                                                                if (dVarB24 != null) {
                                                                                                                                                                                                                    throw th13;
                                                                                                                                                                                                                }
                                                                                                                                                                                                                Trace.endSection();
                                                                                                                                                                                                                throw th13;
                                                                                                                                                                                                            }
                                                                                                                                                                                                        } catch (Throwable th83) {
                                                                                                                                                                                                            th = th83;
                                                                                                                                                                                                        }
                                                                                                                                                                                                    } catch (Throwable th84) {
                                                                                                                                                                                                        if (aVarA23 == null) {
                                                                                                                                                                                                            throw th84;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        try {
                                                                                                                                                                                                            try {
                                                                                                                                                                                                                aVarA23.close();
                                                                                                                                                                                                                throw th84;
                                                                                                                                                                                                            } catch (Throwable th85) {
                                                                                                                                                                                                                th84.addSuppressed(th85);
                                                                                                                                                                                                                throw th84;
                                                                                                                                                                                                            }
                                                                                                                                                                                                        } catch (Throwable th86) {
                                                                                                                                                                                                            th = th86;
                                                                                                                                                                                                            th12 = th;
                                                                                                                                                                                                            if (dVarB23 != null) {
                                                                                                                                                                                                                throw th12;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            try {
                                                                                                                                                                                                                Trace.endSection();
                                                                                                                                                                                                                throw th12;
                                                                                                                                                                                                            } catch (Throwable th87) {
                                                                                                                                                                                                                th12.addSuppressed(th87);
                                                                                                                                                                                                                throw th12;
                                                                                                                                                                                                            }
                                                                                                                                                                                                        }
                                                                                                                                                                                                        th = th86;
                                                                                                                                                                                                        th12 = th;
                                                                                                                                                                                                        if (dVarB23 != null) {
                                                                                                                                                                                                            throw th12;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        Trace.endSection();
                                                                                                                                                                                                        throw th12;
                                                                                                                                                                                                    }
                                                                                                                                                                                                } catch (Throwable th88) {
                                                                                                                                                                                                    th = th88;
                                                                                                                                                                                                }
                                                                                                                                                                                            } catch (Throwable th89) {
                                                                                                                                                                                                if (aVarA22 == null) {
                                                                                                                                                                                                    throw th89;
                                                                                                                                                                                                }
                                                                                                                                                                                                try {
                                                                                                                                                                                                    try {
                                                                                                                                                                                                        aVarA22.close();
                                                                                                                                                                                                        throw th89;
                                                                                                                                                                                                    } catch (Throwable th90) {
                                                                                                                                                                                                        th89.addSuppressed(th90);
                                                                                                                                                                                                        throw th89;
                                                                                                                                                                                                    }
                                                                                                                                                                                                } catch (Throwable th91) {
                                                                                                                                                                                                    th = th91;
                                                                                                                                                                                                    th11 = th;
                                                                                                                                                                                                    if (dVarB22 != null) {
                                                                                                                                                                                                        throw th11;
                                                                                                                                                                                                    }
                                                                                                                                                                                                    try {
                                                                                                                                                                                                        Trace.endSection();
                                                                                                                                                                                                        throw th11;
                                                                                                                                                                                                    } catch (Throwable th92) {
                                                                                                                                                                                                        th11.addSuppressed(th92);
                                                                                                                                                                                                        throw th11;
                                                                                                                                                                                                    }
                                                                                                                                                                                                }
                                                                                                                                                                                                th = th91;
                                                                                                                                                                                                th11 = th;
                                                                                                                                                                                                if (dVarB22 != null) {
                                                                                                                                                                                                    throw th11;
                                                                                                                                                                                                }
                                                                                                                                                                                                Trace.endSection();
                                                                                                                                                                                                throw th11;
                                                                                                                                                                                            }
                                                                                                                                                                                        } catch (Throwable th93) {
                                                                                                                                                                                            th = th93;
                                                                                                                                                                                        }
                                                                                                                                                                                    } catch (Throwable th94) {
                                                                                                                                                                                        if (aVarA21 == null) {
                                                                                                                                                                                            throw th94;
                                                                                                                                                                                        }
                                                                                                                                                                                        try {
                                                                                                                                                                                            try {
                                                                                                                                                                                                aVarA21.close();
                                                                                                                                                                                                throw th94;
                                                                                                                                                                                            } catch (Throwable th95) {
                                                                                                                                                                                                th94.addSuppressed(th95);
                                                                                                                                                                                                throw th94;
                                                                                                                                                                                            }
                                                                                                                                                                                        } catch (Throwable th96) {
                                                                                                                                                                                            th = th96;
                                                                                                                                                                                            th10 = th;
                                                                                                                                                                                            if (dVarB21 != null) {
                                                                                                                                                                                                throw th10;
                                                                                                                                                                                            }
                                                                                                                                                                                            try {
                                                                                                                                                                                                Trace.endSection();
                                                                                                                                                                                                throw th10;
                                                                                                                                                                                            } catch (Throwable th97) {
                                                                                                                                                                                                th10.addSuppressed(th97);
                                                                                                                                                                                                throw th10;
                                                                                                                                                                                            }
                                                                                                                                                                                        }
                                                                                                                                                                                        th = th96;
                                                                                                                                                                                        th10 = th;
                                                                                                                                                                                        if (dVarB21 != null) {
                                                                                                                                                                                            throw th10;
                                                                                                                                                                                        }
                                                                                                                                                                                        Trace.endSection();
                                                                                                                                                                                        throw th10;
                                                                                                                                                                                    }
                                                                                                                                                                                } catch (Throwable th98) {
                                                                                                                                                                                    th = th98;
                                                                                                                                                                                }
                                                                                                                                                                            } catch (Throwable th99) {
                                                                                                                                                                                if (aVarA20 == null) {
                                                                                                                                                                                    throw th99;
                                                                                                                                                                                }
                                                                                                                                                                                try {
                                                                                                                                                                                    try {
                                                                                                                                                                                        aVarA20.close();
                                                                                                                                                                                        throw th99;
                                                                                                                                                                                    } catch (Throwable th100) {
                                                                                                                                                                                        th99.addSuppressed(th100);
                                                                                                                                                                                        throw th99;
                                                                                                                                                                                    }
                                                                                                                                                                                } catch (Throwable th101) {
                                                                                                                                                                                    th = th101;
                                                                                                                                                                                    th9 = th;
                                                                                                                                                                                    if (dVarB20 != null) {
                                                                                                                                                                                        throw th9;
                                                                                                                                                                                    }
                                                                                                                                                                                    try {
                                                                                                                                                                                        Trace.endSection();
                                                                                                                                                                                        throw th9;
                                                                                                                                                                                    } catch (Throwable th102) {
                                                                                                                                                                                        th9.addSuppressed(th102);
                                                                                                                                                                                        throw th9;
                                                                                                                                                                                    }
                                                                                                                                                                                }
                                                                                                                                                                                th = th101;
                                                                                                                                                                                th9 = th;
                                                                                                                                                                                if (dVarB20 != null) {
                                                                                                                                                                                    throw th9;
                                                                                                                                                                                }
                                                                                                                                                                                Trace.endSection();
                                                                                                                                                                                throw th9;
                                                                                                                                                                            }
                                                                                                                                                                        } catch (Throwable th103) {
                                                                                                                                                                            th = th103;
                                                                                                                                                                        }
                                                                                                                                                                    } catch (Throwable th104) {
                                                                                                                                                                        if (aVarA19 == null) {
                                                                                                                                                                            throw th104;
                                                                                                                                                                        }
                                                                                                                                                                        try {
                                                                                                                                                                            try {
                                                                                                                                                                                aVarA19.close();
                                                                                                                                                                                throw th104;
                                                                                                                                                                            } catch (Throwable th105) {
                                                                                                                                                                                th104.addSuppressed(th105);
                                                                                                                                                                                throw th104;
                                                                                                                                                                            }
                                                                                                                                                                        } catch (Throwable th106) {
                                                                                                                                                                            th = th106;
                                                                                                                                                                            th8 = th;
                                                                                                                                                                            if (dVarB19 != null) {
                                                                                                                                                                                throw th8;
                                                                                                                                                                            }
                                                                                                                                                                            try {
                                                                                                                                                                                Trace.endSection();
                                                                                                                                                                                throw th8;
                                                                                                                                                                            } catch (Throwable th107) {
                                                                                                                                                                                th8.addSuppressed(th107);
                                                                                                                                                                                throw th8;
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                        th = th106;
                                                                                                                                                                        th8 = th;
                                                                                                                                                                        if (dVarB19 != null) {
                                                                                                                                                                            throw th8;
                                                                                                                                                                        }
                                                                                                                                                                        Trace.endSection();
                                                                                                                                                                        throw th8;
                                                                                                                                                                    }
                                                                                                                                                                } catch (Throwable th108) {
                                                                                                                                                                    th = th108;
                                                                                                                                                                }
                                                                                                                                                            } catch (Throwable th109) {
                                                                                                                                                                if (aVarA18 == null) {
                                                                                                                                                                    throw th109;
                                                                                                                                                                }
                                                                                                                                                                try {
                                                                                                                                                                    try {
                                                                                                                                                                        aVarA18.close();
                                                                                                                                                                        throw th109;
                                                                                                                                                                    } catch (Throwable th110) {
                                                                                                                                                                        th109.addSuppressed(th110);
                                                                                                                                                                        throw th109;
                                                                                                                                                                    }
                                                                                                                                                                } catch (Throwable th111) {
                                                                                                                                                                    th = th111;
                                                                                                                                                                    th7 = th;
                                                                                                                                                                    if (dVarB18 != null) {
                                                                                                                                                                        throw th7;
                                                                                                                                                                    }
                                                                                                                                                                    try {
                                                                                                                                                                        Trace.endSection();
                                                                                                                                                                        throw th7;
                                                                                                                                                                    } catch (Throwable th112) {
                                                                                                                                                                        th7.addSuppressed(th112);
                                                                                                                                                                        throw th7;
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                                th = th111;
                                                                                                                                                                th7 = th;
                                                                                                                                                                if (dVarB18 != null) {
                                                                                                                                                                    throw th7;
                                                                                                                                                                }
                                                                                                                                                                Trace.endSection();
                                                                                                                                                                throw th7;
                                                                                                                                                            }
                                                                                                                                                        } catch (Throwable th113) {
                                                                                                                                                            th = th113;
                                                                                                                                                        }
                                                                                                                                                    } catch (Throwable th114) {
                                                                                                                                                        if (aVarA17 == null) {
                                                                                                                                                            throw th114;
                                                                                                                                                        }
                                                                                                                                                        try {
                                                                                                                                                            try {
                                                                                                                                                                aVarA17.close();
                                                                                                                                                                throw th114;
                                                                                                                                                            } catch (Throwable th115) {
                                                                                                                                                                th114.addSuppressed(th115);
                                                                                                                                                                throw th114;
                                                                                                                                                            }
                                                                                                                                                        } catch (Throwable th116) {
                                                                                                                                                            th = th116;
                                                                                                                                                            th6 = th;
                                                                                                                                                            if (dVarB17 != null) {
                                                                                                                                                                throw th6;
                                                                                                                                                            }
                                                                                                                                                            try {
                                                                                                                                                                Trace.endSection();
                                                                                                                                                                throw th6;
                                                                                                                                                            } catch (Throwable th117) {
                                                                                                                                                                th6.addSuppressed(th117);
                                                                                                                                                                throw th6;
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                        th = th116;
                                                                                                                                                        th6 = th;
                                                                                                                                                        if (dVarB17 != null) {
                                                                                                                                                            throw th6;
                                                                                                                                                        }
                                                                                                                                                        Trace.endSection();
                                                                                                                                                        throw th6;
                                                                                                                                                    }
                                                                                                                                                } catch (Throwable th118) {
                                                                                                                                                    th = th118;
                                                                                                                                                }
                                                                                                                                            } catch (Throwable th119) {
                                                                                                                                                if (aVarA16 == null) {
                                                                                                                                                    throw th119;
                                                                                                                                                }
                                                                                                                                                try {
                                                                                                                                                    try {
                                                                                                                                                        aVarA16.close();
                                                                                                                                                        throw th119;
                                                                                                                                                    } catch (Throwable th120) {
                                                                                                                                                        th119.addSuppressed(th120);
                                                                                                                                                        throw th119;
                                                                                                                                                    }
                                                                                                                                                } catch (Throwable th121) {
                                                                                                                                                    th = th121;
                                                                                                                                                    th5 = th;
                                                                                                                                                    if (dVarB16 != null) {
                                                                                                                                                        throw th5;
                                                                                                                                                    }
                                                                                                                                                    try {
                                                                                                                                                        Trace.endSection();
                                                                                                                                                        throw th5;
                                                                                                                                                    } catch (Throwable th122) {
                                                                                                                                                        th5.addSuppressed(th122);
                                                                                                                                                        throw th5;
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                                th = th121;
                                                                                                                                                th5 = th;
                                                                                                                                                if (dVarB16 != null) {
                                                                                                                                                    throw th5;
                                                                                                                                                }
                                                                                                                                                Trace.endSection();
                                                                                                                                                throw th5;
                                                                                                                                            }
                                                                                                                                        } catch (Throwable th123) {
                                                                                                                                            th = th123;
                                                                                                                                        }
                                                                                                                                    } catch (Throwable th124) {
                                                                                                                                        th = th124;
                                                                                                                                        th4 = th;
                                                                                                                                        if (aVarA15 == null) {
                                                                                                                                            throw th4;
                                                                                                                                        }
                                                                                                                                        aVarA15.close();
                                                                                                                                        throw th4;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                if (aVarA15 != null) {
                                                                                                                                    aVarA15.close();
                                                                                                                                }
                                                                                                                                if (dVarB15 != null) {
                                                                                                                                    Trace.endSection();
                                                                                                                                }
                                                                                                                                if (aVarA14 != null) {
                                                                                                                                    aVarA14.close();
                                                                                                                                }
                                                                                                                                if (dVarB14 != null) {
                                                                                                                                    Trace.endSection();
                                                                                                                                }
                                                                                                                                dx dxVar5 = dx.DRAW;
                                                                                                                                dx dxVar6 = dx.POST_DRAW;
                                                                                                                                dx.a(dxVar5, dxVar6);
                                                                                                                                dx dxVar7 = dx.END_FRAME;
                                                                                                                                dx.a(dxVar6, dxVar7);
                                                                                                                                com.google.android.libraries.navigation.internal.nk.d dVarB34 = com.google.android.libraries.navigation.internal.nk.e.b("endFrame");
                                                                                                                                try {
                                                                                                                                    com.google.android.libraries.navigation.internal.nk.a aVarA32 = com.google.android.libraries.navigation.internal.nk.b.a("endFrame");
                                                                                                                                    try {
                                                                                                                                        this.f4562r.q();
                                                                                                                                        this.ad++;
                                                                                                                                        if (aVarA32 != null) {
                                                                                                                                            aVarA32.close();
                                                                                                                                        }
                                                                                                                                        if (dVarB34 != null) {
                                                                                                                                            Trace.endSection();
                                                                                                                                        }
                                                                                                                                        dx.a(dxVar7, dx.IDLE);
                                                                                                                                        int i17 = lrVar.f40144c;
                                                                                                                                        for (int i18 = i7; i18 < i17; i18++) {
                                                                                                                                            ((bx) erVarZ.get(i18)).a();
                                                                                                                                        }
                                                                                                                                        if (this.f4562r.f4663i) {
                                                                                                                                            o();
                                                                                                                                        }
                                                                                                                                        com.google.android.libraries.navigation.internal.nk.d dVarB35 = com.google.android.libraries.navigation.internal.nk.e.b("viewportLogging");
                                                                                                                                        try {
                                                                                                                                            com.google.android.libraries.navigation.internal.nk.a aVarA33 = com.google.android.libraries.navigation.internal.nk.b.a("viewportLogging");
                                                                                                                                            try {
                                                                                                                                                Iterator it5 = this.I.iterator();
                                                                                                                                                while (it5.hasNext()) {
                                                                                                                                                    ((Runnable) it5.next()).run();
                                                                                                                                                }
                                                                                                                                                if (aVarA33 != null) {
                                                                                                                                                    aVarA33.close();
                                                                                                                                                }
                                                                                                                                                if (dVarB35 != null) {
                                                                                                                                                    Trace.endSection();
                                                                                                                                                }
                                                                                                                                            } catch (Throwable th125) {
                                                                                                                                                if (aVarA33 == null) {
                                                                                                                                                    throw th125;
                                                                                                                                                }
                                                                                                                                                try {
                                                                                                                                                    aVarA33.close();
                                                                                                                                                    throw th125;
                                                                                                                                                } catch (Throwable th126) {
                                                                                                                                                    th125.addSuppressed(th126);
                                                                                                                                                    throw th125;
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        } catch (Throwable th127) {
                                                                                                                                            if (dVarB35 == null) {
                                                                                                                                                throw th127;
                                                                                                                                            }
                                                                                                                                            try {
                                                                                                                                                Trace.endSection();
                                                                                                                                                throw th127;
                                                                                                                                            } catch (Throwable th128) {
                                                                                                                                                th127.addSuppressed(th128);
                                                                                                                                                throw th127;
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    } catch (Throwable th129) {
                                                                                                                                        if (aVarA32 == null) {
                                                                                                                                            throw th129;
                                                                                                                                        }
                                                                                                                                        try {
                                                                                                                                            aVarA32.close();
                                                                                                                                            throw th129;
                                                                                                                                        } catch (Throwable th130) {
                                                                                                                                            th129.addSuppressed(th130);
                                                                                                                                            throw th129;
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                } catch (Throwable th131) {
                                                                                                                                    if (dVarB34 == null) {
                                                                                                                                        throw th131;
                                                                                                                                    }
                                                                                                                                    try {
                                                                                                                                        Trace.endSection();
                                                                                                                                        throw th131;
                                                                                                                                    } catch (Throwable th132) {
                                                                                                                                        th131.addSuppressed(th132);
                                                                                                                                        throw th131;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            } catch (Throwable th133) {
                                                                                                                                th = th133;
                                                                                                                                dVarB14 = dVarB14;
                                                                                                                                th4 = th;
                                                                                                                                if (aVarA15 == null) {
                                                                                                                                    throw th4;
                                                                                                                                }
                                                                                                                                aVarA15.close();
                                                                                                                                throw th4;
                                                                                                                            }
                                                                                                                        } catch (Throwable th134) {
                                                                                                                            th = th134;
                                                                                                                            dVarB14 = dVarB14;
                                                                                                                            th3 = th;
                                                                                                                            if (dVarB15 != null) {
                                                                                                                                throw th3;
                                                                                                                            }
                                                                                                                            try {
                                                                                                                                Trace.endSection();
                                                                                                                                throw th3;
                                                                                                                            } catch (Throwable th135) {
                                                                                                                                th3.addSuppressed(th135);
                                                                                                                                throw th3;
                                                                                                                            }
                                                                                                                        }
                                                                                                                    } catch (Throwable th136) {
                                                                                                                        th = th136;
                                                                                                                        th3 = th;
                                                                                                                        if (dVarB15 != null) {
                                                                                                                            throw th3;
                                                                                                                        }
                                                                                                                        Trace.endSection();
                                                                                                                        throw th3;
                                                                                                                    }
                                                                                                                } catch (Throwable th137) {
                                                                                                                    th = th137;
                                                                                                                    dVarB14 = dVarB14;
                                                                                                                    th2 = th;
                                                                                                                    if (aVarA14 != null) {
                                                                                                                        throw th2;
                                                                                                                    }
                                                                                                                    try {
                                                                                                                        aVarA14.close();
                                                                                                                        throw th2;
                                                                                                                    } catch (Throwable th138) {
                                                                                                                        th2.addSuppressed(th138);
                                                                                                                        throw th2;
                                                                                                                    }
                                                                                                                }
                                                                                                            } catch (Throwable th139) {
                                                                                                                th = th139;
                                                                                                                th2 = th;
                                                                                                                if (aVarA14 != null) {
                                                                                                                    throw th2;
                                                                                                                }
                                                                                                                aVarA14.close();
                                                                                                                throw th2;
                                                                                                            }
                                                                                                        } catch (Throwable th140) {
                                                                                                            th = th140;
                                                                                                            dVarB14 = dVarB14;
                                                                                                            th = th;
                                                                                                            if (dVarB14 != null) {
                                                                                                                throw th;
                                                                                                            }
                                                                                                            try {
                                                                                                                Trace.endSection();
                                                                                                                throw th;
                                                                                                            } catch (Throwable th141) {
                                                                                                                th.addSuppressed(th141);
                                                                                                                throw th;
                                                                                                            }
                                                                                                        }
                                                                                                    } catch (Throwable th142) {
                                                                                                        th = th142;
                                                                                                        th = th;
                                                                                                        if (dVarB14 != null) {
                                                                                                            throw th;
                                                                                                        }
                                                                                                        Trace.endSection();
                                                                                                        throw th;
                                                                                                    }
                                                                                                } catch (Throwable th143) {
                                                                                                    if (aVarA12 == null) {
                                                                                                        throw th143;
                                                                                                    }
                                                                                                    try {
                                                                                                        aVarA12.close();
                                                                                                        throw th143;
                                                                                                    } catch (Throwable th144) {
                                                                                                        th143.addSuppressed(th144);
                                                                                                        throw th143;
                                                                                                    }
                                                                                                    if (aVarA9 == null) {
                                                                                                        throw th;
                                                                                                    }
                                                                                                    aVarA9.close();
                                                                                                    throw th;
                                                                                                }
                                                                                            } catch (Throwable th145) {
                                                                                                if (dVarB12 == null) {
                                                                                                    throw th145;
                                                                                                }
                                                                                                try {
                                                                                                    Trace.endSection();
                                                                                                    throw th145;
                                                                                                } catch (Throwable th146) {
                                                                                                    th145.addSuppressed(th146);
                                                                                                    throw th145;
                                                                                                }
                                                                                                if (dVarB9 == null) {
                                                                                                    throw th;
                                                                                                }
                                                                                                Trace.endSection();
                                                                                                throw th;
                                                                                            }
                                                                                        } catch (Throwable th147) {
                                                                                            if (aVarA11 == null) {
                                                                                                throw th147;
                                                                                            }
                                                                                            try {
                                                                                                aVarA11.close();
                                                                                                throw th147;
                                                                                            } catch (Throwable th148) {
                                                                                                th147.addSuppressed(th148);
                                                                                                throw th147;
                                                                                            }
                                                                                            if (aVarA9 == null) {
                                                                                                throw th;
                                                                                            }
                                                                                            aVarA9.close();
                                                                                            throw th;
                                                                                        }
                                                                                    } catch (Throwable th149) {
                                                                                        if (dVarB11 == null) {
                                                                                            throw th149;
                                                                                        }
                                                                                        try {
                                                                                            Trace.endSection();
                                                                                            throw th149;
                                                                                        } catch (Throwable th150) {
                                                                                            th149.addSuppressed(th150);
                                                                                            throw th149;
                                                                                        }
                                                                                        if (dVarB9 == null) {
                                                                                            throw th;
                                                                                        }
                                                                                        Trace.endSection();
                                                                                        throw th;
                                                                                    }
                                                                                } catch (Throwable th151) {
                                                                                    if (aVarA10 == null) {
                                                                                        throw th151;
                                                                                    }
                                                                                    try {
                                                                                        aVarA10.close();
                                                                                        throw th151;
                                                                                    } catch (Throwable th152) {
                                                                                        th151.addSuppressed(th152);
                                                                                        throw th151;
                                                                                    }
                                                                                    if (aVarA9 == null) {
                                                                                        throw th;
                                                                                    }
                                                                                    aVarA9.close();
                                                                                    throw th;
                                                                                }
                                                                            } catch (Throwable th153) {
                                                                                if (dVarB10 == null) {
                                                                                    throw th153;
                                                                                }
                                                                                try {
                                                                                    Trace.endSection();
                                                                                    throw th153;
                                                                                } catch (Throwable th154) {
                                                                                    th153.addSuppressed(th154);
                                                                                    throw th153;
                                                                                }
                                                                                if (dVarB9 == null) {
                                                                                    throw th;
                                                                                }
                                                                                Trace.endSection();
                                                                                throw th;
                                                                            }
                                                                        } catch (Throwable th155) {
                                                                            if (aVarA9 == null) {
                                                                                throw th155;
                                                                            }
                                                                            aVarA9.close();
                                                                            throw th155;
                                                                        }
                                                                    } catch (Throwable th156) {
                                                                        if (dVarB9 == null) {
                                                                            throw th156;
                                                                        }
                                                                        Trace.endSection();
                                                                        throw th156;
                                                                    }
                                                                } catch (Throwable th157) {
                                                                    if (aVarA8 == null) {
                                                                        throw th157;
                                                                    }
                                                                    try {
                                                                        aVarA8.close();
                                                                        throw th157;
                                                                    } catch (Throwable th158) {
                                                                        th157.addSuppressed(th158);
                                                                        throw th157;
                                                                    }
                                                                    if (aVarA2 == null) {
                                                                        throw th;
                                                                    }
                                                                    aVarA2.close();
                                                                    throw th;
                                                                }
                                                            } catch (Throwable th159) {
                                                                if (dVarB8 == null) {
                                                                    throw th159;
                                                                }
                                                                try {
                                                                    Trace.endSection();
                                                                    throw th159;
                                                                } catch (Throwable th160) {
                                                                    th159.addSuppressed(th160);
                                                                    throw th159;
                                                                }
                                                                if (dVarB2 == null) {
                                                                    throw th;
                                                                }
                                                                Trace.endSection();
                                                                throw th;
                                                            }
                                                        } catch (Throwable th161) {
                                                            if (aVarA7 == null) {
                                                                throw th161;
                                                            }
                                                            try {
                                                                aVarA7.close();
                                                                throw th161;
                                                            } catch (Throwable th162) {
                                                                th161.addSuppressed(th162);
                                                                throw th161;
                                                            }
                                                            if (aVarA2 == null) {
                                                                throw th;
                                                            }
                                                            aVarA2.close();
                                                            throw th;
                                                        }
                                                    } catch (Throwable th163) {
                                                        if (dVarB7 == null) {
                                                            throw th163;
                                                        }
                                                        try {
                                                            Trace.endSection();
                                                            throw th163;
                                                        } catch (Throwable th164) {
                                                            th163.addSuppressed(th164);
                                                            throw th163;
                                                        }
                                                        if (dVarB2 == null) {
                                                            throw th;
                                                        }
                                                        Trace.endSection();
                                                        throw th;
                                                    }
                                                } catch (Throwable th165) {
                                                    if (aVarA5 != null) {
                                                        throw th165;
                                                    }
                                                    aVarA5.close();
                                                    throw th165;
                                                    if (aVarA2 == null) {
                                                        throw th;
                                                    }
                                                    aVarA2.close();
                                                    throw th;
                                                }
                                            } catch (Throwable th166) {
                                                if (dVarB5 != null) {
                                                    throw th166;
                                                }
                                                Trace.endSection();
                                                throw th166;
                                                if (dVarB2 == null) {
                                                    throw th;
                                                }
                                                Trace.endSection();
                                                throw th;
                                            }
                                        } catch (Throwable th167) {
                                            if (aVarA4 == null) {
                                                throw th167;
                                            }
                                            try {
                                                aVarA4.close();
                                                throw th167;
                                            } catch (Throwable th168) {
                                                th167.addSuppressed(th168);
                                                throw th167;
                                            }
                                            if (aVarA2 == null) {
                                                throw th;
                                            }
                                            aVarA2.close();
                                            throw th;
                                        }
                                    } catch (Throwable th169) {
                                        if (dVarB4 == null) {
                                            throw th169;
                                        }
                                        try {
                                            Trace.endSection();
                                            throw th169;
                                        } catch (Throwable th170) {
                                            th169.addSuppressed(th170);
                                            throw th169;
                                        }
                                        if (dVarB2 == null) {
                                            throw th;
                                        }
                                        Trace.endSection();
                                        throw th;
                                    }
                                } catch (Throwable th171) {
                                    dm dmVar3 = this.f4561q;
                                    if (dmVar3 == null) {
                                        throw th171;
                                    }
                                    dmVar3.d();
                                    throw th171;
                                }
                            } catch (Throwable th172) {
                                if (aVarA3 == null) {
                                    throw th172;
                                }
                                try {
                                    aVarA3.close();
                                    throw th172;
                                } catch (Throwable th173) {
                                    th172.addSuppressed(th173);
                                    throw th172;
                                }
                                if (aVarA2 == null) {
                                    throw th;
                                }
                                aVarA2.close();
                                throw th;
                            }
                        } catch (Throwable th174) {
                            if (dVarB3 == null) {
                                throw th174;
                            }
                            try {
                                Trace.endSection();
                                throw th174;
                            } catch (Throwable th175) {
                                th174.addSuppressed(th175);
                                throw th174;
                            }
                            if (dVarB2 == null) {
                                throw th;
                            }
                            Trace.endSection();
                            throw th;
                        }
                    } catch (Throwable th176) {
                        if (aVarA2 == null) {
                            throw th176;
                        }
                        aVarA2.close();
                        throw th176;
                    }
                } catch (Throwable th177) {
                    if (dVarB2 == null) {
                        throw th177;
                    }
                    Trace.endSection();
                    throw th177;
                }
            } catch (Throwable th178) {
                if (aVarA == null) {
                    throw th178;
                }
                try {
                    aVarA.close();
                    throw th178;
                } catch (Throwable th179) {
                    th178.addSuppressed(th179);
                    throw th178;
                }
            }
        } catch (Throwable th180) {
            if (dVarB == null) {
                throw th180;
            }
            try {
                Trace.endSection();
                throw th180;
            } catch (Throwable th181) {
                th180.addSuppressed(th181);
                throw th180;
            }
        }
    }

    public final void h(ak akVar) {
        ((du) this.X.get(akVar.x().ordinal())).d(akVar);
        dm dmVar = this.f4561q;
        if (dmVar != null) {
            dmVar.b();
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bt
    public final void i() {
        com.google.android.libraries.navigation.internal.yc.er erVarZ = z();
        int i7 = ((lr) erVarZ).f40144c;
        for (int i8 = 0; i8 < i7; i8++) {
            ((bx) erVarZ.get(i8)).d();
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bt
    public final void j() {
        ThreadLocal threadLocal = dx.f4935i;
        if (threadLocal.get() == dx.INVALID) {
            threadLocal.set(dx.IDLE);
            dx.f4936j = System.nanoTime();
            dx.f4937k = 0;
            Arrays.fill(dx.f4938l, 0L);
            Arrays.fill(dx.f4939m, 0L);
        }
        if (this.f4562r.B()) {
            com.google.android.libraries.navigation.internal.yc.er erVar = this.X;
            for (int i7 = 0; i7 < ((lr) erVar).f40144c; i7++) {
                ((du) erVar.get(i7)).e();
            }
            n nVar = this.ag;
            nVar.f5126a = null;
            nVar.f5128c = 0;
            nVar.f5129d = 0;
            nVar.f5130e = 0;
            nVar.f5131f = 0;
            nVar.f5132g = 0;
            nVar.f5133h = 0;
            nVar.f5134i = 0;
            nVar.f5135j = 0;
        }
        LabelRenderer labelRenderer = this.ac;
        if (labelRenderer != null) {
            labelRenderer.f4458b.e();
            LayeredLabelRenderer layeredLabelRenderer = labelRenderer.f4457a;
            if (layeredLabelRenderer != null) {
                layeredLabelRenderer.f4469d.e();
            }
            this.ac = null;
        }
        br brVar = this.f4562r;
        if (brVar.B()) {
            brVar.f4656b = -1;
            while (true) {
                bs bsVar = brVar.f4665k;
                if (bsVar == null) {
                    break;
                } else {
                    brVar.y(bsVar);
                }
            }
            Iterator it = brVar.f4669o.values().iterator();
            while (it.hasNext()) {
                ((eb) it.next()).f4949w = 0;
            }
            fb fbVar = brVar.f4666l;
            if (fbVar != null) {
                fbVar.d(true);
                brVar.f4666l = null;
            }
        }
        this.f4562r.f4656b = Process.myTid();
        br.f4653a++;
        com.google.android.libraries.navigation.internal.yc.er erVar2 = this.X;
        for (int i8 = 0; i8 < ((lr) erVar2).f40144c; i8++) {
            ((du) erVar2.get(i8)).a(this.f4562r);
        }
        this.ac = new LabelRenderer(this, this.f4562r);
        n nVar2 = this.ag;
        br brVar2 = this.f4562r;
        com.google.android.libraries.navigation.internal.ya.ar.k(nVar2.f5126a == null);
        nVar2.f5126a = brVar2;
        q qVar = nVar2.f5127b;
        o oVar = qVar.f5152d;
        int iA = brVar2.a(qVar.f5149a, qVar.f5150b, new String[]{oVar.f5138a, oVar.f5139b});
        nVar2.f5128c = iA;
        nVar2.f5129d = brVar2.b(iA, nVar2.f5127b.f5151c.f5140a);
        nVar2.f5130e = brVar2.b(nVar2.f5128c, nVar2.f5127b.f5151c.f5141b);
        nVar2.f5131f = brVar2.b(nVar2.f5128c, nVar2.f5127b.f5151c.f5145f);
        nVar2.f5132g = brVar2.b(nVar2.f5128c, nVar2.f5127b.f5151c.f5142c);
        nVar2.f5133h = brVar2.b(nVar2.f5128c, nVar2.f5127b.f5151c.f5146g);
        nVar2.f5134i = brVar2.b(nVar2.f5128c, nVar2.f5127b.f5151c.f5143d);
        nVar2.f5135j = brVar2.b(nVar2.f5128c, nVar2.f5127b.f5151c.f5144e);
        nVar2.f5136k = brVar2.b(nVar2.f5128c, nVar2.f5127b.f5151c.f5147h);
        nVar2.f5137l = brVar2.b(nVar2.f5128c, nVar2.f5127b.f5151c.f5148i);
        this.f4564t = new eg(this.f4562r);
        this.af = new l(this.f4562r);
        com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("labelAtlas2.resetContext");
        try {
            com.google.android.libraries.navigation.internal.nk.a aVarA = com.google.android.libraries.navigation.internal.nk.b.a("labelAtlas2.resetContext");
            try {
                this.f4557m.h(this.f4562r);
                if (aVarA != null) {
                    aVarA.close();
                }
                if (dVarB != null) {
                    Trace.endSection();
                }
                com.google.android.libraries.navigation.internal.nk.d dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("calloutAtlas2.resetContext");
                try {
                    com.google.android.libraries.navigation.internal.nk.a aVarA2 = com.google.android.libraries.navigation.internal.nk.b.a("calloutAtlas2.resetContext");
                    try {
                        this.f4558n.h(this.f4562r);
                        if (aVarA2 != null) {
                            aVarA2.close();
                        }
                        if (dVarB2 != null) {
                            Trace.endSection();
                        }
                        if (this.f4559o != null) {
                            com.google.android.libraries.navigation.internal.nk.d dVarB3 = com.google.android.libraries.navigation.internal.nk.e.b("areaAtlas2.resetContext");
                            try {
                                com.google.android.libraries.navigation.internal.nk.a aVarA3 = com.google.android.libraries.navigation.internal.nk.b.a("areaAtlas2.resetContext");
                                try {
                                    this.f4559o.h(this.f4562r);
                                    if (aVarA3 != null) {
                                        aVarA3.close();
                                    }
                                    if (dVarB3 != null) {
                                        Trace.endSection();
                                    }
                                } catch (Throwable th) {
                                    if (aVarA3 != null) {
                                        try {
                                            aVarA3.close();
                                        } catch (Throwable th2) {
                                            th.addSuppressed(th2);
                                        }
                                    }
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                if (dVarB3 != null) {
                                    try {
                                        Trace.endSection();
                                    } catch (Throwable th4) {
                                        th3.addSuppressed(th4);
                                    }
                                }
                                throw th3;
                            }
                        }
                        this.ae = new de(this);
                        bs bsVarE = this.f4562r.e("dimmer");
                        this.ai = bsVarE;
                        this.f4562r.Y(bsVarE, 1, 1, 1, 2, new int[]{-2142220208});
                        com.google.android.libraries.navigation.internal.yc.er erVarZ = z();
                        int i9 = ((lr) erVarZ).f40144c;
                        for (int i10 = 0; i10 < i9; i10++) {
                            ((bx) erVarZ.get(i10)).e();
                        }
                    } catch (Throwable th5) {
                        if (aVarA2 != null) {
                            try {
                                aVarA2.close();
                            } catch (Throwable th6) {
                                th5.addSuppressed(th6);
                            }
                        }
                        throw th5;
                    }
                } catch (Throwable th7) {
                    if (dVarB2 != null) {
                        try {
                            Trace.endSection();
                        } catch (Throwable th8) {
                            th7.addSuppressed(th8);
                        }
                    }
                    throw th7;
                }
            } catch (Throwable th9) {
                if (aVarA != null) {
                    try {
                        aVarA.close();
                    } catch (Throwable th10) {
                        th9.addSuppressed(th10);
                    }
                }
                throw th9;
            }
        } catch (Throwable th11) {
            if (dVarB != null) {
                try {
                    Trace.endSection();
                } catch (Throwable th12) {
                    th11.addSuppressed(th12);
                }
            }
            throw th11;
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bt
    public final void k() {
    }

    public final synchronized void l(Runnable runnable) {
        this.D.add(runnable);
    }

    public final void m(ak akVar) {
        an anVar = this.f4549e;
        boolean zE = anVar.e();
        anVar.d(akVar);
        A(zE);
    }

    public final void n(Runnable runnable) {
        this.H.remove(runnable);
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bt
    public final void o() {
        if (this.aj.get()) {
            return;
        }
        this.ab.c(Boolean.TRUE);
        this.aa.set(true);
        Runnable runnable = this.Y;
        if (runnable != null) {
            runnable.run();
        }
        com.google.android.libraries.navigation.internal.yc.er erVarZ = z();
        int i7 = ((lr) erVarZ).f40144c;
        for (int i8 = 0; i8 < i7; i8++) {
            ((bx) erVarZ.get(i8)).c();
        }
    }

    public final synchronized void p(Runnable runnable) {
        this.E.add(runnable);
    }

    public final synchronized void q(Runnable runnable) {
        this.G.add(runnable);
    }

    public final synchronized void r(Runnable runnable) {
        if (this.D.contains(runnable)) {
            this.E.add(runnable);
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bt
    public final void s(Runnable runnable) {
        this.Y = runnable;
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bt
    public final void t(Runnable runnable) {
        this.Z = runnable;
    }

    public final synchronized void u() {
        this.D.clear();
        this.E.clear();
    }

    public final synchronized void v(Runnable runnable) {
        this.D.remove(runnable);
        this.E.remove(runnable);
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bt
    public final void w() {
        dj djVarA = this.f4549e.a();
        if (djVarA == null) {
            return;
        }
        dm dmVar = this.f4561q;
        if (dmVar != null) {
            dmVar.a();
        }
        try {
            djVarA.a(this.f4562r, this.X, this.f4561q);
            if (this.f4561q != null) {
            }
        } finally {
            dm dmVar2 = this.f4561q;
            if (dmVar2 != null) {
                dmVar2.d();
            }
        }
    }

    @Override // com.google.android.libraries.geo.mapcore.renderer.bt
    public final boolean x() {
        return !this.f4549e.e();
    }

    public final boolean y() {
        return this.aa.get();
    }
}
