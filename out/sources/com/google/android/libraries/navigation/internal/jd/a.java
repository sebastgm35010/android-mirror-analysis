package com.google.android.libraries.navigation.internal.jd;

import com.google.android.libraries.navigation.internal.aco.fq;
import com.google.android.libraries.navigation.internal.aco.fr;
import com.google.android.libraries.navigation.internal.mu.ah;
import com.google.android.libraries.navigation.internal.mu.ai;
import com.google.android.libraries.navigation.internal.qh.h;
import com.google.android.libraries.navigation.internal.qi.g;
import com.google.android.libraries.navigation.internal.qi.k;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f26833a = "a";

    private a() {
    }

    public static ah a(k kVar) {
        ah ahVarE = kVar == null ? null : kVar.e();
        return ahVarE == null ? ai.c() : ahVarE;
    }

    public static ah b(String str, h hVar, g gVar) {
        return a(str == null ? null : hVar.d(str, f26833a, gVar));
    }

    public static Boolean c(fr frVar) {
        boolean z6 = false;
        if (frVar != null) {
            int iA = fq.a(frVar.f13891c);
            if (iA == 0) {
                iA = fq.f13884a;
            }
            if (iA == fq.f13885b) {
                z6 = true;
            }
        }
        return Boolean.valueOf(z6);
    }

    public static String d(String str) {
        if (str == null) {
            return null;
        }
        return str.startsWith("http") ? str : "https:".concat(str);
    }
}
