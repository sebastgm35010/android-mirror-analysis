package com.google.android.libraries.navigation.internal.lc;

import android.content.Context;
import android.content.ServiceConnection;
import androidx.annotation.VisibleForTesting;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f28257a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile a f28258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @VisibleForTesting
    public final ConcurrentHashMap f28259c = new ConcurrentHashMap();

    private static void b(Context context, ServiceConnection serviceConnection) {
        try {
            context.unbindService(serviceConnection);
        } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused) {
        }
    }

    public final void a(Context context, ServiceConnection serviceConnection) {
        b(context, serviceConnection);
    }
}
