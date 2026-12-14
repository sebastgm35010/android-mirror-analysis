package com.google.android.libraries.navigation.internal.b;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class j implements aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f20403a;

    public j(Handler handler) {
        this.f20403a = new h(handler);
    }

    @Override // com.google.android.libraries.navigation.internal.b.aa
    public final void a(t tVar, ad adVar) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.b.aa
    public final void b(t tVar, z zVar) {
        c(tVar, zVar, null);
    }

    @Override // com.google.android.libraries.navigation.internal.b.aa
    public final void c(t tVar, z zVar, Runnable runnable) {
        tVar.j();
        tVar.f("post-response");
        this.f20403a.execute(new i(tVar, zVar, runnable));
    }

    public j(Executor executor) {
        this.f20403a = executor;
    }
}
