package com.google.android.libraries.navigation.environment;

import com.google.android.libraries.navigation.internal.yc.ez;
import com.google.android.libraries.navigation.internal.yc.lw;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    com.google.android.libraries.navigation.internal.aej.a f5832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final al f5833b;

    public c(al alVar) {
        this.f5833b = alVar;
        this.f5832a = new com.google.android.libraries.navigation.internal.aej.a(lw.f40155b, ez.k("com.google.android.libraries.geo.navcore.service.logging.ActivityRecognitionForLoggingBroadcastReceiver", ((l) alVar).af));
    }

    public final com.google.android.libraries.navigation.internal.iw.e a(Class cls) {
        return (com.google.android.libraries.navigation.internal.iw.e) cls.cast(this.f5833b);
    }
}
