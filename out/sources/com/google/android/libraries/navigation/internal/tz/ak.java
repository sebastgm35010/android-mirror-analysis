package com.google.android.libraries.navigation.internal.tz;

import com.google.android.libraries.navigation.internal.aco.ej;
import com.google.android.libraries.navigation.internal.aco.jb;
import com.google.android.libraries.navigation.internal.aco.je;
import com.google.android.libraries.navigation.internal.yc.ev;
import com.google.android.libraries.navigation.internal.yc.ez;

/* JADX INFO: loaded from: classes4.dex */
public final class ak {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f37074a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f37075b = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.tz.ak");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ez f37076c;

    static {
        ev evVar = new ev();
        evVar.e(jb.DEFAULT_NONE, -1);
        evVar.e(jb.DING_DAH, Integer.valueOf(com.google.android.libraries.navigation.internal.ef.g.f23826g));
        evVar.e(jb.DING_DEE, Integer.valueOf(com.google.android.libraries.navigation.internal.ef.g.f23827h));
        evVar.e(jb.DING_DONG, Integer.valueOf(com.google.android.libraries.navigation.internal.ef.g.f23828i));
        evVar.e(jb.DRING_DRING, Integer.valueOf(com.google.android.libraries.navigation.internal.ef.g.f23829j));
        evVar.e(jb.TAH_LAH_LAH, Integer.valueOf(com.google.android.libraries.navigation.internal.ef.g.f23830k));
        evVar.e(jb.TOO_LOO, Integer.valueOf(com.google.android.libraries.navigation.internal.ef.g.f23831l));
        f37076c = evVar.d();
    }

    static int a(jb jbVar) {
        Integer num = (Integer) f37076c.get(jbVar);
        return num != null ? num.intValue() : com.google.android.libraries.navigation.internal.ef.g.f23828i;
    }

    public static com.google.android.libraries.navigation.internal.rs.d b(je jeVar, int i7, String str, com.google.android.libraries.navigation.internal.rr.h hVar) {
        if (jeVar.f14247f.size() <= 0) {
            ((com.google.android.libraries.navigation.internal.ye.h) f37075b.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 1868)).p("Unexpected TrafficReportPrompt without spoken text.");
            return new com.google.android.libraries.navigation.internal.rs.d(com.google.android.libraries.navigation.internal.rs.c.OTHER, null, "", null, null, -1);
        }
        jb jbVarB = jb.b(jeVar.f14246e);
        if (jbVarB == null) {
            jbVarB = jb.DEFAULT_NONE;
        }
        return hVar.c(a(jbVarB), jeVar.f14247f, i7, str);
    }

    public static void c(je jeVar, com.google.android.libraries.navigation.internal.bq.d dVar, y yVar) {
        if ((jeVar.f14243b & 32) != 0) {
            ej ejVar = jeVar.f14250i;
            if (ejVar == null) {
                ejVar = ej.f13728a;
            }
            com.google.android.libraries.navigation.internal.aco.ah ahVar = ejVar.f13751w;
            if (ahVar == null) {
                ahVar = com.google.android.libraries.navigation.internal.aco.ah.f13348a;
            }
            com.google.android.libraries.navigation.internal.bu.d dVar2 = (com.google.android.libraries.navigation.internal.bu.d) com.google.android.libraries.navigation.internal.bu.l.a(ahVar);
            yVar.M(com.google.android.libraries.navigation.internal.cf.d.a(dVar2.f21242a, dVar2.f21243b, dVar, new aj(yVar)));
        }
    }
}
