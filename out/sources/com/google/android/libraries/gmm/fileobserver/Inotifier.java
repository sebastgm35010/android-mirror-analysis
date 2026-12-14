package com.google.android.libraries.gmm.fileobserver;

import com.google.android.libraries.navigation.UsedByNative;
import com.google.android.libraries.navigation.internal.ya.ca;
import java.io.Closeable;

/* JADX INFO: loaded from: classes4.dex */
@UsedByNative
public final class Inotifier implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f5518a = nativeInotifyInit();

    @UsedByNative
    public interface Callback {
        @UsedByNative
        void onInotifyEvent(int i7, int i8, String str);
    }

    static {
        ca.c(nativeInitClass(), new Object[0]);
    }

    @UsedByNative
    static native void nativeClose(int i7);

    @UsedByNative
    private static native void nativeDispatchInotifyEvents(byte[] bArr, int i7, Callback callback);

    @UsedByNative
    private static native boolean nativeInitClass();

    @UsedByNative
    private static native int nativeInotifyAddWatch(int i7, String str, int i8);

    @UsedByNative
    private static native int nativeInotifyInit();

    @UsedByNative
    private static native int nativeReadInotifyEvents(int i7, byte[] bArr);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        int i7 = this.f5518a;
        if (i7 >= 0) {
            nativeClose(i7);
            this.f5518a = -1;
        }
    }
}
