package com.google.android.libraries.navigation.internal.kp;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lock f27692a = new ReentrantLock();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public static a f27693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lock f27694c = new ReentrantLock();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SharedPreferences f27695d;

    @VisibleForTesting
    public a(Context context) {
        this.f27695d = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    @Nullable
    public final String a(String str) {
        this.f27694c.lock();
        try {
            return this.f27695d.getString(str, null);
        } finally {
            this.f27694c.unlock();
        }
    }
}
