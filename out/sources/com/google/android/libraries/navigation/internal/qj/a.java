package com.google.android.libraries.navigation.internal.qj;

import com.google.android.libraries.navigation.internal.io.ab;
import com.google.android.libraries.navigation.internal.ze.bx;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ab f33748a;

    public a(Executor executor) {
        this.f33748a = new ab(new bx(executor), true);
    }

    public final void a(Runnable runnable) {
        this.f33748a.execute(runnable);
    }
}
