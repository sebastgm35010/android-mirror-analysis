package com.google.android.libraries.navigation.internal.xt;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension({"SMAP\nTracePropagation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TracePropagation.kt\ncom/google/apps/tiktok/tracing/TracePropagation$propagateFunction$1\n+ 2 TracePropagation.kt\ncom/google/apps/tiktok/tracing/TracePropagation\n*L\n1#1,843:1\n819#2,9:844\n*S KotlinDebug\n*F\n+ 1 TracePropagation.kt\ncom/google/apps/tiktok/tracing/TracePropagation$propagateFunction$1\n*L\n773#1:844,9\n*E\n"})
public final class ao implements com.google.android.libraries.navigation.internal.ya.aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ af f39360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.ya.aa f39361b;

    public ao(af afVar, com.google.android.libraries.navigation.internal.ya.aa aaVar) {
        this.f39360a = afVar;
        this.f39361b = aaVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ya.aa
    public final Object a(Object obj) {
        af afVar = this.f39360a;
        Intrinsics.g(afVar);
        ae aeVarA = j.a();
        af afVarE = j.e(aeVarA, afVar);
        try {
            Object objA = this.f39361b.a(obj);
            j.e(aeVarA, afVarE);
            return objA;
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
        return "propagating=[" + this.f39361b + "]";
    }
}
