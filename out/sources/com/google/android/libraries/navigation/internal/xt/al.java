package com.google.android.libraries.navigation.internal.xt;

import com.google.android.libraries.navigation.internal.ze.bh;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension({"SMAP\nTracePropagation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TracePropagation.kt\ncom/google/apps/tiktok/tracing/TracePropagation$propagateAsyncCallable$1\n+ 2 TracePropagation.kt\ncom/google/apps/tiktok/tracing/TracePropagation\n*L\n1#1,843:1\n819#2,9:844\n*S KotlinDebug\n*F\n+ 1 TracePropagation.kt\ncom/google/apps/tiktok/tracing/TracePropagation$propagateAsyncCallable$1\n*L\n762#1:844,9\n*E\n"})
public final class al implements com.google.android.libraries.navigation.internal.ze.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ af f39354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.ze.s f39355b;

    public al(af afVar, com.google.android.libraries.navigation.internal.ze.s sVar) {
        this.f39354a = afVar;
        this.f39355b = sVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.s
    public final bh a() {
        af afVar = this.f39354a;
        Intrinsics.g(afVar);
        ae aeVarA = j.a();
        af afVarE = j.e(aeVarA, afVar);
        try {
            bh bhVarA = this.f39355b.a();
            j.e(aeVarA, afVarE);
            Intrinsics.i(bhVarA, "wrapInTrace(...)");
            return bhVarA;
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

    public final String toString() {
        return "propagating=[" + this.f39355b + "]";
    }
}
