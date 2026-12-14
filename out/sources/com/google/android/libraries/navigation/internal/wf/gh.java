package com.google.android.libraries.navigation.internal.wf;

import com.google.android.libraries.navigation.NavigationApi;

/* JADX INFO: loaded from: classes4.dex */
final class gh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.gf.a f38589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ NavigationApi.OnTermsResponseListener f38590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ gi f38591c;

    public gh(gi giVar, com.google.android.libraries.navigation.internal.gf.a aVar, NavigationApi.OnTermsResponseListener onTermsResponseListener) {
        this.f38589a = aVar;
        this.f38590b = onTermsResponseListener;
        this.f38591c = giVar;
    }

    public final void a(boolean z6) {
        if (z6) {
            com.google.android.libraries.navigation.internal.wg.f fVar = (com.google.android.libraries.navigation.internal.wg.f) this.f38589a;
            com.google.android.libraries.navigation.internal.wg.f.b(fVar.f38655b.c(true != fVar.e() ? 1 : 2));
            fVar.f38658e.set(true);
            fVar.f38657d.d(null);
        }
        NavigationApi.OnTermsResponseListener onTermsResponseListener = this.f38590b;
        if (onTermsResponseListener != null) {
            onTermsResponseListener.onTermsResponse(z6);
        }
        this.f38591c.f38593a.clear();
    }
}
