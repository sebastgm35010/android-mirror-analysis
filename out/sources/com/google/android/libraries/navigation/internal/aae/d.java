package com.google.android.libraries.navigation.internal.aae;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import androidx.annotation.Nullable;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f6131d = "d";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f6132e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Executor f6133f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final String f6135h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final String f6136i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public IInterface f6138k;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Queue f6134g = new ArrayDeque();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ServiceConnection f6137j = new a(this);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f6139l = 1;

    public d(Context context, Executor executor) {
        com.google.android.libraries.navigation.internal.aad.s.k(context, "processContext");
        this.f6132e = context;
        this.f6135h = "com.google.android.gms";
        this.f6136i = "com.google.android.gms.maps.auth.ApiTokenService";
        com.google.android.libraries.navigation.internal.aad.s.k(executor, "executor");
        this.f6133f = executor;
    }

    protected abstract IInterface a(IBinder iBinder);

    public final void d() {
        synchronized (this.f6137j) {
            try {
                if (this.f6139l != 3) {
                    com.google.android.libraries.navigation.internal.aad.p.f(f6131d, 6);
                } else {
                    this.f6139l = 1;
                    this.f6132e.unbindService(this.f6137j);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
