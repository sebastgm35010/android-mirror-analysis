package com.google.android.libraries.navigation.internal.hb;

import com.google.android.libraries.navigation.internal.ze.as;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes4.dex */
final class j implements as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ e6.q f25680a;

    public j(e6.q qVar) {
        this.f25680a = qVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final void a(Throwable th) {
        if (th instanceof CancellationException) {
            this.f25680a.a();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final /* bridge */ /* synthetic */ void b(Object obj) {
    }
}
