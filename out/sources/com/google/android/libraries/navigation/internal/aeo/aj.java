package com.google.android.libraries.navigation.internal.aeo;

import com.google.android.libraries.navigation.internal.wu.av;
import com.google.android.libraries.navigation.internal.wu.bd;
import com.google.android.libraries.navigation.internal.yc.fu;
import com.google.android.libraries.navigation.internal.yc.lx;

/* JADX INFO: loaded from: classes4.dex */
public final class aj implements ai {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final av f18223a;

    static {
        lx lxVar = lx.f40159a;
        f18223a = bd.b("NetworkSettings__gmm_server_address", "https://clients4.google.com/glm/mmap", "com.google.android.gms.maps", fu.p("MAPS_API", "GMM_REALTIME_COUNTERS"), true);
    }

    @Override // com.google.android.libraries.navigation.internal.aeo.ai
    public final String a() {
        return (String) f18223a.a();
    }
}
