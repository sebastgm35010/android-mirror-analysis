package com.google.android.libraries.navigation.internal.sm;

import com.google.android.libraries.navigation.internal.aco.dm;
import com.google.android.libraries.navigation.internal.aco.ej;
import com.google.android.libraries.navigation.internal.aco.fn;
import com.google.android.libraries.navigation.internal.aco.je;
import com.google.android.libraries.navigation.internal.io.ap;
import com.google.android.libraries.navigation.internal.yv.cv;
import com.google.android.libraries.navigation.internal.yv.cx;
import com.google.android.libraries.navigation.internal.yv.dy;
import com.google.android.libraries.navigation.internal.yv.ea;
import com.google.android.libraries.navigation.internal.yv.eb;
import com.google.maps.android.BuildConfig;

/* JADX INFO: loaded from: classes4.dex */
final class o implements com.google.android.libraries.navigation.internal.nh.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ p f35781a;

    public o(p pVar) {
        this.f35781a = pVar;
    }

    @Override // com.google.android.libraries.navigation.internal.nh.t
    public final void a(com.google.android.libraries.navigation.internal.nh.m mVar) {
        int i7;
        dm dmVarM;
        ap.NAVIGATION_INTERNAL.f();
        com.google.android.libraries.navigation.internal.sn.s sVar = (com.google.android.libraries.navigation.internal.sn.s) mVar.c();
        if (!this.f35781a.i(com.google.android.libraries.navigation.internal.b.b.g(sVar == null ? BuildConfig.TRAVIS : sVar.getClass().getSimpleName(), "onShowPrompt(", ")")) || sVar == null) {
            return;
        }
        dy dyVar = (dy) eb.f41760a.q();
        switch (sVar.i()) {
            case BETTER_ROUTE:
                i7 = ea.f41735b;
                break;
            case ENROUTE_SEARCH_RESULT_UPGRADE:
                i7 = ea.f41753t;
                break;
            case ENROUTE_SEARCH_RESULT_LIST:
                i7 = ea.E;
                break;
            case FREE_NAV_DESTINATION_EXPLICIT:
                i7 = ea.f41736c;
                break;
            case FREE_NAV_DESTINATION_OPPORTUNISTIC:
                i7 = ea.f41737d;
                break;
            case JRNY_PENDING:
                i7 = ea.f41739f;
                break;
            case JRNY_PEOPLE_PICKER:
                i7 = ea.f41754u;
                break;
            case JRNY_CONFIRMATION:
                i7 = ea.f41756w;
                break;
            case NAVIGATION_AD:
                i7 = ea.f41740g;
                break;
            case NAV_CORE_ARRIVAL:
                i7 = ea.f41758y;
                break;
            case NAV_CORE_EXIT:
                i7 = ea.f41759z;
                break;
            case NAVIGATION_POI:
                i7 = ea.f41741h;
                break;
            case NAVIGATION_POPUP:
                i7 = ea.f41742i;
                break;
            case OFFLINE_TO_ONLINE_TRANSITION:
                i7 = ea.f41744k;
                break;
            case OPTIONS_CHANGE:
                i7 = ea.f41745l;
                break;
            case REPORT_INCIDENT:
                i7 = ea.f41752s;
                break;
            case SUGGEST_TRAVEL_MODE_CHANGE:
                i7 = ea.f41747n;
                break;
            case TRAFFIC_INCIDENT:
                i7 = ea.f41748o;
                break;
            case TRAFFIC_REPORT:
                i7 = ea.f41749p;
                break;
            case WAYPOINT_ALERT:
                i7 = ea.f41750q;
                break;
            case INCIDENT_CALLOUT:
                i7 = ea.f41755v;
                break;
            case MODERATABLE_TRAFFIC_INCIDENT:
                i7 = ea.A;
                break;
            case CHEVRON_PICKER:
                i7 = ea.B;
                break;
            case SPEED_LIMIT_MODERATION:
                i7 = ea.C;
                break;
            case ASSISTANT_ROUTINE:
                i7 = ea.D;
                break;
            case ASSISTIVE_PICKUP_SHARING_CONFIRMATION:
                i7 = ea.F;
                break;
            case ASSISTIVE_PICKUP_SHARING_NAV_EXIT:
                i7 = ea.G;
                break;
            case REMOVE_WAYPOINT_OR_EXIT_NAVIGATION:
                i7 = ea.H;
                break;
            case ASSISTIVE_PICKUP_SHARING_NOTICE:
                i7 = ea.I;
                break;
            case BETTER_TRIP_PLAN:
                i7 = ea.J;
                break;
            case THERMAL_NIGHT_MODE:
                i7 = ea.K;
                break;
            case MAPS_SUGGESTS_CHARGING_WHEN_BATTERY_IS_LOW:
                i7 = ea.L;
                break;
            case HOV_ROUTE_SUGGESTION:
                i7 = ea.M;
                break;
            default:
                i7 = ea.f41734a;
                break;
        }
        if (!dyVar.f15117b.G()) {
            dyVar.x();
        }
        eb ebVar = (eb) dyVar.f15117b;
        int i8 = i7 - 1;
        if (i7 == 0) {
            throw null;
        }
        ebVar.f41763c = i8;
        ebVar.f41762b |= 1;
        if (sVar instanceof com.google.android.libraries.navigation.internal.sn.y) {
            je jeVar = ((com.google.android.libraries.navigation.internal.sn.y) sVar).f35926a;
            if ((jeVar.f14243b & 32) != 0) {
                ej ejVar = jeVar.f14250i;
                if (ejVar == null) {
                    ejVar = ej.f13728a;
                }
                ej.a aVarB = ej.a.b(ejVar.f13734f);
                if (aVarB == null) {
                    aVarB = ej.a.INFORMATION;
                }
                if (!dyVar.f15117b.G()) {
                    dyVar.x();
                }
                eb ebVar2 = (eb) dyVar.f15117b;
                ebVar2.f41764d = aVarB.f13759e;
                ebVar2.f41762b |= 2;
                fn fnVarB = fn.b(ejVar.f13735g);
                if (fnVarB == null) {
                    fnVarB = fn.UNKNOWN;
                }
                if (!dyVar.f15117b.G()) {
                    dyVar.x();
                }
                eb ebVar3 = (eb) dyVar.f15117b;
                ebVar3.f41765e = fnVarB.L;
                ebVar3.f41762b |= 4;
            }
        } else if ((sVar instanceof com.google.android.libraries.navigation.internal.sn.x) && (dmVarM = ((com.google.android.libraries.navigation.internal.sn.x) sVar).f35923b.m()) != null) {
            if (!dyVar.f15117b.G()) {
                dyVar.x();
            }
            eb ebVar4 = (eb) dyVar.f15117b;
            ebVar4.f41766f = dmVarM.C;
            ebVar4.f41762b |= 8;
        }
        cv cvVar = (cv) cx.f41661a.q();
        if (!cvVar.f15117b.G()) {
            cvVar.x();
        }
        cx cxVar = (cx) cvVar.f15117b;
        eb ebVar5 = (eb) dyVar.v();
        ebVar5.getClass();
        cxVar.f41665d = ebVar5;
        cxVar.f41664c = 16;
        this.f35781a.f35787d.c(cvVar);
    }
}
