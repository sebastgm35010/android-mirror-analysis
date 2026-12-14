package com.google.android.libraries.navigation.internal.jc;

import android.app.AlertDialog;
import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.view.View;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.libraries.navigation.internal.abb.kx;
import com.google.android.libraries.navigation.internal.abb.se;
import com.google.android.libraries.navigation.internal.abb.sf;
import com.google.android.libraries.navigation.internal.acn.aj;
import com.google.android.libraries.navigation.internal.acn.ak;
import com.google.android.libraries.navigation.internal.acn.al;
import com.google.android.libraries.navigation.internal.acn.v;
import com.google.android.libraries.navigation.internal.aco.bm;
import com.google.android.libraries.navigation.internal.aco.dm;
import com.google.android.libraries.navigation.internal.aco.fr;
import com.google.android.libraries.navigation.internal.acr.u;
import com.google.android.libraries.navigation.internal.acr.w;
import com.google.android.libraries.navigation.internal.acr.y;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.dg;
import com.google.android.libraries.navigation.internal.adz.m;
import com.google.android.libraries.navigation.internal.aef.kp;
import com.google.android.libraries.navigation.internal.aef.kq;
import com.google.android.libraries.navigation.internal.hw.k;
import com.google.android.libraries.navigation.internal.ju.ab;
import com.google.android.libraries.navigation.internal.mk.at;
import com.google.android.libraries.navigation.internal.mk.cs;
import com.google.android.libraries.navigation.internal.mu.ah;
import com.google.android.libraries.navigation.internal.mu.j;
import com.google.android.libraries.navigation.internal.wf.bl;
import com.google.android.libraries.navigation.internal.ya.an;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.em;
import com.google.android.libraries.navigation.internal.ys.p;
import com.google.android.libraries.navigation.internal.yt.l;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class h implements com.google.android.libraries.navigation.internal.jb.a {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final al f26793u;
    private final com.google.android.libraries.navigation.internal.ek.b A;
    private final com.google.android.libraries.navigation.internal.jp.h B;
    private final PackageManager C;
    private final com.google.android.libraries.navigation.internal.qh.h D;
    private final boolean E;
    private final boolean F;
    private com.google.android.libraries.navigation.internal.zp.d G;
    private com.google.android.libraries.navigation.internal.zp.d H;
    private com.google.android.libraries.navigation.internal.zp.d I;
    private CharSequence J;
    private CharSequence K;
    private CharSequence L;
    private CharSequence M;
    private CharSequence N;
    private String O;
    private ab P;
    private long Q;
    private y R;
    private final com.google.android.libraries.navigation.internal.he.f S;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.gs.e f26794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.qi.g f26795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f26796c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f26797d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aei.a f26798e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final at f26799f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.jb.a.EnumC0112a f26800g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CharSequence f26801h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ah f26802i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public fr f26803j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f26804k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public CharSequence f26805l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f26806m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f26807n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f26808o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f26809p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f26810q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final g f26811r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final bl f26812s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.hw.c f26813v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f26814w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aei.a f26815x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ek.a f26816y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.jh.a f26817z;

    static {
        ak akVar = (ak) al.f13174a.q();
        int i7 = v.f13298e;
        if (!akVar.f15117b.G()) {
            akVar.x();
        }
        bi biVar = akVar.f15117b;
        al alVar = (al) biVar;
        int i8 = i7 - 1;
        if (i7 == 0) {
            throw null;
        }
        alVar.f13182h = i8;
        alVar.f13176b |= 65536;
        int i9 = p.f40874w.f40853a;
        if (!biVar.G()) {
            akVar.x();
        }
        al alVar2 = (al) akVar.f15117b;
        alVar2.f13176b |= 64;
        alVar2.f13179e = i9;
        f26793u = (al) akVar.v();
    }

    public h(com.google.android.libraries.navigation.internal.hw.c cVar, com.google.android.libraries.navigation.internal.aei.a aVar, com.google.android.libraries.navigation.internal.aei.a aVar2, com.google.android.libraries.navigation.internal.aei.a aVar3, com.google.android.libraries.navigation.internal.jp.h hVar, com.google.android.libraries.navigation.internal.qh.h hVar2, com.google.android.libraries.navigation.internal.he.b bVar, com.google.android.libraries.navigation.internal.he.f fVar, at atVar, Executor executor, com.google.android.libraries.navigation.internal.gk.d dVar, com.google.android.libraries.navigation.internal.ek.a aVar4, com.google.android.libraries.navigation.internal.jh.a aVar5, com.google.android.libraries.navigation.internal.ek.b bVar2, bl blVar, Context context, com.google.android.libraries.navigation.internal.sx.d dVar2) {
        a aVar6 = new a(this);
        this.f26794a = aVar6;
        this.f26795b = new c(this);
        this.f26811r = new g(this);
        this.f26796c = executor;
        this.f26812s = blVar;
        this.f26797d = context;
        this.f26813v = cVar;
        this.f26814w = aVar;
        this.f26798e = aVar2;
        this.f26815x = aVar3;
        this.f26816y = aVar4;
        this.f26817z = aVar5;
        this.A = bVar2;
        this.B = hVar;
        this.C = context.getPackageManager();
        this.D = hVar2;
        this.E = true;
        this.f26799f = atVar;
        this.F = true;
        this.S = fVar;
        this.f26801h = context.getString(com.google.android.libraries.navigation.internal.f.h.F);
        com.google.android.libraries.navigation.internal.zp.d dVar3 = com.google.android.libraries.navigation.internal.zp.d.f42550a;
        this.G = dVar3;
        this.H = dVar3;
        this.I = dVar3;
        this.f26800g = com.google.android.libraries.navigation.internal.jb.a.EnumC0112a.LOADING;
        this.R = y.UNKNOWN_INCIDENT_TYPE;
        boolean z6 = dVar.z().f16389c;
        if (dVar2.s() != null && dVar2.t() != null) {
            T(dVar2);
            this.f26800g = com.google.android.libraries.navigation.internal.jb.a.EnumC0112a.LOADED;
            return;
        }
        kp kpVar = (kp) kq.f17457a.q();
        kpVar.c(dVar2.b());
        if (!kpVar.f15117b.G()) {
            kpVar.x();
        }
        kq.e((kq) kpVar.f15117b);
        bVar.a((kq) kpVar.v(), aVar6, executor);
    }

    private final cs.a U(int i7, int i8) {
        if (!x().booleanValue() || !D().booleanValue()) {
            return cs.a.f28838a;
        }
        if (this.A != null) {
            throw null;
        }
        se seVar = (se) sf.f9844a.q();
        al alVar = f26793u;
        if (!seVar.f15117b.G()) {
            seVar.x();
        }
        sf sfVar = (sf) seVar.f15117b;
        alVar.getClass();
        sfVar.f9847c = alVar;
        sfVar.f9846b |= 1;
        if (!seVar.f15117b.G()) {
            seVar.x();
        }
        bi biVar = seVar.f15117b;
        sf sfVar2 = (sf) biVar;
        int i9 = i8 - 1;
        if (i8 == 0) {
            throw null;
        }
        sfVar2.f9848d = i9;
        sfVar2.f9846b |= 2;
        if (!biVar.G()) {
            seVar.x();
        }
        bi biVar2 = seVar.f15117b;
        sf sfVar3 = (sf) biVar2;
        int i10 = i7 - 1;
        if (i7 == 0) {
            throw null;
        }
        sfVar3.f9849e = i10;
        sfVar3.f9846b |= 4;
        y yVar = this.R;
        if (!biVar2.G()) {
            seVar.x();
        }
        bi biVar3 = seVar.f15117b;
        sf sfVar4 = (sf) biVar3;
        sfVar4.f9850f = yVar.f14728x;
        sfVar4.f9846b |= 8;
        long j7 = this.Q;
        if (!biVar3.G()) {
            seVar.x();
        }
        sf sfVar5 = (sf) seVar.f15117b;
        sfVar5.f9846b |= 16;
        sfVar5.f9851g = j7;
        this.S.a((sf) seVar.v(), this.f26811r, this.f26796c);
        this.f26806m = true;
        this.f26799f.a(this);
        return cs.a.f28838a;
    }

    @Override // com.google.android.libraries.navigation.internal.jb.a
    public Boolean A() {
        return Boolean.valueOf(!this.E);
    }

    @Override // com.google.android.libraries.navigation.internal.jb.a
    public Boolean B() {
        return Boolean.FALSE;
    }

    @Override // com.google.android.libraries.navigation.internal.jb.a
    public Boolean C() {
        return Boolean.FALSE;
    }

    @Override // com.google.android.libraries.navigation.internal.jb.a
    public Boolean D() {
        boolean z6 = false;
        if (x().booleanValue() && !this.f26806m) {
            z6 = true;
        }
        return Boolean.valueOf(z6);
    }

    @Override // com.google.android.libraries.navigation.internal.jb.a
    public Boolean E() {
        if (this.A == null) {
            return Boolean.FALSE;
        }
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.jb.a
    public CharSequence F() {
        return this.J;
    }

    @Override // com.google.android.libraries.navigation.internal.jb.a
    public CharSequence G() {
        com.google.android.libraries.navigation.internal.dt.b bVarA = (((an) this.f26815x.a()).g() && !TextUtils.isEmpty(this.M)) ? ((com.google.android.libraries.navigation.internal.dt.c) ((an) this.f26815x.a()).c()).a() : null;
        if (bVarA == null) {
            return null;
        }
        String string = this.f26797d.getString(com.google.android.libraries.navigation.internal.je.b.f26842e);
        kx kxVar = bVarA.f23142a.f9283c;
        if (kxVar == null) {
            kxVar = kx.f9275a;
        }
        return string + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + kxVar.f9279d;
    }

    @Override // com.google.android.libraries.navigation.internal.jb.a
    public CharSequence H() {
        return this.f26801h;
    }

    @Override // com.google.android.libraries.navigation.internal.jb.a
    public CharSequence I() {
        return this.f26804k;
    }

    @Override // com.google.android.libraries.navigation.internal.jb.a
    public CharSequence J() {
        return this.f26805l;
    }

    @Override // com.google.android.libraries.navigation.internal.jb.a
    public CharSequence K() {
        return this.K;
    }

    @Override // com.google.android.libraries.navigation.internal.jb.a
    public CharSequence L() {
        return this.L;
    }

    @Override // com.google.android.libraries.navigation.internal.jb.a
    public String M() {
        fr frVar = this.f26803j;
        if (frVar != null) {
            String str = frVar.f13894f;
            if (!str.isEmpty()) {
                return str;
            }
        }
        return this.f26797d.getString(com.google.android.libraries.navigation.internal.je.b.f26839b);
    }

    @Override // com.google.android.libraries.navigation.internal.jb.a
    public String N() {
        return this.I.f42554d;
    }

    @Override // com.google.android.libraries.navigation.internal.jb.a
    public String O() {
        return this.H.f42554d;
    }

    @Override // com.google.android.libraries.navigation.internal.jb.a
    public String P() {
        return this.G.f42554d;
    }

    @Override // com.google.android.libraries.navigation.internal.jb.a
    public String Q() {
        return this.f26797d.getString(com.google.android.libraries.navigation.internal.je.b.f26844g);
    }

    @Override // com.google.android.libraries.navigation.internal.jb.a
    public String R() {
        return this.f26797d.getString(com.google.android.libraries.navigation.internal.je.b.f26845h);
    }

    public void S() {
        boolean z6;
        ar.k(s().booleanValue());
        try {
            z6 = true;
            this.C.getPackageInfo("com.waze", 1);
        } catch (PackageManager.NameNotFoundException unused) {
            z6 = false;
        }
        new AlertDialog.Builder(this.f26797d).setTitle(com.google.android.libraries.navigation.internal.je.b.f26852o).setMessage(z6 ? com.google.android.libraries.navigation.internal.je.b.f26847j : com.google.android.libraries.navigation.internal.je.b.f26848k).setNegativeButton(com.google.android.libraries.navigation.internal.je.b.f26849l, new f()).setPositiveButton(z6 ? com.google.android.libraries.navigation.internal.je.b.f26851n : com.google.android.libraries.navigation.internal.je.b.f26850m, new e(this, z6)).show();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX WARN: Code duplicated, block: B:12:0x0026  */
    /* JADX WARN: Code duplicated, block: B:15:0x0038  */
    /* JADX WARN: Code duplicated, block: B:17:0x003c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0076  */
    /* JADX WARN: Code duplicated, block: B:28:0x0092  */
    /* JADX WARN: Code duplicated, block: B:29:0x009b  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:7:0x000f  */
    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    final void T(com.google.android.libraries.navigation.internal.sx.d dVar) {
        em emVar;
        String strS;
        Context context;
        float fA;
        com.google.android.libraries.navigation.internal.jp.h hVar;
        bm bmVarI;
        bm.a aVarB;
        com.google.android.libraries.navigation.internal.hw.c cVar;
        bm.a aVarB2;
        float seconds;
        int iRound;
        k kVarE;
        String strS2;
        com.google.android.libraries.navigation.internal.zp.d dVar2;
        com.google.android.libraries.navigation.internal.zp.d dVar3;
        dm dmVarM = dVar.m();
        if (dmVarM != null) {
            switch (dmVarM) {
                case INCIDENT_ROAD_CLOSED:
                case INCIDENT_SPEED_TRAP:
                case INCIDENT_SPEED_CAMERA:
                case INCIDENT_SUSPECTED_JAM:
                case INCIDENT_SUSPECTED_CLOSURE:
                case INCIDENT_LANE_CLOSURE:
                case INCIDENT_STALLED_VEHICLE:
                case INCIDENT_OBJECT_ON_ROAD:
                case INCIDENT_POLICE_PRESENCE:
                case INCIDENT_MOBILE_SPEED_CAMERA:
                case INCIDENT_ICE:
                case INCIDENT_SNOW:
                case INCIDENT_FOG:
                case INCIDENT_FLOOD:
                case INCIDENT_CHECKPOINT:
                case INCIDENT_RAILROAD_CROSSING:
                case INCIDENT_TRAFFIC_LIGHT:
                case INCIDENT_STOP_SIGN:
                    dm dmVarM2 = dVar.m();
                    String strX = dVar.x();
                    if (dmVarM2 != dm.INCIDENT_CHECKPOINT || strX == null) {
                        strX = dVar.p();
                    }
                    this.f26801h = strX;
                    break;
                case INCIDENT_CRASH:
                case INCIDENT_CONSTRUCTION:
                case INCIDENT_JAM:
                case INCIDENT_SPEED_LIMIT:
                case INCIDENT_HAZARD:
                case INCIDENT_BROKEN_TRAFFIC_LIGHT:
                case INCIDENT_POTHOLE:
                case INCIDENT_WEATHER:
                case INCIDENT_SLIPPERY_ROAD:
                default:
                    emVar = new em();
                    strS = dVar.s();
                    if (TextUtils.isEmpty(strS)) {
                        context = this.f26797d;
                        if (context != null) {
                            emVar.h(context.getString(com.google.android.libraries.navigation.internal.je.b.f26838a));
                        }
                    } else {
                        emVar.h(strS);
                    }
                    fA = dVar.a();
                    if (fA > 0.0f) {
                        hVar = this.B;
                        if (hVar != null) {
                            com.google.android.libraries.navigation.internal.jp.g gVarC = hVar.c();
                            com.google.android.libraries.navigation.internal.ju.y yVar = new com.google.android.libraries.navigation.internal.ju.y();
                            yVar.f27002b = dVar.q();
                            yVar.d(dVar.z());
                            gVarC.b(com.google.android.libraries.navigation.internal.jn.d.d(yVar.b(), m.f15963q));
                        }
                        bmVarI = dVar.I();
                        if (bmVarI != null) {
                            aVarB = null;
                        } else {
                            aVarB = null;
                        }
                        cVar = this.f26813v;
                        ar.q(cVar);
                        aVarB2 = cVar.b(aVarB);
                        seconds = fA * TimeUnit.HOURS.toSeconds(1L);
                        bm.a aVar = bm.a.KILOMETERS;
                        if (aVarB2.ordinal() != 0) {
                            iRound = Math.round(seconds / 1609.344f);
                        } else {
                            iRound = Math.round(seconds / 1000.0f);
                        }
                        if (aVarB2.ordinal() != 0) {
                            kVarE = cVar.f26077b.e(com.google.android.libraries.navigation.internal.f.h.f24306z);
                        } else {
                            kVarE = cVar.f26077b.e(com.google.android.libraries.navigation.internal.f.h.f24305y);
                        }
                        kVarE.a(Integer.toString(iRound));
                        emVar.h(kVarE.b());
                    }
                    this.f26801h = TextUtils.join(" · ", emVar.g());
                    break;
            }
        } else {
            emVar = new em();
            strS = dVar.s();
            if (TextUtils.isEmpty(strS)) {
                emVar.h(strS);
            } else {
                context = this.f26797d;
                if (context != null) {
                    emVar.h(context.getString(com.google.android.libraries.navigation.internal.je.b.f26838a));
                }
            }
            fA = dVar.a();
            if (fA > 0.0f) {
                hVar = this.B;
                if (hVar != null) {
                    com.google.android.libraries.navigation.internal.jp.g gVarC2 = hVar.c();
                    com.google.android.libraries.navigation.internal.ju.y yVar2 = new com.google.android.libraries.navigation.internal.ju.y();
                    yVar2.f27002b = dVar.q();
                    yVar2.d(dVar.z());
                    gVarC2.b(com.google.android.libraries.navigation.internal.jn.d.d(yVar2.b(), m.f15963q));
                }
                bmVarI = dVar.I();
                if (bmVarI != null || (bmVarI.f13467b & 4) == 0) {
                    aVarB = null;
                } else {
                    aVarB = bm.a.b(bmVarI.f13469d);
                    if (aVarB == null) {
                        aVarB = bm.a.REGIONAL;
                    }
                }
                cVar = this.f26813v;
                ar.q(cVar);
                aVarB2 = cVar.b(aVarB);
                seconds = fA * TimeUnit.HOURS.toSeconds(1L);
                bm.a aVar2 = bm.a.KILOMETERS;
                if (aVarB2.ordinal() != 0) {
                    iRound = Math.round(seconds / 1609.344f);
                } else {
                    iRound = Math.round(seconds / 1000.0f);
                }
                if (aVarB2.ordinal() != 0) {
                    kVarE = cVar.f26077b.e(com.google.android.libraries.navigation.internal.f.h.f24306z);
                } else {
                    kVarE = cVar.f26077b.e(com.google.android.libraries.navigation.internal.f.h.f24305y);
                }
                kVarE.a(Integer.toString(iRound));
                emVar.h(kVarE.b());
            }
            this.f26801h = TextUtils.join(" · ", emVar.g());
        }
        dm dmVarM3 = dVar.m();
        if (dmVarM3 != null) {
            switch (dmVarM3) {
                case INCIDENT_ROAD_CLOSED:
                case INCIDENT_SUSPECTED_CLOSURE:
                case INCIDENT_CHECKPOINT:
                    strS2 = dVar.s();
                    break;
                case INCIDENT_CRASH:
                case INCIDENT_SPEED_TRAP:
                case INCIDENT_SPEED_CAMERA:
                case INCIDENT_SUSPECTED_JAM:
                case INCIDENT_LANE_CLOSURE:
                case INCIDENT_STALLED_VEHICLE:
                case INCIDENT_OBJECT_ON_ROAD:
                case INCIDENT_POLICE_PRESENCE:
                case INCIDENT_MOBILE_SPEED_CAMERA:
                case INCIDENT_ICE:
                case INCIDENT_SNOW:
                case INCIDENT_FOG:
                case INCIDENT_FLOOD:
                case INCIDENT_RAILROAD_CROSSING:
                case INCIDENT_TRAFFIC_LIGHT:
                case INCIDENT_STOP_SIGN:
                    strS2 = null;
                    break;
                case INCIDENT_CONSTRUCTION:
                case INCIDENT_JAM:
                case INCIDENT_SPEED_LIMIT:
                case INCIDENT_HAZARD:
                case INCIDENT_BROKEN_TRAFFIC_LIGHT:
                case INCIDENT_POTHOLE:
                case INCIDENT_WEATHER:
                case INCIDENT_SLIPPERY_ROAD:
                default:
                    strS2 = dVar.p();
                    break;
            }
        } else {
            strS2 = dVar.p();
        }
        this.J = strS2;
        this.K = dVar.w();
        com.google.android.libraries.navigation.internal.ht.b bVarK = dVar.k();
        aj ajVar = aj.f13168a;
        aj ajVar2 = (aj) com.google.android.libraries.navigation.internal.ht.b.e(bVarK, (dg) ajVar.H(7), ajVar);
        if (ajVar2 != null) {
            this.O = ajVar2.f13172d;
            String str = ajVar2.f13173e;
            this.N = str;
            if (str.toString().isEmpty()) {
                this.N = this.O;
            }
        } else {
            this.O = null;
            this.N = null;
        }
        this.L = dVar.y();
        this.M = dVar.r();
        this.f26803j = dVar.J();
        String strD = com.google.android.libraries.navigation.internal.jd.a.d(dVar.t());
        com.google.android.libraries.navigation.internal.qh.h hVar2 = this.D;
        ar.q(hVar2);
        this.f26802i = com.google.android.libraries.navigation.internal.jd.a.b(strD, hVar2, this.f26795b);
        this.G = dVar.H();
        com.google.android.libraries.navigation.internal.ht.b bVarI = dVar.i();
        if (bVarI == null) {
            dVar2 = com.google.android.libraries.navigation.internal.zp.d.f42550a;
        } else {
            com.google.android.libraries.navigation.internal.zp.d dVar4 = com.google.android.libraries.navigation.internal.zp.d.f42550a;
            dVar2 = (com.google.android.libraries.navigation.internal.zp.d) bVarI.d((dg) dVar4.H(7), dVar4);
        }
        this.H = dVar2;
        com.google.android.libraries.navigation.internal.ht.b bVarC = dVar.c();
        if (bVarC == null) {
            dVar3 = com.google.android.libraries.navigation.internal.zp.d.f42550a;
        } else {
            com.google.android.libraries.navigation.internal.zp.d dVar5 = com.google.android.libraries.navigation.internal.zp.d.f42550a;
            dVar3 = (com.google.android.libraries.navigation.internal.zp.d) bVarC.d((dg) dVar5.H(7), dVar5);
        }
        this.I = dVar3;
        this.Q = dVar.b();
        dm dmVarM4 = dVar.m();
        if (dmVarM4 != null) {
            this.R = com.google.android.libraries.navigation.internal.sx.e.a(dmVarM4);
        }
        com.google.android.libraries.navigation.internal.ju.y yVar3 = new com.google.android.libraries.navigation.internal.ju.y();
        yVar3.d(dVar.z());
        com.google.android.libraries.navigation.internal.yt.i iVar = (com.google.android.libraries.navigation.internal.yt.i) l.f40919a.q();
        int i7 = this.E ? com.google.android.libraries.navigation.internal.yt.k.f40917c : com.google.android.libraries.navigation.internal.yt.k.f40916b;
        if (!iVar.f15117b.G()) {
            iVar.x();
        }
        l lVar = (l) iVar.f15117b;
        int i8 = i7 - 1;
        if (i7 == 0) {
            throw null;
        }
        lVar.f40922c = i8;
        lVar.f40921b |= 1;
        yVar3.e((l) iVar.v());
        this.P = yVar3.b();
    }

    @Override // com.google.android.libraries.navigation.internal.jb.a
    public View.AccessibilityDelegate a() {
        return new d();
    }

    @Override // com.google.android.libraries.navigation.internal.jb.a
    public com.google.android.libraries.navigation.internal.jb.a.EnumC0112a b() {
        return this.f26800g;
    }

    @Override // com.google.android.libraries.navigation.internal.jb.a
    public ab c() {
        return this.P;
    }

    @Override // com.google.android.libraries.navigation.internal.jb.a
    public ab d() {
        com.google.android.libraries.navigation.internal.ju.y yVar = new com.google.android.libraries.navigation.internal.ju.y();
        yVar.f27003c = com.google.android.libraries.navigation.internal.adz.k.f15936s;
        return yVar.a();
    }

    @Override // com.google.android.libraries.navigation.internal.jb.a
    public cs.a e() {
        return cs.a.f28838a;
    }

    @Override // com.google.android.libraries.navigation.internal.jb.a
    public cs.a f() {
        if (this.f26812s.a()) {
            S();
        }
        return cs.a.f28838a;
    }

    @Override // com.google.android.libraries.navigation.internal.jb.a
    public cs.a g() {
        if (this.f26812s.a()) {
            ((com.google.android.libraries.navigation.internal.ve.h) this.f26814w.a()).c();
        }
        return cs.a.f28838a;
    }

    @Override // com.google.android.libraries.navigation.internal.jb.a
    public cs.a h() {
        return cs.a.f28838a;
    }

    @Override // com.google.android.libraries.navigation.internal.jb.a
    public cs.a i() {
        this.f26808o = true;
        return U(u.f14690e, w.f14699d);
    }

    @Override // com.google.android.libraries.navigation.internal.jb.a
    public cs.a j() {
        this.f26809p = true;
        return U(u.f14690e, w.f14700e);
    }

    @Override // com.google.android.libraries.navigation.internal.jb.a
    public cs.a k() {
        this.f26807n = true;
        return U(u.f14690e, w.f14701f);
    }

    @Override // com.google.android.libraries.navigation.internal.jb.a
    public cs.a l() {
        E().booleanValue();
        return cs.a.f28838a;
    }

    @Override // com.google.android.libraries.navigation.internal.jb.a
    public ah m() {
        return j.g(com.google.android.libraries.navigation.internal.je.a.f26837d);
    }

    @Override // com.google.android.libraries.navigation.internal.jb.a
    public ah n() {
        return j.h(com.google.android.libraries.navigation.internal.je.a.f26835b, this.f26807n ? com.google.android.libraries.navigation.internal.y.a.b() : com.google.android.libraries.navigation.internal.y.a.g());
    }

    @Override // com.google.android.libraries.navigation.internal.jb.a
    public ah o() {
        return j.h(com.google.android.libraries.navigation.internal.je.a.f26834a, this.f26808o ? com.google.android.libraries.navigation.internal.y.a.b() : com.google.android.libraries.navigation.internal.y.a.g());
    }

    @Override // com.google.android.libraries.navigation.internal.jb.a
    public ah p() {
        return this.f26802i;
    }

    @Override // com.google.android.libraries.navigation.internal.jb.a
    public ah q() {
        return j.h(com.google.android.libraries.navigation.internal.je.a.f26836c, this.f26809p ? com.google.android.libraries.navigation.internal.y.a.b() : com.google.android.libraries.navigation.internal.y.a.g());
    }

    @Override // com.google.android.libraries.navigation.internal.jb.a
    public Boolean r() {
        return Boolean.valueOf(this.f26810q);
    }

    @Override // com.google.android.libraries.navigation.internal.jb.a
    public Boolean s() {
        return com.google.android.libraries.navigation.internal.jd.a.c(this.f26803j);
    }

    @Override // com.google.android.libraries.navigation.internal.jb.a
    public Boolean t() {
        return Boolean.valueOf(this.F);
    }

    @Override // com.google.android.libraries.navigation.internal.jb.a
    public Boolean u() {
        return Boolean.valueOf(!TextUtils.isEmpty(N()));
    }

    @Override // com.google.android.libraries.navigation.internal.jb.a
    public Boolean v() {
        return Boolean.valueOf(!TextUtils.isEmpty(O()));
    }

    @Override // com.google.android.libraries.navigation.internal.jb.a
    public Boolean w() {
        return Boolean.valueOf(!TextUtils.isEmpty(P()));
    }

    @Override // com.google.android.libraries.navigation.internal.jb.a
    public Boolean x() {
        boolean z6 = false;
        if (!TextUtils.isEmpty(this.f26804k) && !TextUtils.isEmpty(this.f26805l)) {
            z6 = true;
        }
        return Boolean.valueOf(z6);
    }

    @Override // com.google.android.libraries.navigation.internal.jb.a
    public Boolean y() {
        return Boolean.valueOf(!TextUtils.isEmpty(this.K));
    }

    @Override // com.google.android.libraries.navigation.internal.jb.a
    public Boolean z() {
        return Boolean.valueOf(!TextUtils.isEmpty(this.L));
    }
}
