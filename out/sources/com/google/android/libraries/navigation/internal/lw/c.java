package com.google.android.libraries.navigation.internal.lw;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final class c implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f28571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u f28572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f28573c;

    public c(@NonNull Executor executor, @NonNull a aVar, @NonNull u uVar) {
        this.f28573c = executor;
        this.f28571a = aVar;
        this.f28572b = uVar;
    }

    @Override // com.google.android.libraries.navigation.internal.lw.p
    public final void a(@NonNull o oVar) {
        this.f28573c.execute(new b(this, oVar));
    }
}
