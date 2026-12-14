package com.google.android.libraries.geo.navcore.decoration.jni;

import com.google.android.apps.gmm.jni.util.NativeHelper;
import com.google.android.libraries.navigation.UsedByNative;

/* JADX INFO: loaded from: classes4.dex */
public final class DecorationCppInstance {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f5222a = 0;

    static {
        NativeHelper.c();
        nativeInitClass();
    }

    @UsedByNative
    private native void nativeFree(long j7);

    @UsedByNative
    private static native boolean nativeInitClass();

    @UsedByNative
    public native long nativeAllocate();
}
