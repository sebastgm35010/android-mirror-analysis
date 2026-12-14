package com.google.android.libraries.navigation.internal.dh;

import com.mapbox.common.location.LiveTrackingClientSettings;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends com.google.android.libraries.navigation.internal.kh.c implements com.google.android.libraries.navigation.internal.it.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f22580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f22581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f22582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f22583d;

    public h(long j7, double d7, double d8, float f7) {
        this.f22580a = j7;
        this.f22581b = d7;
        this.f22582c = d8;
        this.f22583d = f7;
    }

    @Override // com.google.android.libraries.navigation.internal.kh.c
    public final com.google.android.libraries.navigation.internal.kh.f c() {
        return new com.google.android.libraries.navigation.internal.kh.f("network_location").g("time", this.f22580a).a(com.umeng.analytics.pro.f.C, this.f22581b).a(com.umeng.analytics.pro.f.D, this.f22582c).c(LiveTrackingClientSettings.ACCURACY, this.f22583d);
    }
}
