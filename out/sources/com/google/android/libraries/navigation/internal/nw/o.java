package com.google.android.libraries.navigation.internal.nw;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes4.dex */
final class o extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ q f29679a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Bitmap f29680c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(q qVar, Bitmap bitmap) {
        super(qVar, qVar.f29685a.c(bitmap));
        this.f29679a = qVar;
        this.f29680c = bitmap;
    }

    @Override // com.google.android.libraries.navigation.internal.nw.p
    protected final void c() {
        if (this.f29680c.isMutable()) {
            return;
        }
        synchronized (this.f29679a) {
            this.f29679a.f29686b.remove(this.f29680c);
        }
    }
}
