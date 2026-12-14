package com.google.android.libraries.navigation.internal.aak;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.ace.jn;

/* JADX INFO: loaded from: classes4.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final com.google.android.libraries.navigation.internal.nu.y f7637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final com.google.android.libraries.navigation.internal.aad.z f7638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.libraries.navigation.internal.nu.g f7639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final com.google.android.libraries.navigation.internal.ow.bg f7640d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ow.bf f7641e;

    public v(@NonNull com.google.android.libraries.navigation.internal.nu.y yVar) {
        com.google.android.libraries.navigation.internal.aad.z zVar = com.google.android.libraries.navigation.internal.aad.z.f6127a;
        com.google.android.libraries.navigation.internal.aad.s.k(yVar, "phoenixGoogleMap");
        this.f7637a = yVar;
        com.google.android.libraries.navigation.internal.aad.s.k(zVar, "uiThreadChecker");
        this.f7638b = zVar;
        com.google.android.libraries.navigation.internal.ow.bg bgVarN = yVar.n();
        this.f7640d = bgVarN;
        this.f7641e = bgVarN.e();
    }

    public final void a() {
        this.f7638b.a();
        this.f7639c = null;
        this.f7641e.c(null);
        this.f7640d.d(null);
    }

    public final void b(@NonNull com.google.android.libraries.navigation.internal.ace.ao aoVar, @NonNull jn jnVar, @Nullable com.google.android.libraries.navigation.internal.nu.ap apVar) {
        d(aoVar, jnVar, apVar, 1.0f, null);
    }

    public final void c(@NonNull com.google.android.libraries.navigation.internal.ace.ao aoVar, @NonNull jn jnVar, @Nullable com.google.android.libraries.navigation.internal.nu.ap apVar, float f7) {
        d(aoVar, jnVar, apVar, f7, null);
    }

    public final void d(@NonNull com.google.android.libraries.navigation.internal.ace.ao aoVar, @NonNull jn jnVar, @Nullable com.google.android.libraries.navigation.internal.nu.ap apVar, float f7, @Nullable Runnable runnable) {
        com.google.android.libraries.navigation.internal.aeo.d.q();
        this.f7638b.a();
        com.google.android.libraries.navigation.internal.aad.s.k(aoVar, "areaRenderOp");
        com.google.android.libraries.navigation.internal.aad.s.k(jnVar, "worldBasedVertexEncoding");
        com.google.android.libraries.navigation.internal.nu.k kVarA = this.f7637a.a().a(aoVar, jnVar);
        kVarA.a(f7);
        if (apVar != null) {
            kVarA.o(apVar);
        }
        this.f7639c = kVarA;
        this.f7641e.c(kVarA);
        this.f7640d.d(runnable);
    }

    public final void e(@Nullable com.google.android.libraries.navigation.internal.nu.ap apVar) {
        this.f7638b.a();
        com.google.android.libraries.navigation.internal.nu.g gVar = this.f7639c;
        if (gVar == null) {
            return;
        }
        if (apVar != null) {
            gVar.o(apVar);
        } else {
            gVar.k();
        }
    }
}
