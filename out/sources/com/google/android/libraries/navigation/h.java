package com.google.android.libraries.navigation;

import android.content.Intent;

/* JADX INFO: loaded from: classes4.dex */
final class h implements NavigationApi.NavigatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Intent f6013a;

    public h(Intent intent) {
        this.f6013a = intent;
    }

    @Override // com.google.android.libraries.navigation.NavigationApi.NavigatorListener
    public final void onError(@NavigationApi.ErrorCode int i7) {
    }

    @Override // com.google.android.libraries.navigation.NavigationApi.NavigatorListener
    public final void onNavigatorReady(Navigator navigator) {
        navigator.a(this.f6013a);
    }
}
