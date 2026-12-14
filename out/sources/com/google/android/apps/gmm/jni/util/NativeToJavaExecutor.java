package com.google.android.apps.gmm.jni.util;

import com.google.android.libraries.navigation.UsedByNative;
import com.google.android.libraries.navigation.internal.ze.bh;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class NativeToJavaExecutor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final bh f2420a = NativeHelper.a(new Runnable() { // from class: com.google.android.apps.gmm.jni.util.d
        @Override // java.lang.Runnable
        public final void run() {
            NativeToJavaExecutor.nativeInitClass();
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f2421b;

    public NativeToJavaExecutor(Executor executor) {
        NativeHelper.b(f2420a);
        this.f2421b = executor;
    }

    public static native void nativeExecuteInvokablePtr(long j7);

    public static native boolean nativeInitClass();

    @UsedByNative
    private void schedule(final long j7) {
        this.f2421b.execute(new Runnable() { // from class: com.google.android.apps.gmm.jni.util.e
            @Override // java.lang.Runnable
            public final void run() {
                NativeToJavaExecutor.nativeExecuteInvokablePtr(j7);
            }
        });
    }
}
