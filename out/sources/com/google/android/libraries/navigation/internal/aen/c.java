package com.google.android.libraries.navigation.internal.aen;

import com.google.android.libraries.navigation.internal.wu.av;
import com.google.android.libraries.navigation.internal.wu.bd;
import com.google.android.libraries.navigation.internal.yc.lx;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final av f18205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final av f18206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final av f18207c;

    static {
        lx lxVar = lx.f40159a;
        f18205a = bd.c("CollectionBasisVerifierFeatures__enable_cbv_v2", false, "com.google.android.libraries.consentverifier", lxVar, true);
        f18206b = bd.c("CollectionBasisVerifierFeatures__enable_google_signature_check", false, "com.google.android.libraries.consentverifier", lxVar, true);
        f18207c = bd.c("CollectionBasisVerifierFeatures__enable_using_log_verifier_result", false, "com.google.android.libraries.consentverifier", lxVar, true);
    }

    @Override // com.google.android.libraries.navigation.internal.aen.b
    public final boolean a() {
        return ((Boolean) f18205a.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aen.b
    public final boolean b() {
        return ((Boolean) f18206b.a()).booleanValue();
    }

    @Override // com.google.android.libraries.navigation.internal.aen.b
    public final boolean c() {
        return ((Boolean) f18207c.a()).booleanValue();
    }
}
