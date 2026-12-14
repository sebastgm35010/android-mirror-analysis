package com.google.android.apps.gmm.location.navigation;

import android.content.Context;
import android.telephony.TelephonyManager;
import com.google.android.libraries.navigation.internal.abb.kq;
import com.google.android.libraries.navigation.internal.abb.kr;
import java.util.concurrent.Executor;
import net.easyconn.carman.mirror.PalaceGridItemLocal;

/* JADX INFO: loaded from: classes3.dex */
public final class cb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f2625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.hi.d f2626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f2627c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.hc.p f2628d;

    public cb(Context context, com.google.android.libraries.navigation.internal.hi.d dVar, com.google.android.libraries.navigation.internal.hc.p pVar, Executor executor) {
        this.f2625a = context.getApplicationContext();
        this.f2626b = dVar;
        this.f2628d = pVar;
        this.f2627c = executor;
    }

    public final void a(com.google.android.libraries.navigation.internal.di.n nVar) {
        String networkOperator;
        com.google.android.libraries.geo.mapcore.api.model.z zVarH = nVar.h();
        int iO = zVarH.o();
        Context context = this.f2625a;
        if (iO < 3000000 || zVarH.o() > 54000000 || zVarH.q() < 72000000 || zVarH.q() > 136000000) {
            return;
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(PalaceGridItemLocal.KEY_PHONE);
            if (telephonyManager != null && (networkOperator = telephonyManager.getNetworkOperator()) != null && networkOperator.length() > 3 && Integer.parseInt(networkOperator.substring(0, 3)) != 460) {
                return;
            }
        } catch (NumberFormatException unused) {
        }
        com.google.android.libraries.navigation.internal.hi.d dVar = this.f2626b;
        com.google.android.libraries.navigation.internal.hc.p pVar = this.f2628d;
        Executor executor = this.f2627c;
        if (com.google.android.libraries.navigation.internal.dd.h.f22436a == null) {
            com.google.android.libraries.navigation.internal.dd.h.b(dVar, pVar, executor);
        }
        com.google.android.libraries.navigation.internal.dd.h hVar = com.google.android.libraries.navigation.internal.dd.h.f22436a;
        long[] jArr = hVar.f22443g;
        long jO = jArr[0] + (jArr[1] * ((long) zVarH.o()));
        long jQ = jArr[2] * ((long) zVarH.q());
        long jO2 = jArr[3] + (jArr[4] * ((long) zVarH.o()));
        long jQ2 = jArr[5] * ((long) zVarH.q());
        int i7 = hVar.f22441e / 2;
        com.google.android.libraries.geo.mapcore.api.model.z zVar = hVar.f22439c;
        if (zVar != null && Math.abs(zVarH.o() - zVar.o()) < i7) {
            int iQ = zVarH.q() - hVar.f22439c.q();
            while (iQ < 0) {
                iQ += 360000000;
            }
            if (Math.min(iQ, (int) (360000000 - ((long) iQ))) >= i7) {
            }
            nVar.x(com.google.android.libraries.geo.mapcore.api.model.z.w((int) ((jO + jQ) / 1000000), (int) ((jO2 + jQ2) / 1000000)));
        }
        if (!zVarH.equals(hVar.f22439c) && !zVarH.equals(hVar.f22440d)) {
            hVar.f22440d = zVarH;
            com.google.android.libraries.navigation.internal.hc.p pVar2 = hVar.f22446j;
            kq kqVar = (kq) kr.f9254a.q();
            com.google.android.libraries.navigation.internal.aeg.y yVar = (com.google.android.libraries.navigation.internal.aeg.y) com.google.android.libraries.navigation.internal.aeg.z.f18100a.q();
            int iO2 = hVar.f22440d.o();
            if (!yVar.f15117b.G()) {
                yVar.x();
            }
            com.google.android.libraries.navigation.internal.aeg.z zVar2 = (com.google.android.libraries.navigation.internal.aeg.z) yVar.f15117b;
            zVar2.f18102b |= 1;
            zVar2.f18103c = iO2;
            int iQ2 = hVar.f22440d.q();
            if (!yVar.f15117b.G()) {
                yVar.x();
            }
            com.google.android.libraries.navigation.internal.aeg.z zVar3 = (com.google.android.libraries.navigation.internal.aeg.z) yVar.f15117b;
            zVar3.f18102b |= 2;
            zVar3.f18104d = iQ2;
            if (!kqVar.f15117b.G()) {
                kqVar.x();
            }
            kr krVar = (kr) kqVar.f15117b;
            com.google.android.libraries.navigation.internal.aeg.z zVar4 = (com.google.android.libraries.navigation.internal.aeg.z) yVar.v();
            zVar4.getClass();
            krVar.f9257c = zVar4;
            krVar.f9256b |= 1;
            pVar2.a((kr) kqVar.v(), new com.google.android.libraries.navigation.internal.dd.g(hVar), hVar.f22445i);
        }
        nVar.x(com.google.android.libraries.geo.mapcore.api.model.z.w((int) ((jO + jQ) / 1000000), (int) ((jO2 + jQ2) / 1000000)));
    }
}
