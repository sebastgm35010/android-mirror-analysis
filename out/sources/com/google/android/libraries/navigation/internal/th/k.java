package com.google.android.libraries.navigation.internal.th;

import com.google.android.libraries.navigation.internal.aef.db;
import com.google.android.libraries.navigation.internal.ti.t;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f36568a = new HashMap();

    public k(com.google.android.libraries.navigation.internal.gk.d dVar, com.google.android.libraries.navigation.internal.jp.h hVar, com.google.android.libraries.navigation.internal.rl.f fVar, com.google.android.libraries.navigation.internal.oj.m mVar, t tVar, float f7) {
        int i7 = 2;
        boolean[] zArr = {true, false};
        int i8 = 0;
        while (i8 < i7) {
            boolean z6 = zArr[i8];
            int i9 = 0;
            while (i9 < i7) {
                boolean z7 = zArr[i9];
                com.google.android.libraries.navigation.internal.ti.a aVar = new com.google.android.libraries.navigation.internal.ti.a();
                aVar.b(db.CAMERA_2D_NORTH_UP);
                aVar.c(z7);
                aVar.d(z6);
                com.google.android.libraries.navigation.internal.ti.i iVarA = aVar.a();
                this.f36568a.put(iVarA, new p(dVar, iVarA, fVar, com.google.android.libraries.navigation.internal.ol.h.LOCATION_ONLY));
                com.google.android.libraries.navigation.internal.ti.a aVar2 = new com.google.android.libraries.navigation.internal.ti.a();
                aVar2.b(db.CAMERA_2D_HEADING_UP);
                aVar2.c(z7);
                aVar2.d(z6);
                com.google.android.libraries.navigation.internal.ti.i iVarA2 = aVar2.a();
                HashMap map = this.f36568a;
                com.google.android.libraries.navigation.internal.ol.h hVar2 = com.google.android.libraries.navigation.internal.ol.h.LOCATION_AND_BEARING;
                map.put(iVarA2, new p(dVar, iVarA2, fVar, hVar2));
                com.google.android.libraries.navigation.internal.ti.a aVar3 = new com.google.android.libraries.navigation.internal.ti.a();
                aVar3.b(db.CAMERA_3D);
                aVar3.c(z7);
                aVar3.d(z6);
                com.google.android.libraries.navigation.internal.ti.i iVarA3 = aVar3.a();
                this.f36568a.put(iVarA3, new o(dVar, hVar, iVarA3, hVar2, new l(dVar, iVarA3, mVar, f7), tVar));
                i9++;
                i7 = 2;
            }
            i8++;
            i7 = 2;
        }
    }
}
