package com.google.android.libraries.navigation.internal.mu;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
final class m extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ap f29084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ap f29085b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Object[] objArr, ap apVar, ap apVar2) {
        super(objArr);
        this.f29084a = apVar;
        this.f29085b = apVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.mu.ap
    public final float a(Context context) {
        return this.f29084a.a(context) - this.f29085b.a(context);
    }
}
