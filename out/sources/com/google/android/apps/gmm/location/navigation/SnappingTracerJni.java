package com.google.android.apps.gmm.location.navigation;

import com.google.android.apps.gmm.jni.util.NativeHelper;

/* JADX INFO: loaded from: classes3.dex */
final class SnappingTracerJni {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.ye.j f2433a = com.google.android.libraries.navigation.internal.ye.j.e("com.google.android.apps.gmm.location.navigation.SnappingTracerJni");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.ze.bh f2434b = NativeHelper.a(new Runnable() { // from class: com.google.android.apps.gmm.location.navigation.bu
        @Override // java.lang.Runnable
        public final void run() {
            SnappingTracerJni.nativeInitClass();
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f2435c;

    public static native long nativeCreateSnappingTracer(int i7, float f7, float f8, long j7);

    private native void nativeDeleteSnappingTracer(long j7);

    private native byte[] nativeGetWholeBufferAsSnappingTrace(long j7);

    public static native boolean nativeInitClass();

    private native void nativeOnGmmCarProjectionState(long j7, byte[] bArr, long j8);

    private native void nativeOnTravelModeChanged(long j7, int i7, long j8);

    public final void a() {
        if (!c()) {
            ((com.google.android.libraries.navigation.internal.ye.h) f2433a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 294)).p("SnappingTracerJni called onStop() when stopped");
        } else {
            nativeDeleteSnappingTracer(this.f2435c);
            this.f2435c = 0L;
        }
    }

    public final void b(com.google.android.libraries.navigation.internal.acv.al alVar, long j7) {
        if (c()) {
            nativeOnTravelModeChanged(this.f2435c, alVar.f14776k, j7);
        } else {
            ((com.google.android.libraries.navigation.internal.ye.h) f2433a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 295)).p("SnappingTracerJni called onTravelModeChanged() when stopped");
        }
    }

    public final boolean c() {
        return this.f2435c != 0;
    }

    protected final void finalize() {
        if (c()) {
            ((com.google.android.libraries.navigation.internal.ye.h) f2433a.d(com.google.android.libraries.navigation.internal.nb.a.f29224a).F((char) 283)).p("SnappingTracerJni not stopped properly");
            a();
        }
    }

    public native byte[] nativeFlush(long j7);

    public native byte[] nativeMaybeFlush(long j7, long j8);

    public native void nativeOnForegroundnessChanged(long j7, boolean z6, long j8);

    public native void nativeOnGuidanceAlertEnded(long j7, int i7, long j8);

    public native void nativeOnGuidanceAlertQueued(long j7, byte[] bArr, double d7, double d8, long j8);

    public native void nativeOnGuidanceAlertStarted(long j7, byte[] bArr, long j8);

    public native void nativeOnIsNavigatingChanged(long j7, boolean z6, long j8);

    public native void nativeOnRawLocation(long j7, double d7, double d8, float f7, float f8, float f9, String str, long j8);

    public native void nativeOnRawLocationTimeout(long j7, long j8);

    public native void nativeOnRerouteRequested(long j7, boolean z6, long j8);
}
