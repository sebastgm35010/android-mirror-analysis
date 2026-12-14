package com.google.android.libraries.navigation.internal.qg;

import android.graphics.Bitmap;
import com.google.android.libraries.navigation.internal.ya.ar;

/* JADX INFO: loaded from: classes4.dex */
final class p extends com.google.android.libraries.navigation.internal.kl.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.qi.k f33640a;

    public p(com.google.android.libraries.navigation.internal.qi.k kVar) {
        this.f33640a = kVar;
    }

    @Override // com.google.android.libraries.navigation.internal.kl.a
    public final void a(Bitmap bitmap) {
        synchronized (this.f33640a) {
            com.google.android.libraries.navigation.internal.qi.k kVar = this.f33640a;
            ar.q(bitmap);
            kVar.k(bitmap);
            this.f33640a.h();
        }
    }
}
