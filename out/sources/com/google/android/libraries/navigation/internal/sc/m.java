package com.google.android.libraries.navigation.internal.sc;

import com.google.android.libraries.navigation.internal.ze.as;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes4.dex */
final class m implements as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ n f35236a;

    public m(n nVar) {
        this.f35236a = nVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final void a(Throwable th) {
        com.google.android.libraries.navigation.internal.gs.b bVar;
        com.google.android.libraries.navigation.internal.gs.b bVar2;
        if ((th instanceof CancellationException) || (th instanceof InterruptedException)) {
            n nVar = this.f35236a;
            synchronized (nVar) {
                bVar = nVar.f35245g;
                bVar2 = nVar.f35246h;
            }
            if (bVar != null) {
                bVar.a();
            }
            if (bVar2 != null) {
                bVar2.a();
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final /* bridge */ /* synthetic */ void b(Object obj) {
    }
}
