package com.google.android.libraries.navigation.internal.wf;

import com.google.android.libraries.navigation.NavigationApi;
import com.google.android.libraries.navigation.Navigator;

/* JADX INFO: loaded from: classes4.dex */
final class eb implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ NavigationApi.NavigatorListener f38436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Navigator f38437b;

    public eb(NavigationApi.NavigatorListener navigatorListener, Navigator navigator) {
        this.f38436a = navigatorListener;
        this.f38437b = navigator;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f38436a.onNavigatorReady(this.f38437b);
    }
}
