package com.google.android.libraries.navigation.internal.qw;

import android.os.Looper;

/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f33918a = new i(Looper.getMainLooper().getThread());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Thread f33919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f33920c = "Not on the main thread";

    private i(Thread thread) {
        this.f33919b = thread;
    }
}
