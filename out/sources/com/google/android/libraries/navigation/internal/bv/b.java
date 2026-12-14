package com.google.android.libraries.navigation.internal.bv;

import com.google.android.libraries.navigation.internal.aco.bm;
import com.google.android.libraries.navigation.internal.aco.jy;
import com.google.android.libraries.navigation.internal.acr.s;
import com.google.android.libraries.navigation.internal.acv.al;
import com.google.android.libraries.navigation.internal.acv.h;
import com.google.android.libraries.navigation.internal.aef.av;
import com.google.android.libraries.navigation.internal.aef.hv;
import com.google.android.libraries.navigation.internal.bs.cj;
import com.google.android.libraries.navigation.internal.gs.c;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.maps.android.BuildConfig;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final hv f21317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final av f21318b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f21319c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final bm.a f21320d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final er f21321e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final er f21322f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.aba.b f21323g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ado.h f21324h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f21325i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Long f21326j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f21327k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f21328l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final HashMap f21329m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final s f21330n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final c f21331o;

    static {
        TimeUnit.MINUTES.toMillis(1L);
    }

    public b(hv hvVar, er erVar, er erVar2, av avVar, h hVar, com.google.android.libraries.navigation.internal.aba.b bVar, com.google.android.libraries.navigation.internal.ado.h hVar2, bm.a aVar, boolean z6, Long l6, boolean z7, boolean z8, s sVar, HashMap map) {
        if (!erVar.isEmpty()) {
            cj.a(erVar.size());
        }
        this.f21317a = hvVar;
        this.f21321e = erVar;
        this.f21322f = erVar2;
        this.f21318b = avVar;
        this.f21319c = hVar;
        this.f21323g = bVar;
        this.f21324h = hVar2;
        this.f21320d = aVar;
        this.f21325i = z6;
        this.f21326j = null;
        this.f21327k = z7;
        this.f21328l = false;
        this.f21330n = null;
        this.f21329m = map;
        this.f21331o = new c();
    }

    public final al a() {
        jy jyVar = this.f21317a.f17150f;
        if (jyVar == null) {
            jyVar = jy.f14297a;
        }
        al alVarB = al.b(jyVar.f14300c);
        return alVarB == null ? al.MIXED : alVarB;
    }

    public final String toString() {
        return "options=" + this.f21317a + "\nwaypoints=" + this.f21321e + "\nviapoints=" + this.f21322f + "\ninputCamera=" + this.f21323g + "\nuserLocation=" + this.f21324h + "\npreferredTransitPattern=" + ((String) null) + "\npreferredTransitPatternToken=" + ((Object) null) + "\nunspecifiedTransitPattern=" + ((Object) null) + "\ntransitPatternMatchingMode=" + ((Object) null) + "\nsavedTripId" + ((String) null) + "\ntransitRouteStartSpecifier=" + ((Object) null) + "\nrouteShouldSkipInitialNonTransitLeg=false\nloggingParams=" + ((Object) null) + "\nrestrictToIndashIncidents=" + this.f21325i + "\ndisableTraffic=" + this.f21327k + "\nskipAdditionalDirectionsData=false\npromotedPinAdsRequestOptions=" + BuildConfig.TRAVIS + "\ndetailLevel=" + ((Object) null) + "\nminimumDetailLevels=" + this.f21329m + "\ndelegatingCancellationHandle=" + this.f21331o + "\nlocalQueryIntentParamsToken=" + ((String) null) + "\n";
    }
}
