package com.google.android.libraries.navigation.internal.nh;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.google.android.libraries.navigation.internal.ze.as;

/* JADX INFO: loaded from: classes4.dex */
final class z implements as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ CallbackToFutureAdapter.Completer f29314a;

    public z(CallbackToFutureAdapter.Completer completer) {
        this.f29314a = completer;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final void a(Throwable th) {
        this.f29314a.setException(th);
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        this.f29314a.set(null);
    }
}
