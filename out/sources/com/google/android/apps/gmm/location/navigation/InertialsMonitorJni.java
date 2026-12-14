package com.google.android.apps.gmm.location.navigation;

import com.google.android.apps.gmm.jni.util.NativeHelper;

/* JADX INFO: loaded from: classes3.dex */
final class InertialsMonitorJni {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.ye.j f2427a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.apps.gmm.location.navigation.InertialsMonitorJni");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.ze.bh f2428b = NativeHelper.a(new Runnable() { // from class: com.google.android.apps.gmm.location.navigation.s
        @Override // java.lang.Runnable
        public final void run() {
            InertialsMonitorJni.nativeInitClass();
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f2429c;

    public static native long nativeCreateInertialsMonitor(byte[] bArr, boolean z6, boolean z7);

    private native void nativeDeleteInertialsMonitor(long j7);

    public static native boolean nativeInitClass();

    private native void nativeOnDebugInertialState(long j7, byte[] bArr);

    public final void a() {
        if (!b()) {
            ((com.google.android.libraries.navigation.internal.ye.h) f2427a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 207)).p("InertialsMonitorJni called onStop() when stopped");
        } else {
            nativeDeleteInertialsMonitor(this.f2429c);
            this.f2429c = 0L;
        }
    }

    public final boolean b() {
        return this.f2429c != 0;
    }

    protected final void finalize() {
        if (b()) {
            ((com.google.android.libraries.navigation.internal.ye.h) f2427a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 203)).p("InertialsMonitorJni not stopped properly");
            a();
        }
    }

    public native byte[] nativeGetInertialState(long j7);

    public native byte[] nativeOnInertialsSummary(long j7, long j8, long j9, long j10, float f7, float f8, float f9, float f10, boolean z6, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19);

    public native byte[] nativeOnLocation(long j7, long j8, long j9, String str, int i7, int i8, float f7, float f8, float f9, float f10, float f11, float f12);

    public native void nativeOnSnappedLocation(long j7, long j8, double d7, double d8, double d9, double d10, boolean z6, boolean z7);

    public native byte[] nativeOnWheelSpeed(long j7, long j8, float f7);
}
