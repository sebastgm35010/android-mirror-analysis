package com.google.android.libraries.navigation.internal.gz;

import com.google.android.libraries.navigation.internal.ze.as;
import e6.q;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes4.dex */
final class b implements as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ q f25579a;

    public b(q qVar) {
        this.f25579a = qVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final void a(Throwable th) {
        if (th instanceof CancellationException) {
            this.f25579a.a();
        }
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final /* bridge */ /* synthetic */ void b(Object obj) {
    }
}
