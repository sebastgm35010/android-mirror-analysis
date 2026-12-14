package com.google.android.libraries.navigation.internal.xt;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension({"SMAP\nTracePropagation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TracePropagation.kt\ncom/google/apps/tiktok/tracing/TracePropagation$propagateFutureCallback$1\n+ 2 TracePropagation.kt\ncom/google/apps/tiktok/tracing/TracePropagation\n*L\n1#1,843:1\n819#2,9:844\n819#2,9:853\n*S KotlinDebug\n*F\n+ 1 TracePropagation.kt\ncom/google/apps/tiktok/tracing/TracePropagation$propagateFutureCallback$1\n*L\n379#1:844,9\n383#1:853,9\n*E\n"})
public final class ap implements com.google.android.libraries.navigation.internal.ze.as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ af f39362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.ze.as f39363b;

    public ap(af afVar, com.google.android.libraries.navigation.internal.ze.as asVar) {
        this.f39362a = afVar;
        this.f39363b = asVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final void a(Throwable t6) {
        Intrinsics.j(t6, "t");
        af afVar = this.f39362a;
        Intrinsics.g(afVar);
        ae aeVarA = j.a();
        af afVarE = j.e(aeVarA, afVar);
        try {
            this.f39363b.a(t6);
            Unit unit = Unit.f48771a;
            j.e(aeVarA, afVarE);
        } catch (Throwable th) {
            try {
                f.a(th);
                throw th;
            } catch (Throwable th2) {
                j.e(aeVarA, afVarE);
                throw th2;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final void b(Object obj) {
        af afVar = this.f39362a;
        Intrinsics.g(afVar);
        ae aeVarA = j.a();
        af afVarE = j.e(aeVarA, afVar);
        try {
            this.f39363b.b(obj);
            Unit unit = Unit.f48771a;
            j.e(aeVarA, afVarE);
        } catch (Throwable th) {
            try {
                f.a(th);
                throw th;
            } catch (Throwable th2) {
                j.e(aeVarA, afVarE);
                throw th2;
            }
        }
    }
}
