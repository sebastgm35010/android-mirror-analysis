package com.google.android.libraries.navigation.internal.aeu;

import io.grpc.internal.GrpcUtil;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class dq extends com.google.android.libraries.navigation.internal.aer.ba {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f18777a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final boolean f18778b = av.b("GRPC_EXPERIMENTAL_ENABLE_NEW_PICK_FIRST", true);

    @Override // com.google.android.libraries.navigation.internal.aer.ap
    public final com.google.android.libraries.navigation.internal.aer.az a(com.google.android.libraries.navigation.internal.aer.ar arVar) {
        return f18778b ? new dk(arVar) : new dp(arVar);
    }

    @Override // com.google.android.libraries.navigation.internal.aer.ba
    public final com.google.android.libraries.navigation.internal.aer.bs b(Map map) {
        try {
            Boolean boolA = br.a(map, "shuffleAddressList");
            return new com.google.android.libraries.navigation.internal.aer.bs(f18778b ? new dg(boolA) : new dm(boolA));
        } catch (RuntimeException e7) {
            return new com.google.android.libraries.navigation.internal.aer.bs(com.google.android.libraries.navigation.internal.aer.cl.f18433f.a(e7).b("Failed parsing configuration for ".concat(GrpcUtil.DEFAULT_LB_POLICY)));
        }
    }

    @Override // com.google.android.libraries.navigation.internal.aer.ba
    public final String c() {
        return GrpcUtil.DEFAULT_LB_POLICY;
    }

    @Override // com.google.android.libraries.navigation.internal.aer.ba
    public final void d() {
    }

    @Override // com.google.android.libraries.navigation.internal.aer.ba
    public final void e() {
    }
}
