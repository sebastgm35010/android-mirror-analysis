package com.google.android.libraries.navigation.internal.dg;

import com.google.android.apps.gmm.location.navigation.bs;
import com.google.android.libraries.navigation.internal.yu.dg;

/* JADX INFO: loaded from: classes4.dex */
final class d implements bs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.mb.b f22557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.jt.a f22558b;

    public d(com.google.android.libraries.navigation.internal.jt.a aVar, com.google.android.libraries.navigation.internal.mb.b bVar) {
        this.f22558b = aVar;
        this.f22557a = bVar;
    }

    @Override // com.google.android.apps.gmm.location.navigation.bs
    public final void a(dg dgVar) {
        this.f22558b.a(new c(this.f22557a, dgVar));
    }
}
