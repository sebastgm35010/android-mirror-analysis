package com.google.android.libraries.navigation.internal.xt;

import com.google.android.libraries.navigation.internal.ze.bh;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension({"SMAP\nTracePropagation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TracePropagation.kt\ncom/google/apps/tiktok/tracing/TracePropagation$propagateAsyncFunction$1\n+ 2 TracePropagation.kt\ncom/google/apps/tiktok/tracing/TracePropagation\n*L\n1#1,843:1\n819#2,9:844\n*S KotlinDebug\n*F\n+ 1 TracePropagation.kt\ncom/google/apps/tiktok/tracing/TracePropagation$propagateAsyncFunction$1\n*L\n785#1:844,9\n*E\n"})
public final class am implements com.google.android.libraries.navigation.internal.ze.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ af f39356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.ze.t f39357b;

    public am(af afVar, com.google.android.libraries.navigation.internal.ze.t tVar) {
        this.f39356a = afVar;
        this.f39357b = tVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.t
    public final bh a(Object obj) {
        af afVar = this.f39356a;
        Intrinsics.g(afVar);
        ae aeVarA = j.a();
        af afVarE = j.e(aeVarA, afVar);
        try {
            bh bhVarA = this.f39357b.a(obj);
            if (bhVarA == null) {
                throw new IllegalStateException("AsyncFunction should return a ListenableFuture instead of null.");
            }
            j.e(aeVarA, afVarE);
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
        return "propagating=[" + this.f39357b + "]";
    }
}
