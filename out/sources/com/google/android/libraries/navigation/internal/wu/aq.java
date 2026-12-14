package com.google.android.libraries.navigation.internal.wu;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
final class aq implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Runnable f38997a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.libraries.navigation.internal.ze.bl f38998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ long f38999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ TimeUnit f39000d;

    public aq(Runnable runnable, com.google.android.libraries.navigation.internal.ze.bl blVar, long j7, TimeUnit timeUnit) {
        this.f38997a = runnable;
        this.f38998b = blVar;
        this.f38999c = j7;
        this.f39000d = timeUnit;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f38997a.run();
        al.a(this.f38998b.e(this, this.f38999c, this.f39000d));
    }
}
