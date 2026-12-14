package com.google.android.libraries.navigation.internal.mu;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class n extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ap f29086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ap f29087b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ap f29088d;

    public n(ap apVar, ap apVar2, ap apVar3) {
        super(new Object[]{apVar, apVar2, apVar3});
        this.f29086a = apVar;
        this.f29087b = apVar2;
        this.f29088d = apVar3;
    }

    @Override // com.google.android.libraries.navigation.internal.mu.ap
    public final float a(Context context) {
        return this.f29086a.a(context) + this.f29087b.a(context) + this.f29088d.a(context);
    }
}
