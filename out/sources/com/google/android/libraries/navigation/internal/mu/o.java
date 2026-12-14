package com.google.android.libraries.navigation.internal.mu;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class o extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ap f29089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ap f29090b;

    public o(ap apVar, ap apVar2) {
        super(new Object[]{apVar, apVar2});
        this.f29089a = apVar;
        this.f29090b = apVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.mu.ap
    public final float a(Context context) {
        return this.f29089a.a(context) + this.f29090b.a(context);
    }
}
