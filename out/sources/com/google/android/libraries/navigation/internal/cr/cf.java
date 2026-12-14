package com.google.android.libraries.navigation.internal.cr;

import com.google.android.libraries.navigation.internal.ace.ev;
import com.google.android.libraries.navigation.internal.aco.fc;
import com.google.android.libraries.navigation.internal.aco.fe;
import com.google.android.libraries.navigation.internal.aco.ik;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class cf implements cd {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Map f21768n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.nu.an f21769o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Map f21770p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.nu.an f21771q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Map f21772r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.nu.an f21773s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Map f21774t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.nu.an f21775u;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f21767m = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.cr.cf");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ev f21755a = ev.LEGEND_STYLE_PRIMARY_ROUTE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ev f21756b = ev.LEGEND_STYLE_PRIMARY_ROUTE_STOP_AND_GO;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ev f21757c = ev.LEGEND_STYLE_PRIMARY_ROUTE_SLOW;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ev f21758d = ev.LEGEND_STYLE_PRIMARY_ROUTE_INACTIVE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ev f21759e = ev.LEGEND_STYLE_PRIMARY_ROUTE_INACTIVE_STOP_AND_GO;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ev f21760f = ev.LEGEND_STYLE_PRIMARY_ROUTE_INACTIVE_SLOW;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ev f21761g = ev.LEGEND_STYLE_SECONDARY_ROUTE;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ev f21762h = ev.LEGEND_STYLE_SECONDARY_ROUTE_STOP_AND_GO;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ev f21763i = ev.LEGEND_STYLE_SECONDARY_ROUTE_SLOW;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ev f21764j = ev.LEGEND_STYLE_PRIMARY_ROUTE_CONSUMED;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final ev f21765k = ev.LEGEND_STYLE_PRIMARY_ROUTE_CONSUMED_STOP_AND_GO;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final ev f21766l = ev.LEGEND_STYLE_PRIMARY_ROUTE_CONSUMED_SLOW;

    public cf(Map map, com.google.android.libraries.navigation.internal.nu.an anVar, Map map2, com.google.android.libraries.navigation.internal.nu.an anVar2, Map map3, com.google.android.libraries.navigation.internal.nu.an anVar3, Map map4, com.google.android.libraries.navigation.internal.nu.an anVar4) {
        this.f21768n = map;
        this.f21769o = anVar;
        this.f21770p = map2;
        this.f21771q = anVar2;
        this.f21772r = map3;
        this.f21773s = anVar3;
        this.f21774t = map4;
        this.f21775u = anVar4;
    }

    @Override // com.google.android.libraries.navigation.internal.cr.am
    public final void a(com.google.android.libraries.navigation.internal.nu.au auVar) {
        auVar.k(this.f21769o);
        auVar.k(this.f21771q);
        auVar.k(this.f21773s);
        auVar.k(this.f21775u);
    }

    @Override // com.google.android.libraries.navigation.internal.cr.am
    public final cc b(ak akVar) {
        return new bd(this, akVar.f21638a, akVar.f21639b, new cg(akVar.f21640c, this));
    }

    @Override // com.google.android.libraries.navigation.internal.cr.cd
    public final com.google.android.libraries.navigation.internal.nu.an c(ik ikVar) {
        return this.f21774t.containsKey(ikVar) ? (com.google.android.libraries.navigation.internal.nu.an) this.f21774t.get(ikVar) : this.f21775u;
    }

    @Override // com.google.android.libraries.navigation.internal.cr.cd
    public final com.google.android.libraries.navigation.internal.nu.an d(ik ikVar) {
        return this.f21768n.containsKey(ikVar) ? (com.google.android.libraries.navigation.internal.nu.an) this.f21768n.get(ikVar) : this.f21769o;
    }

    @Override // com.google.android.libraries.navigation.internal.cr.cd
    public final com.google.android.libraries.navigation.internal.nu.an e(ik ikVar) {
        return this.f21770p.containsKey(ikVar) ? (com.google.android.libraries.navigation.internal.nu.an) this.f21770p.get(ikVar) : this.f21771q;
    }

    @Override // com.google.android.libraries.navigation.internal.cr.cd
    public final com.google.android.libraries.navigation.internal.nu.an f(ik ikVar) {
        return this.f21772r.containsKey(ikVar) ? (com.google.android.libraries.navigation.internal.nu.an) this.f21772r.get(ikVar) : this.f21773s;
    }

    @Override // com.google.android.libraries.navigation.internal.cr.cd
    public final ev g(fe feVar) {
        fc fcVar = feVar.f13821e;
        if (fcVar == null) {
            fcVar = fc.f13810a;
        }
        ev evVarB = ev.b(fcVar.f13813c);
        if (evVarB == null) {
            evVarB = ev.LEGEND_STYLE_UNDEFINED;
        }
        return evVarB == ev.LEGEND_STYLE_UNDEFINED ? ev.LEGEND_STYLE_JAMCIDENT_PRIMARY_ROUTE : evVarB;
    }
}
