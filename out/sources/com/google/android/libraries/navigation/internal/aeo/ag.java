package com.google.android.libraries.navigation.internal.aeo;

import com.google.android.libraries.navigation.internal.wu.av;
import com.google.android.libraries.navigation.internal.wu.bd;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.lx;

/* JADX INFO: loaded from: classes4.dex */
public final class ag implements af {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final av f18220a;

    static {
        lx lxVar = lx.f40159a;
        f18220a = bd.c("MarkerAccessibility__content_description_enabled", true, "com.google.android.gms.maps", fu.p("MAPS_API", "GMM_REALTIME_COUNTERS"), true);
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.af
    public final boolean a() {
        return ((Boolean) f18220a.a()).booleanValue();
    }
}
