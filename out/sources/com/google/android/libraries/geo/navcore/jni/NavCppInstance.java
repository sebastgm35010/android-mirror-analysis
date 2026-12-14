package com.google.android.libraries.geo.navcore.jni;

import com.google.android.libraries.navigation.UsedByNative;

/* JADX INFO: loaded from: classes4.dex */
public final class NavCppInstance {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f5336a = 0;

    @UsedByNative
    private native void nativeFree(long j7);

    @UsedByNative
    public static native boolean nativeInitClass();

    public final synchronized long a() {
        return this.f5336a;
    }

    @UsedByNative
    public native long nativeAllocate();
}
