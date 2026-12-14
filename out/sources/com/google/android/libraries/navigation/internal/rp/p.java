package com.google.android.libraries.navigation.internal.rp;

import android.app.Application;
import android.os.Vibrator;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes4.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f34703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f34704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Application f34705c;

    @VisibleForTesting
    public p(Application application) {
        this.f34705c = application;
    }

    public final boolean a() {
        Vibrator vibrator = (Vibrator) this.f34705c.getSystemService("vibrator");
        return vibrator != null && vibrator.hasVibrator();
    }
}
