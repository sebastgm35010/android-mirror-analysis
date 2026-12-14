package com.google.android.libraries.navigation.internal.sc;

import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.aef.eh;
import com.google.android.libraries.navigation.internal.aef.hv;
import com.google.android.libraries.navigation.internal.aef.hx;
import com.google.android.libraries.navigation.internal.aef.in;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ht;
import com.google.maps.android.BuildConfig;
import java.util.EnumMap;

/* JADX INFO: loaded from: classes4.dex */
final class b extends ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final bd f35205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final com.google.android.libraries.navigation.internal.adh.x f35206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final com.google.android.libraries.navigation.internal.di.o f35207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f35208d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private final hx f35209e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private final hv f35210f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private final er f35211g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    private final er f35212h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private final Double f35213i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    private final com.google.android.libraries.navigation.internal.acv.n f35214j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private final in f35215k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    private final com.google.android.libraries.navigation.internal.acr.s f35216l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f35217m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    private final com.google.android.libraries.navigation.internal.adh.x f35218n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private final EnumMap f35219o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private final Integer f35220p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private final Long f35221q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private final eh f35222r;

    public b(@Nullable bd bdVar, @Nullable com.google.android.libraries.navigation.internal.adh.x xVar, @Nullable com.google.android.libraries.navigation.internal.di.o oVar, boolean z6, @Nullable hx hxVar, @Nullable hv hvVar, @Nullable er erVar, @Nullable er erVar2, @Nullable Double d7, @Nullable com.google.android.libraries.navigation.internal.acv.n nVar, @Nullable in inVar, @Nullable com.google.android.libraries.navigation.internal.acr.s sVar, boolean z7, @Nullable com.google.android.libraries.navigation.internal.adh.x xVar2, @Nullable EnumMap enumMap, @Nullable Integer num, @Nullable Long l6, @Nullable eh ehVar) {
        this.f35205a = bdVar;
        this.f35206b = xVar;
        this.f35207c = oVar;
        this.f35208d = z6;
        this.f35209e = hxVar;
        this.f35210f = hvVar;
        this.f35211g = erVar;
        this.f35212h = erVar2;
        this.f35213i = d7;
        this.f35214j = nVar;
        this.f35215k = inVar;
        this.f35217m = z7;
        this.f35218n = xVar2;
        this.f35219o = enumMap;
        this.f35220p = num;
        this.f35221q = l6;
        this.f35222r = ehVar;
    }

    @Override // com.google.android.libraries.navigation.internal.sc.ab
    @Nullable
    public final bd a() {
        return this.f35205a;
    }

    @Override // com.google.android.libraries.navigation.internal.sc.ab
    @Nullable
    public final com.google.android.libraries.navigation.internal.di.o b() {
        return this.f35207c;
    }

    @Override // com.google.android.libraries.navigation.internal.sc.ab
    @Nullable
    public final er c() {
        return this.f35212h;
    }

    @Override // com.google.android.libraries.navigation.internal.sc.ab
    @Nullable
    public final er d() {
        return this.f35211g;
    }

    @Override // com.google.android.libraries.navigation.internal.sc.ab
    @Nullable
    public final com.google.android.libraries.navigation.internal.acr.s e() {
        return null;
    }

    public final boolean equals(Object obj) {
        hx hxVar;
        hv hvVar;
        er erVar;
        er erVar2;
        Double d7;
        com.google.android.libraries.navigation.internal.acv.n nVar;
        in inVar;
        com.google.android.libraries.navigation.internal.adh.x xVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof ab) {
            ab abVar = (ab) obj;
            bd bdVar = this.f35205a;
            if (bdVar != null ? bdVar.equals(abVar.a()) : abVar.a() == null) {
                com.google.android.libraries.navigation.internal.adh.x xVar2 = this.f35206b;
                if (xVar2 != null ? xVar2.equals(abVar.g()) : abVar.g() == null) {
                    if (this.f35207c != null ? (abVar.b() instanceof com.google.android.libraries.navigation.internal.di.o) : abVar.b() == null) {
                        if (this.f35208d == abVar.r() && ((hxVar = this.f35209e) != null ? hxVar.equals(abVar.k()) : abVar.k() == null) && ((hvVar = this.f35210f) != null ? hvVar.equals(abVar.j()) : abVar.j() == null) && ((erVar = this.f35211g) != null ? ht.i(erVar, abVar.d()) : abVar.d() == null) && ((erVar2 = this.f35212h) != null ? ht.i(erVar2, abVar.c()) : abVar.c() == null) && ((d7 = this.f35213i) != null ? d7.equals(abVar.m()) : abVar.m() == null) && ((nVar = this.f35214j) != null ? nVar.equals(abVar.f()) : abVar.f() == null) && ((inVar = this.f35215k) != null ? inVar.equals(abVar.l()) : abVar.l() == null)) {
                            abVar.e();
                            if (this.f35217m == abVar.q() && ((xVar = this.f35218n) != null ? xVar.equals(abVar.h()) : abVar.h() == null)) {
                                abVar.s();
                                EnumMap enumMap = this.f35219o;
                                if (enumMap != null ? enumMap.equals(abVar.p()) : abVar.p() == null) {
                                    Integer num = this.f35220p;
                                    if (num != null ? num.equals(abVar.n()) : abVar.n() == null) {
                                        Long l6 = this.f35221q;
                                        if (l6 != null ? l6.equals(abVar.o()) : abVar.o() == null) {
                                            eh ehVar = this.f35222r;
                                            if (ehVar != null ? ehVar.equals(abVar.i()) : abVar.i() == null) {
                                                return true;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.sc.ab
    @Nullable
    public final com.google.android.libraries.navigation.internal.acv.n f() {
        return this.f35214j;
    }

    @Override // com.google.android.libraries.navigation.internal.sc.ab
    @Nullable
    public final com.google.android.libraries.navigation.internal.adh.x g() {
        return this.f35206b;
    }

    @Override // com.google.android.libraries.navigation.internal.sc.ab
    @Nullable
    public final com.google.android.libraries.navigation.internal.adh.x h() {
        return this.f35218n;
    }

    public final int hashCode() {
        int iN;
        int iN2;
        int iN3;
        int iN4;
        bd bdVar = this.f35205a;
        int iN5 = 0;
        int iHashCode = bdVar == null ? 0 : bdVar.hashCode();
        com.google.android.libraries.navigation.internal.adh.x xVar = this.f35206b;
        int iHashCode2 = (((((iHashCode ^ 1000003) * 1000003) ^ (xVar == null ? 0 : xVar.hashCode())) * (-721379959)) ^ (true != this.f35208d ? 1237 : 1231)) * 1000003;
        hx hxVar = this.f35209e;
        if (hxVar == null) {
            iN = 0;
        } else if (hxVar.G()) {
            iN = hxVar.n();
        } else {
            int iN6 = hxVar.ak;
            if (iN6 == 0) {
                iN6 = hxVar.n();
                hxVar.ak = iN6;
            }
            iN = iN6;
        }
        int i7 = (iHashCode2 ^ iN) * 1000003;
        hv hvVar = this.f35210f;
        if (hvVar == null) {
            iN2 = 0;
        } else if (hvVar.G()) {
            iN2 = hvVar.n();
        } else {
            int iN7 = hvVar.ak;
            if (iN7 == 0) {
                iN7 = hvVar.n();
                hvVar.ak = iN7;
            }
            iN2 = iN7;
        }
        int i8 = (i7 ^ iN2) * 1000003;
        er erVar = this.f35211g;
        int iHashCode3 = (i8 ^ (erVar == null ? 0 : erVar.hashCode())) * 1000003;
        er erVar2 = this.f35212h;
        int iHashCode4 = (iHashCode3 ^ (erVar2 == null ? 0 : erVar2.hashCode())) * 1000003;
        Double d7 = this.f35213i;
        int iHashCode5 = (iHashCode4 ^ (d7 == null ? 0 : d7.hashCode())) * 1000003;
        com.google.android.libraries.navigation.internal.acv.n nVar = this.f35214j;
        if (nVar == null) {
            iN3 = 0;
        } else if (nVar.G()) {
            iN3 = nVar.n();
        } else {
            int iN8 = nVar.ak;
            if (iN8 == 0) {
                iN8 = nVar.n();
                nVar.ak = iN8;
            }
            iN3 = iN8;
        }
        int i9 = (iHashCode5 ^ iN3) * 1000003;
        in inVar = this.f35215k;
        if (inVar == null) {
            iN4 = 0;
        } else if (inVar.G()) {
            iN4 = inVar.n();
        } else {
            int iN9 = inVar.ak;
            if (iN9 == 0) {
                iN9 = inVar.n();
                inVar.ak = iN9;
            }
            iN4 = iN9;
        }
        int i10 = (((i9 ^ iN4) * (-721379959)) ^ (true != this.f35217m ? 1237 : 1231)) * 1000003;
        com.google.android.libraries.navigation.internal.adh.x xVar2 = this.f35218n;
        int iHashCode6 = (i10 ^ (xVar2 == null ? 0 : xVar2.hashCode())) * (-721379959);
        EnumMap enumMap = this.f35219o;
        int iHashCode7 = (iHashCode6 ^ (enumMap == null ? 0 : enumMap.hashCode())) * 1000003;
        Integer num = this.f35220p;
        int iHashCode8 = (iHashCode7 ^ (num == null ? 0 : num.hashCode())) * 1000003;
        Long l6 = this.f35221q;
        int iHashCode9 = (iHashCode8 ^ (l6 == null ? 0 : l6.hashCode())) * 1000003;
        eh ehVar = this.f35222r;
        if (ehVar != null) {
            if (ehVar.G()) {
                iN5 = ehVar.n();
            } else {
                iN5 = ehVar.ak;
                if (iN5 == 0) {
                    iN5 = ehVar.n();
                    ehVar.ak = iN5;
                }
            }
        }
        return iHashCode9 ^ iN5;
    }

    @Override // com.google.android.libraries.navigation.internal.sc.ab
    @Nullable
    public final eh i() {
        return this.f35222r;
    }

    @Override // com.google.android.libraries.navigation.internal.sc.ab
    @Nullable
    public final hv j() {
        return this.f35210f;
    }

    @Override // com.google.android.libraries.navigation.internal.sc.ab
    @Nullable
    public final hx k() {
        return this.f35209e;
    }

    @Override // com.google.android.libraries.navigation.internal.sc.ab
    @Nullable
    public final in l() {
        return this.f35215k;
    }

    @Override // com.google.android.libraries.navigation.internal.sc.ab
    @Nullable
    public final Double m() {
        return this.f35213i;
    }

    @Override // com.google.android.libraries.navigation.internal.sc.ab
    @Nullable
    public final Integer n() {
        return this.f35220p;
    }

    @Override // com.google.android.libraries.navigation.internal.sc.ab
    @Nullable
    public final Long o() {
        return this.f35221q;
    }

    @Override // com.google.android.libraries.navigation.internal.sc.ab
    @Nullable
    public final EnumMap p() {
        return this.f35219o;
    }

    @Override // com.google.android.libraries.navigation.internal.sc.ab
    public final boolean q() {
        return this.f35217m;
    }

    @Override // com.google.android.libraries.navigation.internal.sc.ab
    public final boolean r() {
        return this.f35208d;
    }

    @Override // com.google.android.libraries.navigation.internal.sc.ab
    @Nullable
    public final void s() {
    }

    public final String toString() {
        eh ehVar = this.f35222r;
        EnumMap enumMap = this.f35219o;
        com.google.android.libraries.navigation.internal.adh.x xVar = this.f35218n;
        in inVar = this.f35215k;
        com.google.android.libraries.navigation.internal.acv.n nVar = this.f35214j;
        er erVar = this.f35212h;
        er erVar2 = this.f35211g;
        hv hvVar = this.f35210f;
        hx hxVar = this.f35209e;
        com.google.android.libraries.navigation.internal.di.o oVar = this.f35207c;
        com.google.android.libraries.navigation.internal.adh.x xVar2 = this.f35206b;
        return "RouteFetcherRequest{lastKnownFullRoute=" + String.valueOf(this.f35205a) + ", lastPromptedTrafficReportHistoryToken=" + String.valueOf(xVar2) + ", location=" + String.valueOf(oVar) + ", restrictToIndashIncidents=" + this.f35208d + ", requestReportingParams=" + String.valueOf(hxVar) + ", options=" + String.valueOf(hvVar) + ", waypoints=" + String.valueOf(erVar2) + ", viapoints=" + String.valueOf(erVar) + ", distanceAlongReconstructedRoute=" + this.f35213i + ", dynamicClosureOptionsOverride=" + String.valueOf(nVar) + ", updateRouteParams=" + String.valueOf(inVar) + ", promotedPinAdsRequestOptions=" + BuildConfig.TRAVIS + ", allowOffroadRouting=" + this.f35217m + ", rerouteToken=" + String.valueOf(xVar) + ", travelModeOverride=" + BuildConfig.TRAVIS + ", routeOptionsOverride=" + String.valueOf(enumMap) + ", lastPassedViapointIndex=" + this.f35220p + ", onlineTimeoutMs=" + this.f35221q + ", offlineReroutingParams=" + String.valueOf(ehVar) + "}";
    }
}
