package com.google.android.libraries.navigation.internal.wf;

import com.google.android.libraries.navigation.Navigator;

/* JADX INFO: loaded from: classes4.dex */
public final class fb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Navigator.ReroutingListener f38484a;

    public fb(Navigator.ReroutingListener reroutingListener) {
        this.f38484a = reroutingListener;
    }

    public final void a() {
        try {
            this.f38484a.onReroutingRequestedByOffRoute();
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }
}
