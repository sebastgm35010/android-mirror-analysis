package com.google.android.libraries.navigation.internal.wf;

import com.google.android.libraries.navigation.NavigationRoadStretchRenderingData;
import com.google.android.libraries.navigation.NavigationTrafficData;
import com.google.android.libraries.navigation.internal.aco.ig;
import com.google.android.libraries.navigation.internal.aco.ik;
import com.google.android.libraries.navigation.internal.aco.il;
import com.google.android.libraries.navigation.internal.aco.im;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class bc {
    public static NavigationTrafficData a(ig igVar, int i7, int i8) throws Throwable {
        int i9;
        int i10;
        ArrayList arrayList = new ArrayList();
        im imVar = igVar.f14160i;
        if (imVar == null) {
            imVar = im.f14181a;
        }
        for (il ilVar : imVar.f14183b) {
            int i11 = ilVar.f14179d;
            if (i11 >= 0 && (i9 = ilVar.f14180e) >= 0 && (i10 = i9 + i11) > i8 && i11 < i7) {
                if (i11 < i8) {
                    if (i7 < i10) {
                        i10 = i7;
                    }
                    try {
                        NavigationRoadStretchRenderingData.Builder builder = new NavigationRoadStretchRenderingData.Builder();
                        ik ikVarB = ik.b(ilVar.f14178c);
                        if (ikVarB == null) {
                            ikVarB = ik.UNKNOWN_STYLE;
                        }
                        builder.setStyle(ikVarB);
                        builder.setOffsetMeters(0);
                        builder.setLengthMeters(i10 - i8);
                        arrayList.add(builder.build());
                    } catch (IllegalArgumentException e7) {
                        e7.getMessage();
                    }
                } else {
                    NavigationRoadStretchRenderingData.Builder builder2 = new NavigationRoadStretchRenderingData.Builder();
                    ik ikVarB2 = ik.b(ilVar.f14178c);
                    if (ikVarB2 == null) {
                        ikVarB2 = ik.UNKNOWN_STYLE;
                    }
                    builder2.setStyle(ikVarB2);
                    builder2.setOffsetMeters(i11 - i8);
                    builder2.setLengthMeters(i7 < i10 ? i7 - i11 : ilVar.f14180e);
                    arrayList.add(builder2.build());
                }
            }
        }
        return new NavigationTrafficData(com.google.android.libraries.navigation.internal.yc.er.o(arrayList));
    }
}
