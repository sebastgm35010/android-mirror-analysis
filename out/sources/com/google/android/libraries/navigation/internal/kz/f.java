package com.google.android.libraries.navigation.internal.kz;

import android.os.Bundle;
import android.os.IBinder;
import androidx.annotation.BinderThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes4.dex */
@VisibleForTesting
public final class f extends ap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private k f28172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f28173b;

    public f(@NonNull k kVar, int i7) {
        this.f28172a = kVar;
        this.f28173b = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.kz.aq
    @BinderThread
    public final void a(int i7, @NonNull IBinder iBinder, @Nullable Bundle bundle) {
        ba.k(this.f28172a, "onPostInitComplete can be called only once per call to getRemoteService");
        this.f28172a.w(i7, iBinder, bundle, this.f28173b);
        this.f28172a = null;
    }

    @Override // com.google.android.libraries.navigation.internal.kz.aq
    @BinderThread
    public final void b(int i7, @NonNull IBinder iBinder, @NonNull r rVar) {
        k kVar = this.f28172a;
        ba.k(kVar, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
        ba.j(rVar);
        kVar.f28195o = rVar;
        if (kVar.A()) {
            t tVar = rVar.f28225d;
            bf.a().b(tVar == null ? null : tVar.f28226a);
        }
        a(i7, iBinder, rVar.f28222a);
    }

    @Override // com.google.android.libraries.navigation.internal.kz.aq
    @BinderThread
    public final void c() {
        new Exception();
    }
}
