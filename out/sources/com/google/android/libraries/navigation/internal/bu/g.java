package com.google.android.libraries.navigation.internal.bu;

import com.google.android.libraries.navigation.internal.aco.ag;
import com.google.android.libraries.navigation.internal.aco.ah;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.mm;
import java.util.Collection;

/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fu f21250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final fu f21251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final fu f21252c;

    static {
        com.google.android.libraries.navigation.internal.acv.s sVar = com.google.android.libraries.navigation.internal.acv.s.SVG;
        f21250a = new mm(sVar);
        com.google.android.libraries.navigation.internal.acv.s sVar2 = com.google.android.libraries.navigation.internal.acv.s.PNG;
        f21251b = new mm(sVar2);
        f21252c = fu.p(sVar, sVar2);
    }

    public static String a(String str) {
        return (str.startsWith("http:") || str.startsWith("https:")) ? str : "https:".concat(str);
    }

    public static void b(Collection collection, ah ahVar) {
        for (ag agVar : ahVar.f13353e) {
            if ((agVar.f13344b & 1) != 0) {
                collection.add(a(agVar.f13345c));
            }
        }
    }

    public static String c(ah ahVar, fu fuVar, int i7) {
        if (ahVar.f13353e.size() == 0) {
            return null;
        }
        for (ag agVar : ahVar.f13353e) {
            com.google.android.libraries.navigation.internal.acv.s sVarB = com.google.android.libraries.navigation.internal.acv.s.b(agVar.f13346d);
            if (sVarB == null) {
                sVarB = com.google.android.libraries.navigation.internal.acv.s.PNG;
            }
            if (fuVar.contains(sVarB)) {
                int iA = com.google.android.libraries.navigation.internal.acv.u.a(agVar.f13347e);
                if (iA == 0) {
                    iA = com.google.android.libraries.navigation.internal.acv.u.f14858a;
                }
                if (iA == i7 && (agVar.f13344b & 1) != 0) {
                    String str = agVar.f13345c;
                    if (!str.isEmpty()) {
                        return a(str);
                    }
                }
            }
        }
        return null;
    }
}
