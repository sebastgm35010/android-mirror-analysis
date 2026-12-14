package com.google.android.libraries.navigation.internal.wf;

import com.google.android.libraries.navigation.ListenableResultFuture;

/* JADX INFO: loaded from: classes4.dex */
final class l implements com.google.android.libraries.navigation.internal.uu.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ListenableResultFuture.OnResultListener f38625a;

    public l(ListenableResultFuture.OnResultListener onResultListener) {
        this.f38625a = onResultListener;
    }

    @Override // com.google.android.libraries.navigation.internal.uu.a
    public final void a(Object obj) {
        this.f38625a.onResult(obj);
    }
}
