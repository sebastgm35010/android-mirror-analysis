package com.google.android.libraries.navigation.internal.wf;

import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.navigation.Navigator;

/* JADX INFO: loaded from: classes4.dex */
@VisibleForTesting
public final class fe {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Navigator.NavigationSessionListener f38487a;

    public fe(Navigator.NavigationSessionListener navigationSessionListener) {
        this.f38487a = navigationSessionListener;
    }

    public final void a() {
        try {
            this.f38487a.onNewNavigationSession();
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }
}
