package com.google.android.libraries.navigation.internal.aer;

/* JADX INFO: loaded from: classes4.dex */
public final class ad {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f18313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ae f18314b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public al f18315c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Long f18316d;

    public final af a() {
        com.google.android.libraries.navigation.internal.ya.ar.r(this.f18313a, "description");
        com.google.android.libraries.navigation.internal.ya.ar.r(this.f18314b, "severity");
        com.google.android.libraries.navigation.internal.ya.ar.r(this.f18316d, "timestampNanos");
        com.google.android.libraries.navigation.internal.ya.ar.l(true, "at least one of channelRef and subchannelRef must be null");
        return new af(this.f18313a, this.f18314b, this.f18316d.longValue(), this.f18315c);
    }

    public final void b(long j7) {
        this.f18316d = Long.valueOf(j7);
    }
}
