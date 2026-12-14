package com.google.android.libraries.navigation.internal.di;

import com.google.android.libraries.navigation.internal.adh.bi;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import com.mapbox.api.tilequery.TilequeryCriteria;
import com.mapbox.common.location.LiveTrackingClientSettings;
import com.mapbox.maps.plugin.scalebar.ScaleBarConstantKt;
import java.text.DateFormat;
import java.util.Date;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import net.easyconn.carman.common.httpapi.HttpConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class o implements k, com.google.android.libraries.navigation.internal.ns.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f22704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f22705c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f22706d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f22707e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f22708f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f22709g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ai f22710h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final s f22711i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final o f22712j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final z f22713k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f22714l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.pb.d f22715m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f22716n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f22717o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f22718p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final float f22719r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final float f22720s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final float f22721t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final float f22722u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final long f22723v;

    /* JADX WARN: Code duplicated, block: B:24:0x0093  */
    public o(n nVar) {
        this.f22703a = com.google.android.libraries.navigation.internal.ya.aq.b(nVar.f22678a);
        this.f22704b = nVar.f22679b;
        this.f22705c = nVar.f22680c;
        this.f22706d = nVar.f22681d;
        this.f22707e = nVar.f22682e;
        this.f22719r = nVar.f22683f;
        this.f22721t = nVar.f22685h;
        this.f22708f = nVar.f22686i;
        this.f22722u = nVar.f22687j;
        float f7 = nVar.f22684g;
        if (Float.isNaN(f7)) {
            this.f22720s = Float.NaN;
        } else {
            this.f22720s = f7 % 360.0f;
        }
        this.f22709g = nVar.b();
        this.f22723v = nVar.f22689l;
        ai aiVar = nVar.f22690m;
        this.f22710h = aiVar == null ? null : aiVar.a();
        r rVar = nVar.f22691n;
        this.f22711i = rVar == null ? null : rVar.a();
        this.f22712j = nVar.f22692o;
        this.f22713k = nVar.f22693p;
        this.f22714l = nVar.f22694q;
        if (Objects.equals(nVar.f22678a, "fused") && Objects.equals(nVar.f22678a, "network")) {
            float f8 = nVar.f22694q;
            if (Float.isNaN(f8) || f8 < 0.7f) {
                this.f22715m = null;
            } else {
                this.f22715m = nVar.f22695r;
            }
        } else {
            this.f22715m = nVar.f22695r;
        }
        this.f22716n = nVar.f22696s;
        this.f22717o = nVar.f22697t;
        this.f22718p = nVar.f22698u;
    }

    public static boolean D(boolean z6, float f7, boolean z7) {
        if (z6) {
            return f7 > 3.0f || z7;
        }
        return false;
    }

    public static int j(o oVar) {
        if (oVar != null && oVar.u()) {
            return (int) oVar.f();
        }
        return -1;
    }

    public static n m(o oVar) {
        n nVar = new n(oVar.k());
        nVar.f22678a = oVar.f22703a;
        nVar.u(oVar.f22704b, oVar.f22705c);
        if (oVar.s()) {
            nVar.f22681d = oVar.f22706d;
        }
        if (oVar.t()) {
            nVar.f22682e = oVar.f22707e;
        }
        if (oVar.B()) {
            nVar.f22683f = oVar.i();
        }
        if (oVar.u()) {
            nVar.f22684g = oVar.f();
        }
        if (oVar.v()) {
            nVar.f22685h = oVar.g();
        }
        if (oVar.y()) {
            nVar.f22686i = oVar.f22708f;
        }
        if (oVar.z()) {
            nVar.f22687j = oVar.h();
        }
        if (oVar.A()) {
            nVar.f22689l = oVar.l();
        }
        nVar.f22688k = oVar.f22709g;
        s sVar = oVar.f22711i;
        if (sVar != null) {
            boolean z6 = sVar.f22730d;
            nVar.f22691n = new r(sVar.f22728b, sVar.f22729c, z6);
        }
        z zVar = oVar.f22713k;
        if (zVar != null) {
            nVar.f22693p = zVar;
        }
        o oVar2 = oVar.f22712j;
        if (oVar2 != null) {
            nVar.f22692o = oVar2;
        }
        nVar.f22698u = oVar.f22718p;
        ai aiVar = oVar.f22710h;
        if (aiVar != null) {
            nVar.f22690m = aiVar.a();
        }
        return nVar;
    }

    @Override // com.google.android.libraries.navigation.internal.di.aq
    @Deprecated
    public final boolean A() {
        return this.f22723v != Long.MIN_VALUE;
    }

    public final boolean B() {
        return !Float.isNaN(this.f22719r);
    }

    public final boolean C() {
        return o().f22598b;
    }

    @Override // com.google.android.libraries.navigation.internal.di.k
    public final z a() {
        return this.f22713k;
    }

    @Override // com.google.android.libraries.navigation.internal.di.aq
    public final double b() {
        return this.f22704b;
    }

    @Override // com.google.android.libraries.navigation.internal.di.aq
    public final double c() {
        return this.f22705c;
    }

    public final float d(o oVar) {
        return ap.a(this.f22704b, this.f22705c, oVar.f22704b, oVar.f22705c);
    }

    public final float e(com.google.android.libraries.geo.mapcore.api.model.z zVar) {
        return ap.a(this.f22704b, this.f22705c, zVar.b(), zVar.d());
    }

    public final boolean equals(Object obj) {
        return obj instanceof o;
    }

    @Override // com.google.android.libraries.navigation.internal.ns.a
    public final float f() {
        if (u()) {
            return this.f22720s;
        }
        return 0.0f;
    }

    public final float g() {
        if (v()) {
            return this.f22721t;
        }
        return 1000000.0f;
    }

    public final float h() {
        if (z()) {
            return this.f22722u;
        }
        return 1000000.0f;
    }

    public final int hashCode() {
        return 0;
    }

    public final float i() {
        if (B()) {
            return this.f22719r;
        }
        return 1000000.0f;
    }

    @Override // com.google.android.libraries.navigation.internal.di.aq
    public final long k() {
        return (this.f22709g + 500000) / 1000000;
    }

    @Override // com.google.android.libraries.navigation.internal.di.aq
    public final long l() {
        if (A()) {
            return this.f22723v;
        }
        return 0L;
    }

    public final s n() {
        s sVar = this.f22711i;
        return sVar == null ? s.f22727a : sVar;
    }

    public final ai o() {
        ai aiVar = this.f22710h;
        return aiVar == null ? ai.f22597a : aiVar;
    }

    public final com.google.android.libraries.geo.mapcore.api.model.r p() {
        return new com.google.android.libraries.geo.mapcore.api.model.r(this.f22704b, this.f22705c);
    }

    public final com.google.android.libraries.geo.mapcore.api.model.z q() {
        return com.google.android.libraries.geo.mapcore.api.model.z.A(this.f22704b, this.f22705c);
    }

    @Override // com.google.android.libraries.navigation.internal.di.aq
    public final com.google.android.libraries.navigation.internal.ado.h r() {
        com.google.android.libraries.navigation.internal.ado.g gVarA = t.a(this.f22704b, this.f22705c, this.f22706d);
        int i7 = com.google.android.libraries.navigation.internal.ado.l.f15500b;
        if (!gVarA.f15117b.G()) {
            gVarA.x();
        }
        bi biVar = gVarA.f15117b;
        com.google.android.libraries.navigation.internal.ado.h hVar = (com.google.android.libraries.navigation.internal.ado.h) biVar;
        com.google.android.libraries.navigation.internal.ado.h hVar2 = com.google.android.libraries.navigation.internal.ado.h.f15459a;
        int i8 = i7 - 2;
        if (i7 == 0) {
            throw null;
        }
        hVar.f15462c = i8;
        hVar.f15461b |= 1;
        int i9 = com.google.android.libraries.navigation.internal.ado.j.f15482k;
        if (!biVar.G()) {
            gVarA.x();
        }
        bi biVar2 = gVarA.f15117b;
        com.google.android.libraries.navigation.internal.ado.h hVar3 = (com.google.android.libraries.navigation.internal.ado.h) biVar2;
        int i10 = i9 - 2;
        if (i9 == 0) {
            throw null;
        }
        hVar3.f15463d = i10;
        hVar3.f15461b |= 2;
        if (!biVar2.G()) {
            gVarA.x();
        }
        com.google.android.libraries.navigation.internal.ado.h hVar4 = (com.google.android.libraries.navigation.internal.ado.h) gVarA.f15117b;
        hVar4.f15461b |= 256;
        hVar4.f15467h = 68;
        com.google.android.libraries.navigation.internal.ado.e eVar = (com.google.android.libraries.navigation.internal.ado.e) com.google.android.libraries.navigation.internal.ado.f.f15454a.q();
        if (w()) {
            int iRound = Math.round(f());
            if (!eVar.f15117b.G()) {
                eVar.x();
            }
            com.google.android.libraries.navigation.internal.ado.f fVar = (com.google.android.libraries.navigation.internal.ado.f) eVar.f15117b;
            fVar.f15456b |= 2;
            fVar.f15457c = iRound;
        }
        if (y()) {
            int iRound2 = Math.round(this.f22708f * 3.6f);
            if (!eVar.f15117b.G()) {
                eVar.x();
            }
            com.google.android.libraries.navigation.internal.ado.f fVar2 = (com.google.android.libraries.navigation.internal.ado.f) eVar.f15117b;
            fVar2.f15456b |= 8;
            fVar2.f15458d = iRound2;
        }
        com.google.android.libraries.navigation.internal.ado.f fVar3 = (com.google.android.libraries.navigation.internal.ado.f) eVar.v();
        if (!gVarA.f15117b.G()) {
            gVarA.x();
        }
        com.google.android.libraries.navigation.internal.ado.h hVar5 = (com.google.android.libraries.navigation.internal.ado.h) gVarA.f15117b;
        fVar3.getClass();
        hVar5.f15470k = fVar3;
        hVar5.f15461b |= 524288;
        com.google.android.libraries.navigation.internal.pb.d dVar = this.f22715m;
        if (dVar != null) {
            com.google.android.libraries.navigation.internal.ado.a aVar = (com.google.android.libraries.navigation.internal.ado.a) com.google.android.libraries.navigation.internal.ado.b.f15444a.q();
            if (!aVar.f15117b.G()) {
                aVar.x();
            }
            bi biVar3 = aVar.f15117b;
            com.google.android.libraries.navigation.internal.ado.b bVar = (com.google.android.libraries.navigation.internal.ado.b) biVar3;
            bVar.f15446b |= 1;
            com.google.android.libraries.geo.mapcore.api.model.i iVar = dVar.f31051b;
            bVar.f15447c = iVar.f3755b;
            if (!biVar3.G()) {
                aVar.x();
            }
            long j7 = iVar.f3756c;
            com.google.android.libraries.navigation.internal.ado.b bVar2 = (com.google.android.libraries.navigation.internal.ado.b) aVar.f15117b;
            bVar2.f15446b |= 2;
            bVar2.f15448d = j7;
            com.google.android.libraries.navigation.internal.ado.b bVar3 = (com.google.android.libraries.navigation.internal.ado.b) aVar.v();
            if (!gVarA.f15117b.G()) {
                gVarA.x();
            }
            com.google.android.libraries.navigation.internal.ado.h hVar6 = (com.google.android.libraries.navigation.internal.ado.h) gVarA.f15117b;
            bVar3.getClass();
            hVar6.f15468i = bVar3;
            hVar6.f15461b |= 4096;
            int i11 = dVar.f31052c;
            if (!gVarA.f15117b.G()) {
                gVarA.x();
            }
            com.google.android.libraries.navigation.internal.ado.h hVar7 = (com.google.android.libraries.navigation.internal.ado.h) gVarA.f15117b;
            hVar7.f15461b |= 8192;
            hVar7.f15469j = i11 * 0.001f;
        }
        if (A()) {
            long micros = TimeUnit.MILLISECONDS.toMicros(l());
            if (!gVarA.f15117b.G()) {
                gVarA.x();
            }
            com.google.android.libraries.navigation.internal.ado.h hVar8 = (com.google.android.libraries.navigation.internal.ado.h) gVarA.f15117b;
            hVar8.f15461b |= 4;
            hVar8.f15464e = micros;
        }
        return (com.google.android.libraries.navigation.internal.ado.h) gVarA.v();
    }

    public final boolean s() {
        return !Float.isNaN(this.f22706d);
    }

    public final boolean t() {
        return !Double.isNaN(this.f22707e);
    }

    public final String toString() {
        String str;
        String str2;
        String str3;
        String str4;
        DateFormat timeInstance = DateFormat.getTimeInstance(2);
        com.google.android.libraries.navigation.internal.ya.ak akVarB = com.google.android.libraries.navigation.internal.ya.al.b(this);
        akVarB.g("source", this.f22703a);
        akVarB.g(TilequeryCriteria.TILEQUERY_GEOMETRY_POINT, q().E());
        if (s()) {
            str = this.f22706d + ScaleBarConstantKt.METER_UNIT;
        } else {
            str = "n/a";
        }
        akVarB.g(LiveTrackingClientSettings.ACCURACY, str);
        if (y()) {
            str2 = this.f22708f + " m/s";
        } else {
            str2 = "n/a";
        }
        akVarB.g(DirectionsCriteria.ANNOTATION_SPEED, str2);
        if (z()) {
            str3 = h() + " m/s";
        } else {
            str3 = "n/a";
        }
        akVarB.g("speedAcc", str3);
        if (u()) {
            str4 = f() + " degrees";
        } else {
            str4 = "n/a";
        }
        akVarB.g("bearing", str4);
        akVarB.g("time", timeInstance.format(new Date(l())));
        com.google.android.libraries.navigation.internal.ya.ak akVarD = akVarB.d("elapsedrealtime", k());
        com.google.android.libraries.navigation.internal.pb.d dVar = this.f22715m;
        akVarD.g(HttpConstants.LEVEL, dVar != null ? dVar : "n/a");
        akVarD.g("routeSnappingInfo", this.f22710h);
        akVarD.g("gpsInfo", this.f22711i);
        akVarD.g("rawLocation", this.f22712j);
        if (this.f22718p) {
            akVarD.e("fixups", true);
        }
        if (this.f22717o) {
            akVarD.e("isMockLocation", true);
        }
        return akVarD.toString();
    }

    @Override // com.google.android.libraries.navigation.internal.ns.a
    public final boolean u() {
        return !Float.isNaN(this.f22720s);
    }

    public final boolean v() {
        return !Float.isNaN(this.f22721t);
    }

    public final boolean w() {
        return y() && D(u(), this.f22708f, o().f22598b);
    }

    public final boolean x() {
        return this.f22710h != null;
    }

    @Override // com.google.android.libraries.navigation.internal.ns.a
    public final boolean y() {
        return !Float.isNaN(this.f22708f);
    }

    public final boolean z() {
        return !Float.isNaN(this.f22722u);
    }
}
