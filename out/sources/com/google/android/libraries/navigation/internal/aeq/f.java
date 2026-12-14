package com.google.android.libraries.navigation.internal.aeq;

import com.google.android.libraries.navigation.internal.wu.av;
import com.google.android.libraries.navigation.internal.wu.bd;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.lx;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final av f18295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final av f18296b;

    static {
        lx lxVar = lx.f40159a;
        fu fuVarQ = fu.q("MAPS_API", "GMM_REALTIME_COUNTERS", "NAVIGATION_SDK_COUNTERS");
        f18295a = bd.c("45660033", false, "nav_android_sdk", fuVarQ, true);
        f18296b = bd.c("45663871", false, "nav_android_sdk", fuVarQ, true);
    }

    @Override // com.google.android.libraries.navigation.internal.aeq.e
    public final boolean a() {
        return ((Boolean) f18295a.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeq.e
    public final boolean b() {
        return ((Boolean) f18296b.a()).booleanValue();
    }
}
