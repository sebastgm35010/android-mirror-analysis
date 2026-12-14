package com.google.android.apps.gmm.location.navigation;

import com.mapbox.search.result.SearchAddress;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class as extends com.google.android.libraries.navigation.internal.kh.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2543a;

    public as(List list) {
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        String str = "";
        while (it.hasNext()) {
            com.google.android.libraries.navigation.internal.abt.am amVar = (com.google.android.libraries.navigation.internal.abt.am) it.next();
            sb.append(str);
            sb.append('H');
            int iA = com.google.android.libraries.navigation.internal.abt.ao.a(amVar.f10920b);
            iA = iA == 0 ? com.google.android.libraries.navigation.internal.abt.ao.f10925a : iA;
            if (iA == 0) {
                throw null;
            }
            sb.append(iA - 1);
            sb.append('b');
            sb.append(amVar.f10921c);
            sb.append('c');
            sb.append(amVar.f10922d);
            str = SearchAddress.SEPARATOR;
        }
        this.f2543a = sb.toString();
    }

    @Override // com.google.android.libraries.navigation.internal.kh.e, com.google.android.libraries.navigation.internal.it.a
    public final boolean a() {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.kh.c
    public final com.google.android.libraries.navigation.internal.kh.f c() {
        com.google.android.libraries.navigation.internal.kh.f fVar = new com.google.android.libraries.navigation.internal.kh.f("snapper-metrics");
        fVar.n("metrics", this.f2543a);
        return fVar;
    }

    public final String toString() {
        return "snapper-metrics[" + this.f2543a + "]";
    }
}
