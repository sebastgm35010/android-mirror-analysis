package com.google.android.libraries.navigation.internal.ip;

import com.google.android.libraries.navigation.internal.io.ap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class n implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26679a;

    public n(com.google.android.libraries.navigation.internal.aff.a aVar) {
        this.f26679a = aVar;
    }

    public static Executor c(com.google.android.libraries.navigation.internal.io.ai aiVar) {
        Executor executorA = aiVar.a(ap.GMM_PICKER);
        com.google.android.libraries.navigation.internal.ael.j.d(executorA);
        return executorA;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Executor a() {
        return c((com.google.android.libraries.navigation.internal.io.ai) this.f26679a.a());
    }
}
