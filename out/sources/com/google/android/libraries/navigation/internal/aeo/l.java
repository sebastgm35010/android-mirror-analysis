package com.google.android.libraries.navigation.internal.aeo;

import com.google.android.libraries.navigation.internal.wu.av;
import com.google.android.libraries.navigation.internal.wu.bd;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.lx;

/* JADX INFO: loaded from: classes4.dex */
public final class l implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final av f18268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final av f18269b;

    static {
        lx lxVar = lx.f40159a;
        fu fuVarP = fu.p("MAPS_API", "GMM_REALTIME_COUNTERS");
        f18268a = bd.c("ContextualStyling__enable_custom_roadmap_dark", false, "com.google.android.gms.maps", fuVarP, true);
        f18269b = bd.c("ContextualStyling__enable_prefetching_roadmap_dark", false, "com.google.android.gms.maps", fuVarP, true);
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.k
    public final boolean a() {
        return ((Boolean) f18268a.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.k
    public final boolean b() {
        return ((Boolean) f18269b.a()).booleanValue();
    }
}
