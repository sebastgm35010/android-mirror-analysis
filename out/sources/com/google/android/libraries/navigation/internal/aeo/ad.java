package com.google.android.libraries.navigation.internal.aeo;

import com.google.android.libraries.navigation.internal.wu.av;
import com.google.android.libraries.navigation.internal.wu.bd;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.lx;

/* JADX INFO: loaded from: classes4.dex */
public final class ad implements ac {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final av f18215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final av f18216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final av f18217c;

    static {
        lx lxVar = lx.f40159a;
        fu fuVarP = fu.p("MAPS_API", "GMM_REALTIME_COUNTERS");
        f18215a = bd.c("MapCapabilitiesGating__cloud_styling_conform_to_tier_enabled", true, "com.google.android.gms.maps", fuVarP, true);
        f18216b = bd.c("MapCapabilitiesGating__map_tier_detection_enabled", false, "com.google.android.gms.maps", fuVarP, true);
        f18217c = bd.c("MapCapabilitiesGating__metadata_logging_enabled", true, "com.google.android.gms.maps", fuVarP, true);
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.ac
    public final boolean a() {
        return ((Boolean) f18215a.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.ac
    public final boolean b() {
        return ((Boolean) f18216b.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.ac
    public final boolean c() {
        return ((Boolean) f18217c.a()).booleanValue();
    }
}
