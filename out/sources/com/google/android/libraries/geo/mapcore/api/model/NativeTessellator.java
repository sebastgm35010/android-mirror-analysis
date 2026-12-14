package com.google.android.libraries.geo.mapcore.api.model;

import com.google.android.apps.gmm.jni.util.NativeHelper;
import com.google.android.libraries.navigation.UsedByNative;
import java.io.Closeable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class NativeTessellator implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f3611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float[] f3612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.android.libraries.navigation.internal.gb.o f3613c;

    @UsedByNative
    public long nativeTessellatorPtr;

    static {
        NativeHelper.c();
        nativeInitClass();
        f3611a = new int[0];
        f3612b = new float[0];
        f3613c = new x();
    }

    public NativeTessellator() {
        com.google.android.libraries.navigation.internal.ya.ar.k(true);
        long jNativeInit = nativeInit();
        this.nativeTessellatorPtr = jNativeInit;
        com.google.android.libraries.navigation.internal.ya.ar.l(jNativeInit != 0, "Unable to allocate memory for native helper.");
    }

    @UsedByNative
    private native void nativeDestroyTessellator(long j7);

    @UsedByNative
    private native void nativeFinishLoops(int[] iArr, long j7);

    @UsedByNative
    private static native long nativeInit();

    @UsedByNative
    private static native boolean nativeInitClass();

    @UsedByNative
    private native void nativePrepareForLoops(int[] iArr, int i7, long j7);

    final void a(int[] iArr, int i7, int i8, List list, boolean z6) {
        int iIntValue;
        nativePrepareForLoops(iArr, i8, this.nativeTessellatorPtr);
        int i9 = 0;
        while (i7 < i8) {
            while (true) {
                if (i9 >= list.size()) {
                    iIntValue = 0;
                    break;
                } else {
                    if (((Integer) list.get(i9)).intValue() > i7) {
                        iIntValue = ((Integer) list.get(i9)).intValue();
                        break;
                    }
                    i9++;
                }
            }
            if (i9 >= list.size()) {
                iIntValue = i8;
            }
            nativeAddLoop(i7, iIntValue, this.nativeTessellatorPtr);
            if (z6) {
                nativeFinishPolygon(this.nativeTessellatorPtr);
            }
            i7 = iIntValue;
        }
        nativeFinishPolygon(this.nativeTessellatorPtr);
        nativeFinishLoops(iArr, this.nativeTessellatorPtr);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        long j7 = this.nativeTessellatorPtr;
        if (j7 != 0) {
            nativeDestroyTessellator(j7);
        }
        this.nativeTessellatorPtr = 0L;
    }

    protected final void finalize() {
        close();
    }

    @UsedByNative
    public native void nativeAddLoop(int i7, int i8, long j7);

    @UsedByNative
    public native void nativeAppendIndices(int[] iArr, int i7, long j7);

    @UsedByNative
    public native void nativeAppendSyntheticVertices(int[] iArr, int i7, long j7);

    @UsedByNative
    public native void nativeAppendSyntheticVerticesFloat(float[] fArr, int i7, long j7);

    @UsedByNative
    public native void nativeClear(long j7);

    @UsedByNative
    public native void nativeFinishLoopsFloat(float[] fArr, long j7);

    @UsedByNative
    public native void nativeFinishPolygon(long j7);

    @UsedByNative
    public native int nativeNumIndices(long j7);

    @UsedByNative
    public native int nativeNumSyntheticVertices(long j7);

    @UsedByNative
    public native void nativePrepareForLoopsFloat(float[] fArr, int i7, long j7);
}
