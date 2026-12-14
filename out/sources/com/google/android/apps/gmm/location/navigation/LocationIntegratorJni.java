package com.google.android.apps.gmm.location.navigation;

import com.google.android.apps.gmm.jni.util.NativeHelper;
import com.google.android.apps.gmm.jni.util.NativeToJavaExecutor;

/* JADX INFO: loaded from: classes3.dex */
abstract class LocationIntegratorJni {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.ye.j f2430a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.apps.gmm.location.navigation.LocationIntegratorJni");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.android.libraries.navigation.internal.ze.bh f2431c = NativeHelper.a(new Runnable() { // from class: com.google.android.apps.gmm.location.navigation.y
        @Override // java.lang.Runnable
        public final void run() {
            LocationIntegratorJni.nativeInitClass();
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected long f2432b;

    public LocationIntegratorJni() {
        NativeHelper.b(f2431c);
        this.f2432b = nativeCreateLocationIntegratorJniData();
    }

    protected static void e() {
        NativeHelper.b(f2431c);
        nativeSetRuntimeFlavor(5, false, false);
    }

    private native byte[] nativeAddObservations(long j7, byte[] bArr);

    private static native long nativeCreateLocationIntegratorJniData();

    protected static native void nativeCreateRouteLocationIntegrator(long j7, long j8, byte[] bArr, boolean z6, byte[] bArr2);

    protected static native void nativeCreateSnaptileLocationIntegrator(long j7, long j8, long j9, NativeToJavaExecutor nativeToJavaExecutor, byte[] bArr, boolean z6, boolean z7, String str, String str2, long j10, String str3, byte[] bArr2, byte[] bArr3);

    private native void nativeDeleteLocationIntegrator(long j7);

    private native void nativeDeleteLocationIntegratorJniData(long j7);

    private native byte[] nativeDoFollowUpWork(long j7, long j8);

    public static native boolean nativeInitClass();

    private native void nativeReplaceRoutesFromProto(long j7, long j8, byte[] bArr);

    private native void nativeRestartAcausalStats(long j7);

    private native void nativeRestoreState(long j7, long j8, byte[] bArr);

    private static native void nativeSetRuntimeFlavor(int i7, boolean z6, boolean z7);

    public final void b() {
        long j7 = this.f2432b;
        if (j7 != 0) {
            nativeDeleteLocationIntegratorJniData(j7);
            this.f2432b = 0L;
        }
    }

    public final void c(long j7, byte[] bArr) {
        if (f()) {
            nativeReplaceRoutesFromProto(this.f2432b, j7, bArr);
        }
    }

    public final void d() {
        long j7 = this.f2432b;
        if (j7 != 0) {
            nativeRestartAcausalStats(j7);
        }
    }

    public final boolean f() {
        return this.f2432b != 0;
    }

    protected final void finalize() {
        if (f()) {
            ((com.google.android.libraries.navigation.internal.ye.h) f2430a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 227)).p("LocationIntegrator not closed correctly.");
        }
        b();
    }

    public final byte[] g(byte[] bArr) {
        long j7 = this.f2432b;
        if (j7 == 0) {
            return null;
        }
        return nativeAddObservations(j7, bArr);
    }

    public final byte[] h(long j7) {
        long j8 = this.f2432b;
        if (j8 != 0) {
            return nativeDoFollowUpWork(j8, j7);
        }
        return null;
    }

    protected native void nativeCancelAllBackgroundWork(long j7);

    protected native void nativeDidReroute(long j7);

    protected native void nativeEnableAcausalResolver(long j7, boolean z6);

    protected native byte[] nativeGetRouteLocationAsProto(long j7, long j8);

    protected native byte[] nativeGetSnaptileLocationAsProto(long j7, long j8, int i7);

    protected native void nativeUpdateSnaptilePrefetchingVersion(long j7, int i7);

    protected native void nativeWokeFromSleep(long j7, long j8, long j9);
}
