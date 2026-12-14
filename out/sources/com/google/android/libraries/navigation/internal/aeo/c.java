package com.google.android.libraries.navigation.internal.aeo;

import com.google.android.libraries.navigation.internal.wu.av;
import com.google.android.libraries.navigation.internal.wu.bd;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.lx;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final av f18230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final av f18231b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final av f18232c;

    static {
        lx lxVar = lx.f40159a;
        fu fuVarP = fu.p("MAPS_API", "GMM_REALTIME_COUNTERS");
        f18230a = bd.c("BoomerangReliabilityManagement__ignore_repeated_log_attempts", false, "com.google.android.gms.maps", fuVarP, true);
        f18231b = bd.a("BoomerangReliabilityManagement__recovery_crash_count_threshold", 3L, "com.google.android.gms.maps", fuVarP, true);
        f18232c = bd.c("BoomerangReliabilityManagement__should_queue_tile_deletion_enabled", false, "com.google.android.gms.maps", fuVarP, true);
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.b
    public final long a() {
        return ((Long) f18231b.a()).longValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.b
    public final boolean b() {
        return ((Boolean) f18230a.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.b
    public final boolean c() {
        return ((Boolean) f18232c.a()).booleanValue();
    }
}
