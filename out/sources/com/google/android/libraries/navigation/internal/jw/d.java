package com.google.android.libraries.navigation.internal.jw;

import com.google.android.libraries.navigation.internal.adh.bb;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.dj;

/* JADX INFO: loaded from: classes4.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ye.j f27132a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.jw.d");

    static void a(com.google.android.libraries.navigation.internal.ju.ab abVar) {
        com.google.android.libraries.navigation.internal.yw.ac acVarI = abVar.i();
        if (acVarI != null) {
            bb bbVar = (bb) acVarI.H(5);
            bbVar.z(acVarI);
            com.google.android.libraries.navigation.internal.yw.ab abVar2 = (com.google.android.libraries.navigation.internal.yw.ab) bbVar;
            if (!abVar2.f15117b.G()) {
                abVar2.x();
            }
            bi biVar = abVar2.f15117b;
            com.google.android.libraries.navigation.internal.yw.ac acVar = (com.google.android.libraries.navigation.internal.yw.ac) biVar;
            acVar.f41979f = null;
            acVar.f41976c &= -16777217;
            if (!biVar.G()) {
                abVar2.x();
            }
            bi biVar2 = abVar2.f15117b;
            com.google.android.libraries.navigation.internal.yw.ac acVar2 = (com.google.android.libraries.navigation.internal.yw.ac) biVar2;
            acVar2.f41981h = null;
            acVar2.f41976c &= Integer.MAX_VALUE;
            if (!biVar2.G()) {
                abVar2.x();
            }
            bi biVar3 = abVar2.f15117b;
            com.google.android.libraries.navigation.internal.yw.ac acVar3 = (com.google.android.libraries.navigation.internal.yw.ac) biVar3;
            acVar3.f41983j = null;
            acVar3.f41977d &= -5;
            if (!biVar3.G()) {
                abVar2.x();
            }
            bi biVar4 = abVar2.f15117b;
            com.google.android.libraries.navigation.internal.yw.ac acVar4 = (com.google.android.libraries.navigation.internal.yw.ac) biVar4;
            acVar4.f41980g = null;
            acVar4.f41976c &= -536870913;
            if (!biVar4.G()) {
                abVar2.x();
            }
            bi biVar5 = abVar2.f15117b;
            ((com.google.android.libraries.navigation.internal.yw.ac) biVar5).f41978e = dj.f15216a;
            if (!biVar5.G()) {
                abVar2.x();
            }
            bi biVar6 = abVar2.f15117b;
            com.google.android.libraries.navigation.internal.yw.ac acVar5 = (com.google.android.libraries.navigation.internal.yw.ac) biVar6;
            acVar5.f41984k = null;
            acVar5.f41977d &= -9;
            if (!biVar6.G()) {
                abVar2.x();
            }
            com.google.android.libraries.navigation.internal.yw.ac acVar6 = (com.google.android.libraries.navigation.internal.yw.ac) abVar2.f15117b;
            acVar6.f41982i = null;
            acVar6.f41977d &= -2;
            if (((com.google.android.libraries.navigation.internal.yw.ac) abVar2.v()).k().A()) {
                return;
            }
            ((com.google.android.libraries.navigation.internal.ye.h) f27132a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F(729)).s("MapsData incorrectly attached to impression - this data will be dropped on the server-side. Only allowlisted fields are kept - all new data should be logged via either go/geo-metadata-logging or go/geo-impression-metadata-logging. Ue3LoggingCommonParams: %s.\n See also http://go/gmm-logging-errors#mapsdata-on-impression.", abVar);
        }
    }
}
