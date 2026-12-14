package com.google.android.libraries.navigation.internal.lw;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final class i implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f28581a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f28582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f28583c;

    public i(@NonNull Executor executor, @NonNull j jVar) {
        this.f28583c = executor;
        this.f28582b = jVar;
    }

    @Override // com.google.android.libraries.navigation.internal.lw.p
    public final void a(@NonNull o oVar) {
        if (oVar.d() || ((u) oVar).f28598d) {
            return;
        }
        synchronized (this.f28581a) {
        }
        this.f28583c.execute(new h(this, oVar));
    }
}
