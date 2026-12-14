package com.google.android.libraries.navigation.internal.rl;

import android.content.Context;
import com.google.android.libraries.geo.mapcore.api.model.au;
import com.google.android.libraries.navigation.internal.bs.ac;
import com.google.android.libraries.navigation.internal.bs.af;
import com.google.android.libraries.navigation.internal.bs.bd;
import com.google.android.libraries.navigation.internal.bs.be;
import com.google.android.libraries.navigation.internal.bs.cg;
import com.google.android.libraries.navigation.internal.ya.ar;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.lr;
import com.google.android.libraries.navigation.internal.yc.nk;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f34120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final be f34121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final er f34122c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final af f34123d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final bd f34124e;

    static {
        be beVar = be.f21000c;
        int i7 = er.f39868d;
        f34120a = new e(beVar, lr.f40142a, null, null);
    }

    private e(be beVar, er erVar, af afVar, bd bdVar) {
        this.f34122c = erVar;
        this.f34123d = afVar;
        this.f34124e = bdVar;
        this.f34121b = beVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static e b(af afVar, Context context) {
        bd bdVar;
        ac acVar = afVar.f20899a;
        int iA = acVar.a();
        if (iA < 0) {
            iA = acVar.b();
        }
        nk it = ((er) afVar.d(context)).iterator();
        do {
            if (!it.hasNext()) {
                bdVar = null;
                break;
            }
            bdVar = (bd) it.next();
        } while (bdVar.f20976d != iA);
        ar.q(bdVar);
        be beVarH = be.h(iA, afVar.d(context));
        er erVarO = er.o(bdVar.E());
        ar.a(!erVarO.isEmpty());
        ar.b(erVarO.size() == bdVar.f20977e.b(), "Number of Waypoints given is not equal to the number of trips in directionsStorage");
        return new e(beVarH, erVarO, afVar, bdVar);
    }

    public static List c(au auVar) {
        int iA = auVar.a();
        ArrayList arrayList = new ArrayList(iA);
        for (int i7 = 0; i7 < iA; i7++) {
            arrayList.add(auVar.b(i7).t());
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final cg a() {
        return (cg) this.f34122c.get(0);
    }

    public final boolean d() {
        return !this.f34122c.isEmpty();
    }
}
