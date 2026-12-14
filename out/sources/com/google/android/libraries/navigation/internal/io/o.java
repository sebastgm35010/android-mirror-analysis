package com.google.android.libraries.navigation.internal.io;

import com.google.android.libraries.navigation.internal.ya.bx;
import com.google.android.libraries.navigation.internal.ze.as;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes4.dex */
public final class o implements as {
    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final void a(Throwable th) {
        if (th instanceof CancellationException) {
            return;
        }
        bx.c(th);
        throw new p(th);
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final void b(Object obj) {
    }
}
