package com.google.android.libraries.navigation.internal.wa;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Runtime f38190a = Runtime.getRuntime();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final long f38191n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final long f38192o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final long f38193p;

    public b(long j7, long j8, long j9) {
        this.f38191n = j7;
        this.f38192o = j8;
        this.f38193p = j9;
    }

    public static b c() {
        Runtime runtime = f38190a;
        long j7 = runtime.totalMemory();
        return new b(j7 - runtime.freeMemory(), j7, runtime.maxMemory());
    }

    public String toString() {
        return "dalvikHeapAllocatedB: " + this.f38191n + ", dalvikHeapSizeB: " + this.f38192o + ", dalvikMaxHeapSizeB: " + this.f38193p;
    }
}
