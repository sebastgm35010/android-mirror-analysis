package com.google.android.libraries.navigation.internal.gb;

import com.google.android.libraries.navigation.internal.kd.ad;
import com.google.android.libraries.navigation.internal.kd.al;

/* JADX INFO: loaded from: classes4.dex */
enum e {
    COMPLETE(0.0f),
    MODERATE(0.5f),
    BACKGROUND(1.0f),
    UI_HIDDEN(1.0f),
    RUNNING_CRITICAL(0.0f),
    RUNNING_LOW(0.5f),
    RUNNING_MODERATE(0.7f),
    THRESHOLD_REACHED(0.8f);


    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f24639i;

    static {
        ad adVar = al.f27380a;
    }

    e(float f7) {
        this.f24639i = f7;
    }
}
