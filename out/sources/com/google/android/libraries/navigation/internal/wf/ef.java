package com.google.android.libraries.navigation.internal.wf;

import com.google.android.libraries.navigation.NavigationApi;
import com.google.android.libraries.navigation.Navigator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class ef implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ List f38445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Navigator f38446b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f38447c;

    public ef(List list, Navigator navigator, int i7) {
        this.f38445a = list;
        this.f38446b = navigator;
        this.f38447c = i7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (NavigationApi.NavigatorListener navigatorListener : this.f38445a) {
            Navigator navigator = this.f38446b;
            if (navigator != null) {
                navigatorListener.onNavigatorReady(navigator);
            } else {
                navigatorListener.onError(this.f38447c);
            }
        }
    }
}
