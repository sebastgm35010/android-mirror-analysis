package com.google.android.libraries.navigation.internal.wa;

import android.os.Debug;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f38177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f38178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f38179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f38180d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f38181e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f38182f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f38183g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f38184h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f38185i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f38186j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f38187k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f38188l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f38189m;

    public a(long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22) {
        super(j11, j12, j13);
        this.f38178b = j7;
        this.f38179c = j8;
        this.f38180d = j9;
        this.f38181e = j10;
        this.f38182f = j15;
        this.f38177a = j14;
        this.f38183g = j16;
        this.f38184h = j17;
        this.f38188l = j18;
        this.f38185i = j19;
        this.f38186j = j20;
        this.f38187k = j21;
        this.f38189m = j22;
    }

    public static long a(Debug.MemoryInfo memoryInfo, String str) {
        String memoryStat = memoryInfo.getMemoryStat(str);
        if (memoryStat != null) {
            return Long.parseLong(memoryStat);
        }
        return 0L;
    }

    public static long b(long j7) {
        return j7 * 1024;
    }

    @Override // com.google.android.libraries.navigation.internal.wa.b
    public final String toString() {
        return super.toString() + ", nativeHeapAllocatedB: " + this.f38177a + ", otherPrivateDirtyB: " + this.f38178b + ", otherPssB: " + this.f38179c + ", dalvikPrivateDirtyB: " + this.f38180d + ", dalvikPssB: " + this.f38181e + ", totalPssB: " + this.f38182f + ", javaPrivateDirtyB: " + this.f38183g + ", nativePrivateDirtyB: " + this.f38184h + ", otherPrivateCodeB: " + this.f38185i + ", otherPrivateGraphicsB: " + this.f38186j + ", otherPrivateStackB: " + this.f38187k + ", otherPrivateB: " + this.f38188l + ", systemB: " + this.f38189m;
    }
}
