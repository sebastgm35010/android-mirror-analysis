package com.google.android.libraries.gmm.fileobserver;

import android.util.SparseArray;
import com.google.android.libraries.navigation.UsedByNative;
import com.google.android.libraries.navigation.internal.ya.ca;
import com.google.android.libraries.navigation.internal.ye.h;
import com.google.android.libraries.navigation.internal.ye.j;
import java.io.Closeable;

/* JADX INFO: loaded from: classes4.dex */
@UsedByNative
final class Epoller implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseArray f5516a = new SparseArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5517b = nativeEpollCreate1();

    static {
        ca.c(nativeInitClass(), new Object[0]);
    }

    @UsedByNative
    private static native void nativeEpollAdd(int i7, int i8);

    @UsedByNative
    private static native int nativeEpollCreate1();

    @UsedByNative
    private static native void nativeEpollRemove(int i7, int i8);

    @UsedByNative
    private native int nativeEpollWaitAndDispatch(int i7, int i8);

    @UsedByNative
    private static native boolean nativeInitClass();

    @UsedByNative
    private void onEpollEvent(int i7, int i8) {
        a aVar;
        synchronized (this) {
            aVar = (a) this.f5516a.get(i7);
        }
        if (aVar != null) {
            try {
                aVar.a();
            } catch (RuntimeException unused) {
                ((h) j.f40274b.F(1909)).o();
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i7 = this.f5517b;
        if (i7 >= 0) {
            Inotifier.nativeClose(i7);
            this.f5517b = -1;
        }
    }
}
