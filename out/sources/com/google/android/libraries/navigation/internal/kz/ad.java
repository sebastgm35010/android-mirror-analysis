package com.google.android.libraries.navigation.internal.kz;

import android.content.ServiceConnection;
import android.os.HandlerThread;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ad {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f28101a = 4225;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f28102b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f28103c = 9;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public static ag f28104d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    @VisibleForTesting
    public static HandlerThread f28105e;

    public final void a(String str, String str2, int i7, ServiceConnection serviceConnection, String str3, boolean z6) {
        c(new ac(str, "com.google.android.gms", f28101a, z6), serviceConnection);
    }

    protected abstract boolean b(ac acVar, ServiceConnection serviceConnection, String str);

    protected abstract void c(ac acVar, ServiceConnection serviceConnection);
}
