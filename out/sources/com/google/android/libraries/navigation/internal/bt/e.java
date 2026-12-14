package com.google.android.libraries.navigation.internal.bt;

import com.google.android.libraries.navigation.internal.ace.ev;
import com.google.android.libraries.navigation.internal.ace.fd;
import com.google.android.libraries.navigation.internal.aco.ec;
import com.google.android.libraries.navigation.internal.aco.fc;
import com.google.android.libraries.navigation.internal.aco.fe;
import com.google.android.libraries.navigation.internal.nu.an;
import com.google.android.libraries.navigation.internal.nu.au;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final an f21234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f21235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f21236c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f21237d;

    private e(an anVar, boolean z6, boolean z7, int i7) {
        this.f21234a = anVar;
        this.f21235b = z6;
        this.f21236c = z7;
        this.f21237d = i7;
    }

    public static e a(ec ecVar, au auVar) {
        ev evVar = ev.LEGEND_STYLE_UNDEFINED;
        an anVarF = auVar.f(evVar);
        int i7 = fd.f12008a;
        if ((ecVar.f13708b & 1) != 0) {
            ev evVarB = ev.b(ecVar.f13709c);
            if (evVarB == null) {
                evVarB = evVar;
            }
            if (evVarB != evVar) {
                if ((ecVar.f13708b & 2) != 0) {
                    ev evVarB2 = ev.b(ecVar.f13710d);
                    if (evVarB2 == null) {
                        evVarB2 = evVar;
                    }
                    if (evVarB2 != evVar) {
                        return new e(anVarF, true, true, i7);
                    }
                }
                return new e(anVarF, true, false, i7);
            }
        }
        return new e(anVarF, i7);
    }

    public static e b(fe feVar, au auVar) {
        if ((feVar.f13818b & 1) == 0) {
            return new e(auVar.f(ev.LEGEND_STYLE_PRIMARY_ROUTE_SLOW), fd.f12008a);
        }
        fc fcVar = feVar.f13821e;
        if (fcVar == null) {
            fcVar = fc.f13810a;
        }
        ev evVarB = ev.b(fcVar.f13813c);
        if (evVarB == null) {
            evVarB = ev.LEGEND_STYLE_UNDEFINED;
        }
        an anVarF = auVar.f(evVarB);
        int i7 = (evVarB == ev.LEGEND_STYLE_JAMCIDENT || evVarB == ev.LEGEND_STYLE_ROAD_CLOSURE) ? fd.f12009b : fd.f12008a;
        if ((fcVar.f13812b & 2) != 0) {
            ev evVarB2 = ev.b(fcVar.f13814d);
            if (evVarB2 == null) {
                evVarB2 = ev.LEGEND_STYLE_UNDEFINED;
            }
            ev evVar = ev.LEGEND_STYLE_UNDEFINED;
            if (evVarB2 != evVar) {
                if ((fcVar.f13812b & 4) != 0) {
                    ev evVarB3 = ev.b(fcVar.f13815e);
                    if (evVarB3 == null) {
                        evVarB3 = evVar;
                    }
                    if (evVarB3 != evVar) {
                        return new e(anVarF, true, true, i7);
                    }
                }
                return new e(anVarF, true, false, i7);
            }
        }
        return new e(anVarF, i7);
    }

    private e(an anVar, int i7) {
        this(anVar, false, false, i7);
    }
}
