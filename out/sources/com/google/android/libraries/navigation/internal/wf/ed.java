package com.google.android.libraries.navigation.internal.wf;

import com.google.android.libraries.navigation.NavigationApi;

/* JADX INFO: loaded from: classes4.dex */
final class ed {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.environment.ak f38440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ei f38441b;

    public ed(ei eiVar, com.google.android.libraries.navigation.environment.ak akVar) {
        this.f38440a = akVar;
        this.f38441b = eiVar;
    }

    public final void a(@NavigationApi.ErrorCode int i7) {
        this.f38441b.f38449a.execute(new ec(this, i7));
    }
}
