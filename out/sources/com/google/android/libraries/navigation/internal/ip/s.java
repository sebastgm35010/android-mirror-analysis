package com.google.android.libraries.navigation.internal.ip;

import com.google.android.libraries.navigation.internal.io.ap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class s implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f26684a;

    public s(com.google.android.libraries.navigation.internal.aff.a aVar) {
        this.f26684a = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    public final /* bridge */ /* synthetic */ Object a() {
        Executor executorA = ((com.google.android.libraries.navigation.internal.io.ai) this.f26684a.a()).a(ap.LOCATION_FRESHNESS_WAITING_THREADPOOL);
        com.google.android.libraries.navigation.internal.ael.j.d(executorA);
        return executorA;
    }
}
