package com.google.android.apps.gmm.jni.util;

import androidx.tracing.Trace;
import com.google.android.libraries.navigation.UsedByNative;
import com.google.android.libraries.navigation.internal.ya.aa;
import com.google.android.libraries.navigation.internal.ze.ac;
import com.google.android.libraries.navigation.internal.ze.bh;
import com.google.android.libraries.navigation.internal.ze.bi;
import com.google.android.libraries.navigation.internal.ze.ci;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class NativeHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f2418a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicReference f2419b = new AtomicReference();

    public static bh a(final Runnable runnable) {
        bi biVar;
        AtomicReference atomicReference = f2419b;
        bh bhVar = (bh) atomicReference.get();
        if (bhVar == null) {
            synchronized (atomicReference) {
                try {
                    bhVar = (bh) atomicReference.get();
                    if (bhVar == null) {
                        biVar = new bi(new Runnable() { // from class: com.google.android.apps.gmm.jni.util.a
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i7 = NativeHelper.f2418a;
                                com.google.android.libraries.navigation.internal.nk.d dVarB = com.google.android.libraries.navigation.internal.nk.e.b("NativeHelper.loadLibrary()");
                                try {
                                    com.google.android.libraries.navigation.internal.nk.d dVarB2 = com.google.android.libraries.navigation.internal.nk.e.b("NativeHelper.loadLibrary()_load");
                                    try {
                                        Thread.currentThread().getName();
                                        System.loadLibrary("gmm-jni");
                                        if (dVarB2 != null) {
                                            Trace.endSection();
                                        }
                                        com.google.android.libraries.navigation.internal.nk.d dVarB3 = com.google.android.libraries.navigation.internal.nk.e.b("NativeHelper.loadLibrary()_init");
                                        try {
                                            NativeHelper.nativeInitClass();
                                            NativeHelper.nativeRegisterExceptionClass(c.class);
                                            if (dVarB3 != null) {
                                                Trace.endSection();
                                            }
                                            if (dVarB != null) {
                                                Trace.endSection();
                                            }
                                        } catch (Throwable th) {
                                            if (dVarB3 != null) {
                                                try {
                                                    Trace.endSection();
                                                } catch (Throwable th2) {
                                                    th.addSuppressed(th2);
                                                }
                                            }
                                            throw th;
                                        }
                                    } catch (Throwable th3) {
                                        if (dVarB2 != null) {
                                            try {
                                                Trace.endSection();
                                            } catch (Throwable th4) {
                                                th3.addSuppressed(th4);
                                            }
                                        }
                                        throw th3;
                                    }
                                } catch (Throwable th5) {
                                    if (dVarB != null) {
                                        try {
                                            Trace.endSection();
                                        } catch (Throwable th6) {
                                            th5.addSuppressed(th6);
                                        }
                                    }
                                    throw th5;
                                }
                            }
                        });
                        atomicReference.set(biVar);
                        bhVar = biVar;
                    } else {
                        biVar = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (biVar != null) {
                biVar.run();
            }
        }
        return runnable != null ? com.google.android.libraries.navigation.internal.xw.c.a(bhVar, new aa() { // from class: com.google.android.apps.gmm.jni.util.b
            @Override // com.google.android.libraries.navigation.internal.ya.aa
            public final Object a(Object obj) {
                int i7 = NativeHelper.f2418a;
                runnable.run();
                return null;
            }
        }, ac.INSTANCE) : bhVar;
    }

    public static void b(bh bhVar) {
        try {
            ci.a(bhVar);
        } catch (ExecutionException e7) {
            throw new RuntimeException("Exception loading native code!", e7);
        }
    }

    @Deprecated
    public static void c() {
        b(a(null));
    }

    public static native boolean nativeInitClass();

    static native void nativeRegisterExceptionClass(Class<? extends Throwable> cls);

    @UsedByNative
    private static void onNotInitialized(Object obj) {
        throw new NullPointerException("Tried to call native code on object of type " + String.valueOf(obj.getClass()) + ", whose native object has not been initialized or was already finalized.");
    }

    @UsedByNative
    private static void onRegistrationError(Class<?> cls) {
        throw new NoSuchMethodError(com.google.android.libraries.navigation.internal.b.b.e(cls, "Error registering native methods for class ", ". Check the logcat output for errors from dalvikvm."));
    }
}
