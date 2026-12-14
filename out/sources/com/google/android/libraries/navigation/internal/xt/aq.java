package com.google.android.libraries.navigation.internal.xt;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension({"SMAP\nTracePropagation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TracePropagation.kt\ncom/google/apps/tiktok/tracing/TracePropagation$propagateRunnableHelper$1\n+ 2 TracePropagation.kt\ncom/google/apps/tiktok/tracing/TracePropagation\n*L\n1#1,843:1\n819#2,9:844\n*S KotlinDebug\n*F\n+ 1 TracePropagation.kt\ncom/google/apps/tiktok/tracing/TracePropagation$propagateRunnableHelper$1\n*L\n350#1:844,9\n*E\n"})
public final class aq implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Ref.ObjectRef f39364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ af f39365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ Runnable f39366c;

    public aq(Ref.ObjectRef objectRef, af afVar, Runnable runnable) {
        this.f39364a = objectRef;
        this.f39365b = afVar;
        this.f39366c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (((aw) this.f39364a.f49119b) != null) {
            throw null;
        }
        af afVar = this.f39365b;
        Intrinsics.h(afVar, "null cannot be cast to non-null type com.google.apps.tiktok.tracing.Trace");
        Runnable runnable = this.f39366c;
        ae aeVarA = j.a();
        af afVarE = j.e(aeVarA, afVar);
        try {
            runnable.run();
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

    public final String toString() {
        return "propagating=[" + this.f39366c + "]";
    }
}
