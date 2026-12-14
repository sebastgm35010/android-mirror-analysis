package com.google.android.libraries.navigation.internal.ze;

import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
final class bo extends aq implements bj {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ScheduledFuture f42333b;

    public bo(bh bhVar, ScheduledFuture scheduledFuture) {
        super(bhVar);
        this.f42333b = scheduledFuture;
    }

    @Override // com.google.android.libraries.navigation.internal.ze.ap, java.util.concurrent.Future
    public final boolean cancel(boolean z6) {
        boolean zCancel = super.cancel(z6);
        if (zCancel) {
            this.f42333b.cancel(z6);
        }
        return zCancel;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Delayed delayed) {
        return this.f42333b.compareTo(delayed);
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.f42333b.getDelay(timeUnit);
    }
}
