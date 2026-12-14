package com.google.android.libraries.navigation.internal.aeo;

import com.google.android.libraries.navigation.internal.wu.av;
import com.google.android.libraries.navigation.internal.wu.bd;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.lx;

/* JADX INFO: loaded from: classes4.dex */
public final class x implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final av f18284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final av f18285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final av f18286c;

    static {
        lx lxVar = lx.f40159a;
        fu fuVarP = fu.p("MAPS_API", "GMM_REALTIME_COUNTERS");
        f18284a = bd.b("DeveloperOverrides__quota_status", "", "com.google.android.gms.maps", fuVarP, true);
        f18285b = bd.c("DeveloperOverrides__show_renderer_label", false, "com.google.android.gms.maps", fuVarP, true);
        f18286c = bd.c("DeveloperOverrides__show_renderer_version", false, "com.google.android.gms.maps", fuVarP, true);
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.w
    public final String a() {
        return (String) f18284a.a();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.w
    public final boolean b() {
        return ((Boolean) f18285b.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.w
    public final boolean c() {
        return ((Boolean) f18286c.a()).booleanValue();
    }
}
