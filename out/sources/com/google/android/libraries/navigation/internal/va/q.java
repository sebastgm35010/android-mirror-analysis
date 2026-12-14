package com.google.android.libraries.navigation.internal.va;

import com.google.android.libraries.navigation.internal.ze.as;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes4.dex */
final class q implements as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.uu.f f37854a;

    public q(com.google.android.libraries.navigation.internal.uu.f fVar) {
        this.f37854a = fVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final void a(Throwable th) {
        if (th instanceof TimeoutException) {
            this.f37854a.a(com.google.android.libraries.navigation.internal.uu.c.LOCATION_UNKNOWN);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final /* bridge */ /* synthetic */ void b(Object obj) {
    }
}
