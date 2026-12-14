package com.google.android.libraries.navigation.internal.wf;

import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.navigation.Navigator;

/* JADX INFO: loaded from: classes4.dex */
@VisibleForTesting
public final class ff {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Navigator.TrafficUpdatedListener f38488a;

    public ff(Navigator.TrafficUpdatedListener trafficUpdatedListener) {
        this.f38488a = trafficUpdatedListener;
    }

    public final void a() {
        try {
            this.f38488a.onTrafficUpdated();
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }
}
