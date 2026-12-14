package com.google.android.libraries.navigation.internal.uv;

import com.google.android.libraries.navigation.internal.ze.as;

/* JADX INFO: loaded from: classes4.dex */
final class a implements as {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.uu.a f37794a;

    public a(com.google.android.libraries.navigation.internal.uu.a aVar) {
        this.f37794a = aVar;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final void a(Throwable th) {
        throw new IllegalStateException(th.getMessage());
    }

    @Override // com.google.android.libraries.navigation.internal.ze.as
    public final void b(Object obj) {
        this.f37794a.a(obj);
    }
}
