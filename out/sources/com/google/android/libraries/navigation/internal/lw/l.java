package com.google.android.libraries.navigation.internal.lw;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final class l implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f28586a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f28587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f28588c;

    public l(@NonNull Executor executor, @NonNull m mVar) {
        this.f28588c = executor;
        this.f28587b = mVar;
    }

    @Override // com.google.android.libraries.navigation.internal.lw.p
    public final void a(@NonNull o oVar) {
        if (oVar.d()) {
            synchronized (this.f28586a) {
            }
            this.f28588c.execute(new k(this, oVar));
        }
    }
}
