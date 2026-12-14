package com.google.android.libraries.navigation.internal.aae;

import androidx.annotation.VisibleForTesting;
import androidx.collection.LruCache;
import com.google.android.libraries.navigation.internal.b.aa;
import com.google.android.libraries.navigation.internal.b.z;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends com.google.android.libraries.navigation.internal.b.w {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Executor f6146j = new Executor() { // from class: com.google.android.libraries.navigation.internal.aae.i
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            runnable.run();
        }
    };

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final LruCache f6147k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.b.j f6148l;

    @VisibleForTesting
    public l(com.google.android.libraries.navigation.internal.b.c cVar, com.google.android.libraries.navigation.internal.b.l lVar, LruCache lruCache, aa aaVar) {
        super(cVar, lVar, new k(lruCache, aaVar));
        this.f6147k = lruCache;
        this.f6148l = new com.google.android.libraries.navigation.internal.b.j(f6146j);
    }

    @Override // com.google.android.libraries.navigation.internal.b.w
    public final com.google.android.libraries.navigation.internal.b.t a(com.google.android.libraries.navigation.internal.b.t tVar) {
        z zVar = (z) this.f6147k.get(tVar.f20421c);
        if (zVar != null) {
            this.f6148l.b(tVar, zVar);
            return tVar;
        }
        super.a(tVar);
        return tVar;
    }
}
