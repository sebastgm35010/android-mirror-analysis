package com.google.android.libraries.navigation.environment;

import android.content.Context;
import android.net.Uri;

/* JADX INFO: loaded from: classes4.dex */
public final class dd {
    static com.google.android.libraries.navigation.internal.xi.k a(Context context, com.google.android.libraries.navigation.internal.xi.p pVar) {
        if (!com.google.android.libraries.navigation.internal.aeq.g.c()) {
            return null;
        }
        com.google.android.libraries.navigation.internal.xa.f fVar = new com.google.android.libraries.navigation.internal.xa.f(context);
        fVar.b("navsdk");
        fVar.c("quota_cache.pb");
        Uri uriA = fVar.a();
        com.google.android.libraries.navigation.internal.xi.l lVarH = com.google.android.libraries.navigation.internal.xi.m.h();
        lVarH.d(uriA);
        lVarH.c(com.google.android.libraries.navigation.internal.wj.b.f38698a);
        return pVar.a(lVarH.a());
    }
}
