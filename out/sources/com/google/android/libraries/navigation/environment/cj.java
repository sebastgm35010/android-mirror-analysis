package com.google.android.libraries.navigation.environment;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class cj implements com.google.android.libraries.navigation.internal.ael.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f5843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f5844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f5845c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f5846d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.aff.a f5847e;

    public cj(com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.aff.a aVar2, com.google.android.libraries.navigation.internal.aff.a aVar3, com.google.android.libraries.navigation.internal.aff.a aVar4, com.google.android.libraries.navigation.internal.aff.a aVar5) {
        this.f5843a = aVar;
        this.f5844b = aVar2;
        this.f5845c = aVar3;
        this.f5846d = aVar4;
        this.f5847e = aVar5;
    }

    public static com.google.android.libraries.navigation.internal.va.a c(Context context, Executor executor, com.google.android.libraries.navigation.internal.aff.a aVar, com.google.android.libraries.navigation.internal.hi.d dVar, com.google.android.libraries.navigation.internal.vt.a aVar2) {
        return new com.google.android.libraries.navigation.internal.va.a(dVar);
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final com.google.android.libraries.navigation.internal.va.a a() {
        return c((Context) ((com.google.android.libraries.navigation.internal.ael.g) this.f5843a).f18183a, ((com.google.android.libraries.navigation.internal.mz.b) this.f5844b).a(), this.f5845c, (com.google.android.libraries.navigation.internal.hi.d) this.f5846d.a(), ((com.google.android.libraries.navigation.internal.vt.b) this.f5847e).a());
    }
}
