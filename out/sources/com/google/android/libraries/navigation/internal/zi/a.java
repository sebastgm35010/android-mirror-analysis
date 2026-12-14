package com.google.android.libraries.navigation.internal.zi;

import android.content.Context;
import com.google.common.primitives.SignedBytes;
import com.google.common.primitives.UnsignedBytes;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f42430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f42431b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f42432c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f42433d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public l f42434e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte f42435f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f42436g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f42437h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f42438i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f42439j;

    @Override // com.google.android.libraries.navigation.internal.zi.j
    public final k a() {
        if (this.f42435f == -1) {
            return new b(this.f42430a, this.f42431b, this.f42432c, this.f42436g, this.f42437h, this.f42438i, this.f42433d, this.f42434e, this.f42439j);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.f42435f & 1) == 0) {
            sb.append(" enableQuic");
        }
        if ((this.f42435f & 2) == 0) {
            sb.append(" enableBrotli");
        }
        if ((this.f42435f & 4) == 0) {
            sb.append(" enableCertificateCache");
        }
        if ((this.f42435f & 8) == 0) {
            sb.append(" enableHttpCache");
        }
        if ((this.f42435f & 16) == 0) {
            sb.append(" enableNetworkQualityEstimator");
        }
        if ((this.f42435f & 32) == 0) {
            sb.append(" diskCacheSizeBytes");
        }
        if ((this.f42435f & SignedBytes.MAX_POWER_OF_TWO) == 0) {
            sb.append(" inMemoryFallbackCacheSizeBytes");
        }
        if ((this.f42435f & UnsignedBytes.MAX_POWER_OF_TWO) == 0) {
            sb.append(" threadPriority");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.libraries.navigation.internal.zi.j
    public final void b(int i7) {
        this.f42438i = i7;
        this.f42435f = (byte) (this.f42435f | 32);
    }

    @Override // com.google.android.libraries.navigation.internal.zi.j
    public final void c(boolean z6) {
        this.f42436g = z6;
        this.f42435f = (byte) (this.f42435f | 4);
    }

    @Override // com.google.android.libraries.navigation.internal.zi.j
    public final void d(boolean z6) {
        this.f42437h = z6;
        this.f42435f = (byte) (this.f42435f | 16);
    }

    @Override // com.google.android.libraries.navigation.internal.zi.j
    public final void e(int i7) {
        this.f42439j = i7;
        this.f42435f = (byte) (this.f42435f | UnsignedBytes.MAX_POWER_OF_TWO);
    }
}
