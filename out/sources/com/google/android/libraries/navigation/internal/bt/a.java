package com.google.android.libraries.navigation.internal.bt;

import com.google.android.libraries.geo.mapcore.api.model.ar;
import com.google.android.libraries.geo.mapcore.api.model.as;
import com.google.android.libraries.geo.mapcore.api.model.r;
import com.google.android.libraries.geo.mapcore.api.model.t;
import com.google.android.libraries.geo.mapcore.api.model.z;
import com.google.android.libraries.navigation.internal.bs.av;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.nk;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f21210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final as f21211b;

    /* JADX WARN: Multi-variable type inference failed */
    public a(List list, List list2, int i7) {
        this.f21210a = list;
        as asVar = null;
        ar arVar = new ar(null);
        nk it = ((er) list2).iterator();
        boolean z6 = true;
        while (it.hasNext()) {
            arVar.a((r) it.next());
            z6 = false;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            av avVar = (av) it2.next();
            t tVarF = i7 == -1 ? avVar.f() : avVar.g();
            if (tVarF != null) {
                arVar.a(tVarF.f3771a);
                arVar.a(tVarF.f3772b);
                z6 = false;
            }
        }
        if (!z6) {
            com.google.android.libraries.navigation.internal.ya.ar.l(arVar.f3656b != Integer.MAX_VALUE, "No points included");
            com.google.android.libraries.navigation.internal.ya.ar.k(arVar.f3657c != Integer.MIN_VALUE);
            com.google.android.libraries.navigation.internal.ya.ar.k(arVar.f3658d != Integer.MIN_VALUE);
            com.google.android.libraries.navigation.internal.ya.ar.k(arVar.f3659e != Integer.MAX_VALUE);
            z zVar = new z((arVar.f3656b + arVar.f3657c) / 2, (arVar.f3659e + arVar.f3658d) / 2);
            zVar.S(-arVar.f3655a);
            asVar = new as(zVar, arVar.f3657c - arVar.f3656b, arVar.f3658d - arVar.f3659e, (float) Math.toDegrees(arVar.f3655a));
        }
        this.f21211b = asVar;
    }
}
