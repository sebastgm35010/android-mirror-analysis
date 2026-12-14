package com.google.android.libraries.navigation.internal.io;

import com.google.android.libraries.navigation.internal.ze.as;
import com.google.android.libraries.navigation.internal.ze.bh;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class n {

    class a implements as {
        @Override // com.google.android.libraries.navigation.internal.ze.as
        public void a(Throwable th) {
            if (th instanceof CancellationException) {
                return;
            }
            th.getMessage();
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 703)).p("Future resolved as failure");
        }

        @Override // com.google.android.libraries.navigation.internal.ze.as
        public void b(Object obj) {
        }
    }

    public static void a(bh bhVar, Executor executor) {
        com.google.android.libraries.navigation.internal.xw.c.c(bhVar, new a(), executor);
    }
}
