package com.google.android.libraries.navigation.internal.sc;

import com.google.android.libraries.navigation.internal.ze.as;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes4.dex */
final class t implements as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.gs.b f35289a;

    public t(com.google.android.libraries.navigation.internal.gs.b bVar) {
        this.f35289a = bVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final void a(Throwable th) {
        if ((th instanceof CancellationException) || (th instanceof InterruptedException)) {
            this.f35289a.a();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final /* bridge */ /* synthetic */ void b(Object obj) {
    }
}
