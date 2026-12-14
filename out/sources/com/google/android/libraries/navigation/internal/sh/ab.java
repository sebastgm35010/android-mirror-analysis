package com.google.android.libraries.navigation.internal.sh;

import com.google.android.libraries.navigation.internal.acv.al;
import com.google.android.libraries.navigation.internal.bs.bc;
import com.google.android.libraries.navigation.internal.bs.cg;
import com.google.android.libraries.navigation.internal.yu.dc;

/* JADX INFO: loaded from: classes4.dex */
final class ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f35408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final al f35409b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final cg[] f35410c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.libraries.geo.mapcore.api.model.z f35411d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public bc f35412e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f35413f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f35414g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f35415h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f35416i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f35417j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f35418k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f35419l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public dc f35420m;

    public ab(long j7, al alVar, cg[] cgVarArr, com.google.android.libraries.geo.mapcore.api.model.z zVar) {
        this.f35408a = j7;
        this.f35409b = alVar;
        this.f35410c = cgVarArr;
        this.f35411d = zVar;
    }

    final void a(com.google.android.libraries.navigation.internal.ya.ak akVar) {
        akVar.g("TRAVEL_MODE", this.f35409b);
        akVar.c("BASE_ESTIMATE_SECONDS", this.f35416i);
        if (this.f35413f) {
            akVar.c("TRAFFIC_ESTIMATE_SECONDS", this.f35415h);
        }
        int i7 = this.f35417j;
        if (i7 > 0) {
            akVar.c("OPTIMISTIC_TRAFFIC_ESTIMATE_SECONDS", i7);
        }
        int i8 = this.f35418k;
        if (i8 > 0) {
            akVar.c("PESSIMISTIC_TRAFFIC_ESTIMATE_SECONDS", i8);
        }
        int i9 = this.f35419l;
        if (i9 > 0) {
            akVar.c("HISTORICAL_TRAFFIC_ESTIMATE_SECONDS", i9);
        }
        akVar.c("LENGTH_METERS", this.f35414g);
        cg[] cgVarArr = this.f35410c;
        if (cgVarArr != null) {
            akVar.c("NUM_DESTINATIONS", cgVarArr.length - 1);
        }
        dc dcVar = this.f35420m;
        if (dcVar != null) {
            akVar.g("ROAD_TRAFFIC_EXPERIMENTAL_DATA", dcVar.toString());
        }
    }

    public final String toString() {
        com.google.android.libraries.navigation.internal.ya.ak akVarB = com.google.android.libraries.navigation.internal.ya.al.b(this);
        a(akVarB);
        return akVarB.toString();
    }
}
