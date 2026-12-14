package com.google.android.libraries.navigation.internal.gc;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final class f extends e6.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ e f24732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.aff.a f24733b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Executor executor, e eVar, com.google.android.libraries.navigation.internal.aff.a aVar) {
        super(executor);
        this.f24732a = eVar;
        this.f24733b = aVar;
    }

    public final void onRttObservation(int i7, long j7, int i8) {
        this.f24732a.f(((e6.b) this.f24733b.a()).d());
    }
}
