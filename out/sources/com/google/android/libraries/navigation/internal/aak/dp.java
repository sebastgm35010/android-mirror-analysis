package com.google.android.libraries.navigation.internal.aak;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes4.dex */
public final class dp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Bitmap f7517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.lq.ch f7518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ dq f7519c;

    public dp(dq dqVar, Bitmap bitmap, com.google.android.libraries.navigation.internal.lq.ch chVar) {
        this.f7517a = bitmap;
        this.f7518b = chVar;
        this.f7519c = dqVar;
    }

    public final void a(final Bitmap bitmap) {
        this.f7519c.f6208b.execute(new Runnable() { // from class: com.google.android.libraries.navigation.internal.aak.do
            @Override // java.lang.Runnable
            public final void run() {
                dp dpVar = this.f7515a;
                dq dqVar = dpVar.f7519c;
                Bitmap bitmap2 = bitmap;
                dqVar.a(bitmap2);
                com.google.android.libraries.navigation.internal.aaf.a.b(dpVar.f7518b, bitmap2);
            }
        });
    }

    public final Bitmap b() {
        return this.f7517a;
    }
}
