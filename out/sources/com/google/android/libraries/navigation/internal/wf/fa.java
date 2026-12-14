package com.google.android.libraries.navigation.internal.wf;

import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.navigation.Navigator;

/* JADX INFO: loaded from: classes4.dex */
@VisibleForTesting
public final class fa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Navigator.RemainingTimeOrDistanceChangedListener f38483a;

    public fa(Navigator.RemainingTimeOrDistanceChangedListener remainingTimeOrDistanceChangedListener) {
        this.f38483a = remainingTimeOrDistanceChangedListener;
    }

    public final void a() {
        try {
            this.f38483a.onRemainingTimeOrDistanceChanged();
        } catch (Error | RuntimeException e7) {
            com.google.android.libraries.navigation.environment.b.c(e7);
            throw e7;
        }
    }
}
