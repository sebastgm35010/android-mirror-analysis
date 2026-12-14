package com.google.android.libraries.navigation.internal.xf;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements com.google.android.libraries.navigation.internal.wz.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f39178a = false;

    static {
        new AtomicInteger();
    }

    @Override // com.google.android.libraries.navigation.internal.wz.e
    public final /* bridge */ /* synthetic */ Object a(com.google.android.libraries.navigation.internal.wz.d dVar) throws IOException {
        if (this.f39178a) {
            if (dVar.f39136b.isEmpty()) {
                return dVar.f39135a.c(dVar.f39139e);
            }
            throw new com.google.android.libraries.navigation.internal.xc.f("Short circuit would skip transforms.");
        }
        com.google.android.libraries.navigation.internal.xc.e eVar = new com.google.android.libraries.navigation.internal.xc.e(c.b(dVar));
        try {
            Closeable closeable = eVar.f39167a;
            if (!(closeable instanceof com.google.android.libraries.navigation.internal.xc.a)) {
                throw new IOException("Not convertible and fallback to pipe is disabled.");
            }
            File fileA = ((com.google.android.libraries.navigation.internal.xc.a) closeable).a();
            eVar.close();
            return fileA;
        } catch (Throwable th) {
            try {
                eVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
