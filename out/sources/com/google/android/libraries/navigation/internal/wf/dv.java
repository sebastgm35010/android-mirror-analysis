package com.google.android.libraries.navigation.internal.wf;

import com.google.android.libraries.navigation.NavigationApi;

/* JADX INFO: loaded from: classes4.dex */
final class dv implements NavigationApi.OnTermsResponseListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ dy f38420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ed f38421b;

    public dv(dy dyVar, ed edVar) {
        this.f38421b = edVar;
        this.f38420a = dyVar;
    }

    @Override // com.google.android.libraries.navigation.NavigationApi.OnTermsResponseListener
    public final void onTermsResponse(boolean z6) {
        if (z6) {
            this.f38420a.b(this.f38421b);
        } else {
            this.f38421b.a(2);
        }
    }
}
