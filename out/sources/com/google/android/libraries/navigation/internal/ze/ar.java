package com.google.android.libraries.navigation.internal.ze;

import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ar extends ap implements bh {
    protected ar() {
    }

    @Override // com.google.android.libraries.navigation.internal.ze.ap
    protected /* bridge */ /* synthetic */ Future d() {
        throw null;
    }

    protected abstract bh e();

    @Override // com.google.android.libraries.navigation.internal.ze.bh
    public final void l(Runnable runnable, Executor executor) {
        e().l(runnable, executor);
    }
}
