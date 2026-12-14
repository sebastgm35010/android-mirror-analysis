package com.google.android.libraries.navigation.internal.yb;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
final class ak extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Callable f39573a;

    public ak(Callable callable) {
        this.f39573a = callable;
    }

    @Override // com.google.android.libraries.navigation.internal.yb.j
    public final Object a(Object obj) throws Exception {
        return this.f39573a.call();
    }
}
