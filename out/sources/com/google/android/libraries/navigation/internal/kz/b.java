package com.google.android.libraries.navigation.internal.kz;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.annotation.BinderThread;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.BaseGmsClient;

/* JADX INFO: loaded from: classes4.dex */
abstract class b extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Bundle f28145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ k f28146c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @BinderThread
    protected b(k kVar, @Nullable int i7, Bundle bundle) {
        super(kVar, Boolean.TRUE);
        this.f28146c = kVar;
        this.f28144a = i7;
        this.f28145b = bundle;
    }

    protected abstract void a(com.google.android.libraries.navigation.internal.ku.a aVar);

    @Override // com.google.android.libraries.navigation.internal.kz.d
    protected final void b() {
    }

    protected abstract boolean c();

    @Override // com.google.android.libraries.navigation.internal.kz.d
    protected final /* bridge */ /* synthetic */ void d() {
        if (this.f28144a != 0) {
            this.f28146c.H(1, null);
            Bundle bundle = this.f28145b;
            a(new com.google.android.libraries.navigation.internal.ku.a(this.f28144a, bundle != null ? (PendingIntent) bundle.getParcelable(BaseGmsClient.KEY_PENDING_INTENT) : null));
        } else {
            if (c()) {
                return;
            }
            this.f28146c.H(1, null);
            a(new com.google.android.libraries.navigation.internal.ku.a(8, null));
        }
    }
}
