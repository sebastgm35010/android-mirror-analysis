package com.google.android.libraries.navigation.internal.cx;

import android.content.res.Resources;
import com.google.android.libraries.geo.mapcore.renderer.cj;
import com.google.android.libraries.navigation.internal.ace.ev;
import com.google.android.libraries.navigation.internal.cr.ap;
import com.google.android.libraries.navigation.internal.nu.an;
import com.google.android.libraries.navigation.internal.nu.au;

/* JADX INFO: loaded from: classes4.dex */
public final class q {
    public static final r a(au auVar, Resources resources) {
        an anVarF = auVar.f(ev.LEGEND_STYLE_PRIMARY_ROUTE_CONSUMED);
        an anVarF2 = auVar.f(ev.LEGEND_STYLE_SECONDARY_ROUTE);
        an anVarF3 = auVar.f(ev.LEGEND_STYLE_BIKE_LANE_SECONDARY_ROUTE);
        int i7 = com.google.android.libraries.navigation.internal.qa.c.f33185a;
        cj cjVar = cj.POLYLINE;
        an anVarA = ap.a(resources, i7, auVar, cjVar, 1);
        ev evVar = ev.LEGEND_STYLE_SECONDARY_ROUTE_STOP_AND_GO;
        an anVarF4 = auVar.f(evVar);
        an anVarF5 = auVar.f(ev.LEGEND_STYLE_PRIMARY_ROUTE_INACTIVE);
        an anVarF6 = auVar.f(ev.LEGEND_STYLE_PRIMARY_ROUTE);
        an anVarF7 = auVar.f(ev.LEGEND_STYLE_BIKE_LANE_PRIMARY_ROUTE);
        an anVarF8 = auVar.f(ev.LEGEND_STYLE_MARKED_BIKE_LANE_PRIMARY_ROUTE);
        an anVarA2 = ap.a(resources, com.google.android.libraries.navigation.internal.qa.c.f33187c, auVar, cjVar, 1);
        ev evVar2 = ev.LEGEND_STYLE_PRIMARY_ROUTE_STOP_AND_GO;
        an anVarF9 = auVar.f(evVar2);
        return new r(auVar, anVarF, auVar.f(ev.LEGEND_STYLE_PRIMARY_ROUTE_CONSUMED_STOP_AND_GO), auVar.f(ev.LEGEND_STYLE_PRIMARY_ROUTE_CONSUMED_SLOW), anVarF2, anVarF3, anVarA, anVarF4, auVar.f(ev.LEGEND_STYLE_SECONDARY_ROUTE_SLOW), auVar.f(evVar), anVarF5, anVarF6, anVarF7, anVarF8, anVarA2, anVarF9, auVar.f(ev.LEGEND_STYLE_PRIMARY_ROUTE_SLOW), auVar.f(evVar2), auVar.f(ev.LEGEND_STYLE_PRIMARY_ROUTE_INACTIVE_SLOW), auVar.f(ev.LEGEND_STYLE_PRIMARY_ROUTE_INACTIVE_STOP_AND_GO));
    }
}
