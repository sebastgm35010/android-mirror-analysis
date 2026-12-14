package com.google.android.libraries.navigation.internal.wf;

import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.navigation.Navigator;

/* JADX INFO: loaded from: classes4.dex */
@VisibleForTesting
public final class fc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Navigator.RouteChangedListener f38485a;

    public fc(Navigator.RouteChangedListener routeChangedListener) {
        this.f38485a = routeChangedListener;
    }

    public final void a() {
        try {
            this.f38485a.onRouteChanged();
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }
}
