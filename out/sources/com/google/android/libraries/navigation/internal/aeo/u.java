package com.google.android.libraries.navigation.internal.aeo;

import com.google.android.libraries.navigation.internal.wu.av;
import com.google.android.libraries.navigation.internal.wu.bd;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.lx;

/* JADX INFO: loaded from: classes4.dex */
public final class u implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final av f18280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final av f18281b;

    static {
        lx lxVar = lx.f40159a;
        fu fuVarP = fu.p("MAPS_API", "GMM_REALTIME_COUNTERS");
        f18280a = bd.c("DataDrivenStyling__datasets_enabled", true, "com.google.android.gms.maps", fuVarP, true);
        f18281b = bd.c("DataDrivenStyling__maps_api_pipe_enabled", true, "com.google.android.gms.maps", fuVarP, true);
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.t
    public final boolean a() {
        return ((Boolean) f18280a.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.t
    public final boolean b() {
        return ((Boolean) f18281b.a()).booleanValue();
    }
}
