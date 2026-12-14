package com.google.android.libraries.navigation.internal.wf;

import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.libraries.navigation.DisplayOptions;
import com.google.android.libraries.navigation.Waypoint;
import com.google.android.libraries.navigation.internal.aco.lh;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class z {
    public static com.google.android.libraries.navigation.internal.em.a a(int i7) {
        if (i7 != 1) {
            return i7 != 2 ? com.google.android.libraries.navigation.internal.em.a.AUTO : com.google.android.libraries.navigation.internal.em.a.FORCE_NIGHT;
        }
        return com.google.android.libraries.navigation.internal.em.a.FORCE_DAY;
    }

    public static com.google.android.libraries.navigation.internal.rl.d b(DisplayOptions displayOptions) {
        com.google.android.libraries.navigation.internal.rl.c cVarB = com.google.android.libraries.navigation.internal.rl.d.b();
        cVarB.b(displayOptions.getHideDestinationMarkers());
        return cVarB.a();
    }

    @Nullable
    public static Waypoint c(com.google.android.libraries.navigation.internal.bs.cg cgVar) {
        if (!cgVar.W()) {
            if (cgVar.w() != null) {
                try {
                    return Waypoint.c(cgVar.w(), cgVar.y());
                } catch (Waypoint.UnsupportedPlaceIdException unused) {
                }
            }
            return null;
        }
        if (com.google.android.libraries.navigation.internal.ya.aq.c(cgVar.w())) {
            com.google.android.libraries.geo.mapcore.api.model.r rVarN = cgVar.n();
            return Waypoint.b(rVarN.f3765a, rVarN.f3766b, cgVar.y());
        }
        com.google.android.libraries.navigation.internal.bs.cf cfVarL = com.google.android.libraries.navigation.internal.bs.cg.L();
        com.google.android.libraries.navigation.internal.bs.cf cfVarH = cfVarL.h(cgVar.n());
        com.google.android.libraries.navigation.internal.bs.q qVar = (com.google.android.libraries.navigation.internal.bs.q) cfVarH;
        qVar.f21145d = cgVar.w();
        qVar.f21146e = cgVar.y();
        cfVarH.y();
        if (!com.google.android.libraries.navigation.internal.ya.aq.c(cgVar.y())) {
            cfVarL.c(lh.ENTITY_TYPE_NICKNAME);
        }
        return new Waypoint(cfVarL.I());
    }

    public static List d(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.google.android.libraries.geo.mapcore.api.model.r rVar = (com.google.android.libraries.geo.mapcore.api.model.r) it.next();
            arrayList.add(new LatLng(rVar.f3765a, rVar.f3766b));
        }
        return arrayList;
    }
}
