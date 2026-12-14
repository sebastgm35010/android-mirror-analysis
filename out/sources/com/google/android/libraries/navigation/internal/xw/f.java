package com.google.android.libraries.navigation.internal.xw;

import com.google.android.libraries.navigation.internal.xt.af;
import com.google.android.libraries.navigation.internal.xt.ah;
import com.google.android.libraries.navigation.internal.xt.ak;
import com.google.android.libraries.navigation.internal.xt.an;
import com.google.android.libraries.navigation.internal.xt.at;
import com.google.android.libraries.navigation.internal.xt.au;
import com.google.android.libraries.navigation.internal.xt.j;
import com.google.android.libraries.navigation.internal.xt.t;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class f {
    public static final ah a() {
        final t tVarA = at.a(null, au.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS);
        return new ah() { // from class: com.google.android.libraries.navigation.internal.xw.d
            @Override // com.google.android.libraries.navigation.internal.xt.ah, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                at.a(tVarA, au.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS);
            }
        };
    }

    public static Runnable b(Runnable runnable) {
        return at.d(au.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS) ? ak.e(runnable) : runnable;
    }

    public static Callable c(Callable callable) {
        if (!at.d(au.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS)) {
            return callable;
        }
        ak akVar = ak.f39350a;
        Intrinsics.j(callable, "callable");
        af afVarC = j.c();
        Intrinsics.i(afVarC, "getOrCreateDebug(...)");
        return new an(afVarC, callable);
    }
}
