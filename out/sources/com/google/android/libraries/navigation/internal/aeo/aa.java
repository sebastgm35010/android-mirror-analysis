package com.google.android.libraries.navigation.internal.aeo;

import com.google.android.libraries.navigation.internal.wu.av;
import com.google.android.libraries.navigation.internal.wu.bd;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.lx;

/* JADX INFO: loaded from: classes4.dex */
public final class aa implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final av f18212a;

    static {
        lx lxVar = lx.f40159a;
        f18212a = bd.c("InternalOnlyFlags__report_developer_exceptions_as_sdk_crashes_enabled", true, "com.google.android.gms.maps", fu.p("MAPS_API", "GMM_REALTIME_COUNTERS"), true);
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.z
    public final boolean a() {
        return ((Boolean) f18212a.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.z
    public final void b() {
    }
}
