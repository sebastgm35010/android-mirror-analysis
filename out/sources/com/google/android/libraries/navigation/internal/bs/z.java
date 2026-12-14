package com.google.android.libraries.navigation.internal.bs;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.ye.j f21209b = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.libraries.navigation.internal.bs.z");

    public static z b(List list) {
        z zVar = (z) list.get(0);
        int i7 = 1;
        while (i7 < list.size()) {
            z zVar2 = (z) list.get(i7);
            w wVar = null;
            if (zVar != null && zVar2 != null) {
                ArrayList arrayList = new ArrayList();
                x.a(zVar, arrayList);
                x.a(zVar2, arrayList);
                wVar = new w((z[]) arrayList.toArray(new z[0]));
            }
            i7++;
            if (wVar != null) {
                zVar = wVar;
            }
        }
        return zVar;
    }

    public boolean a() {
        return false;
    }
}
