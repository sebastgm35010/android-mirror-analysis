package com.google.android.libraries.navigation.internal.wf;

import com.google.android.libraries.navigation.ListenableResultFuture;

/* JADX INFO: loaded from: classes4.dex */
final class fz implements com.google.android.libraries.navigation.internal.uu.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ListenableResultFuture.OnResultListener f38545a;

    public fz(ListenableResultFuture.OnResultListener onResultListener) {
        this.f38545a = onResultListener;
    }

    @Override // com.google.android.libraries.navigation.internal.uu.a
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        this.f38545a.onResult(ga.a((com.google.android.libraries.navigation.internal.uu.c) obj));
    }
}
