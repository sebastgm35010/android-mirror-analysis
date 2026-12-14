package com.google.android.libraries.navigation.internal.aeo;

import com.google.android.libraries.navigation.internal.wu.av;
import com.google.android.libraries.navigation.internal.wu.bd;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.lx;

/* JADX INFO: loaded from: classes4.dex */
public final class i implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final av f18263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final av f18264b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final av f18265c;

    static {
        lx lxVar = lx.f40159a;
        fu fuVarP = fu.p("MAPS_API", "GMM_REALTIME_COUNTERS");
        f18263a = bd.c("ClientSignals__send_map_instance_id_in_quota_event", false, "com.google.android.gms.maps", fuVarP, true);
        f18264b = bd.c("ClientSignals__send_zwieback_cookie_in_client_log", false, "com.google.android.gms.maps", fuVarP, true);
        f18265c = bd.c("ClientSignals__use_map_instance_id_ttl", false, "com.google.android.gms.maps", fuVarP, true);
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.h
    public final boolean a() {
        return ((Boolean) f18263a.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.h
    public final boolean b() {
        return ((Boolean) f18264b.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.h
    public final boolean c() {
        return ((Boolean) f18265c.a()).booleanValue();
    }
}
