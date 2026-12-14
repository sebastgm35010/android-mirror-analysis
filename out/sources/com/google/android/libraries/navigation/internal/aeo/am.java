package com.google.android.libraries.navigation.internal.aeo;

import com.google.android.libraries.navigation.internal.wu.av;
import com.google.android.libraries.navigation.internal.wu.bd;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.lx;

/* JADX INFO: loaded from: classes4.dex */
public final class am implements al {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final av f18226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final av f18227b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final av f18228c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final av f18229d;

    static {
        lx lxVar = lx.f40159a;
        fu fuVarP = fu.p("MAPS_API", "GMM_REALTIME_COUNTERS");
        f18226a = bd.c("SliLogging__detailed_startup_time_logging_enabled", false, "com.google.android.gms.maps", fuVarP, true);
        f18227b = bd.c("SliLogging__sli_logging_add_marker_nav_safe", false, "com.google.android.gms.maps", fuVarP, true);
        f18228c = bd.c("SliLogging__sli_logging_api_expected_exception_nav_safe", false, "com.google.android.gms.maps", fuVarP, true);
        f18229d = bd.c("SliLogging__sli_logging_exp_ids_enabled_nav_safe", false, "com.google.android.gms.maps", fuVarP, true);
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.al
    public final boolean a() {
        return ((Boolean) f18226a.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.al
    public final boolean b() {
        return ((Boolean) f18227b.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.al
    public final boolean c() {
        return ((Boolean) f18228c.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.al
    public final void d() {
        ((Boolean) f18229d.a()).booleanValue();
    }
}
