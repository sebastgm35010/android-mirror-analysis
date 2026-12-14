package com.google.android.libraries.navigation.internal.xt;

import java.util.concurrent.Callable;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension({"SMAP\nTracePropagation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TracePropagation.kt\ncom/google/apps/tiktok/tracing/TracePropagation$propagateCallableHelper$1\n+ 2 TracePropagation.kt\ncom/google/apps/tiktok/tracing/TracePropagation\n*L\n1#1,843:1\n819#2,9:844\n*S KotlinDebug\n*F\n+ 1 TracePropagation.kt\ncom/google/apps/tiktok/tracing/TracePropagation$propagateCallableHelper$1\n*L\n402#1:844,9\n*E\n"})
public final class an implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ af f39358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Callable f39359b;

    public an(af afVar, Callable callable) {
        this.f39358a = afVar;
        this.f39359b = callable;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        ae aeVarA = j.a();
        af afVarE = j.e(aeVarA, this.f39358a);
        try {
            Object objCall = this.f39359b.call();
            j.e(aeVarA, afVarE);
            return objCall;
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
        return "propagating=[" + this.f39359b + "]";
    }
}
