package com.google.android.libraries.navigation.internal.aeo;

import com.google.android.libraries.navigation.internal.wu.av;
import com.google.android.libraries.navigation.internal.wu.bd;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.lx;

/* JADX INFO: loaded from: classes4.dex */
public final class o implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final av f18272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final av f18273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final av f18274c;

    static {
        lx lxVar = lx.f40159a;
        fu fuVarP = fu.p("MAPS_API", "GMM_REALTIME_COUNTERS");
        f18272a = bd.c("CoreMaps__enable_agmm_area_style_texture_shader", false, "com.google.android.gms.maps", fuVarP, true);
        f18273b = bd.c("CoreMaps__enable_mapcore_init_v3", false, "com.google.android.gms.maps", fuVarP, true);
        f18274c = bd.c("CoreMaps__use_v3_for_supplying_view_and_powering_lifecycle", false, "com.google.android.gms.maps", fuVarP, true);
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.n
    public final boolean a() {
        return ((Boolean) f18273b.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.n
    public final boolean b() {
        return ((Boolean) f18274c.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.n
    public final void c() {
        ((Boolean) f18272a.a()).booleanValue();
    }
}
