package com.google.android.libraries.navigation.internal.lw;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final class f implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f28576a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f28577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f28578c;

    public f(@NonNull Executor executor, @NonNull g gVar) {
        this.f28578c = executor;
        this.f28577b = gVar;
    }

    @Override // com.google.android.libraries.navigation.internal.lw.p
    public final void a(@NonNull o oVar) {
        synchronized (this.f28576a) {
        }
        this.f28578c.execute(new e(this, oVar));
    }
}
