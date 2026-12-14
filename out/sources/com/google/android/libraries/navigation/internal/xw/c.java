package com.google.android.libraries.navigation.internal.xw;

import com.google.android.libraries.navigation.internal.xt.ak;
import com.google.android.libraries.navigation.internal.xt.ap;
import com.google.android.libraries.navigation.internal.xt.at;
import com.google.android.libraries.navigation.internal.xt.au;
import com.google.android.libraries.navigation.internal.ya.aa;
import com.google.android.libraries.navigation.internal.ze.as;
import com.google.android.libraries.navigation.internal.ze.ax;
import com.google.android.libraries.navigation.internal.ze.bh;
import com.google.android.libraries.navigation.internal.ze.j;
import com.google.android.libraries.navigation.internal.ze.t;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public static bh a(bh bhVar, aa aaVar, Executor executor) {
        return at.d(au.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS) ? j.h(bhVar, ak.b(aaVar), executor) : j.h(bhVar, aaVar, executor);
    }

    public static bh b(bh bhVar, t tVar, Executor executor) {
        return at.d(au.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS) ? j.i(bhVar, ak.d(tVar), executor) : j.i(bhVar, tVar, executor);
    }

    public static void c(bh bhVar, as callback, Executor executor) {
        if (!at.d(au.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS)) {
            ax.m(bhVar, callback, executor);
            return;
        }
        ak akVar = ak.f39350a;
        Intrinsics.j(callback, "callback");
        ax.m(bhVar, new ap(com.google.android.libraries.navigation.internal.xt.j.c(), callback), executor);
    }
}
