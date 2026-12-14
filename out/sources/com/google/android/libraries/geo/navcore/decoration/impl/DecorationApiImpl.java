package com.google.android.libraries.geo.navcore.decoration.impl;

import com.google.android.apps.gmm.jni.util.NativeHelper;
import com.google.android.libraries.navigation.UsedByNative;
import com.google.android.libraries.navigation.internal.abf.j;
import com.google.android.libraries.navigation.internal.abf.l;
import com.google.android.libraries.navigation.internal.adh.ar;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cc;
import com.google.android.libraries.navigation.internal.ya.ax;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class DecorationApiImpl implements com.google.android.libraries.navigation.internal.qx.a, h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f5205a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.libraries.navigation.internal.ut.d f5206b = new com.google.android.libraries.navigation.internal.ut.d();

    static {
        NativeHelper.c();
        nativeInitClass();
    }

    @UsedByNative
    private static native boolean nativeInitClass();

    @Override // com.google.android.libraries.navigation.internal.qx.a
    public final void a(com.google.android.libraries.navigation.internal.qx.b bVar, Executor executor) {
        this.f5206b.c(bVar, executor);
    }

    @Override // com.google.android.libraries.navigation.internal.qx.a
    public final void b(com.google.android.libraries.navigation.internal.qx.b bVar) {
        this.f5206b.b(bVar);
    }

    @Override // com.google.android.libraries.geo.navcore.decoration.impl.h
    public final void c(d dVar) {
        nativeTriggerEvent(this.f5205a, dVar.m());
    }

    protected final void finalize() {
        long j7 = this.f5205a;
        if (j7 != 0) {
            nativeUnsubscribeAndFree(j7);
            this.f5205a = 0L;
        }
    }

    @UsedByNative
    public native long nativeAllocateAndSubscribe(long j7);

    @UsedByNative
    public native void nativeTriggerEvent(long j7, byte[] bArr);

    @UsedByNative
    public native void nativeUnsubscribeAndFree(long j7);

    @UsedByNative
    void receiveEvent(byte[] bArr) {
        try {
            bi biVarV = bi.v(g.f5218a, bArr, 0, bArr.length, ar.b());
            bi.I(biVarV);
            final g gVar = (g) biVarV;
            this.f5206b.a(new ax() { // from class: com.google.android.libraries.geo.navcore.decoration.impl.a
                @Override // com.google.android.libraries.navigation.internal.ya.ax
                public final void a(Object obj) {
                    int i7;
                    g gVar2 = gVar;
                    com.google.android.libraries.navigation.internal.qx.b bVar = (com.google.android.libraries.navigation.internal.qx.b) obj;
                    int i8 = gVar2.f5220b;
                    if (i8 == 0) {
                        i7 = f.f5216c;
                    } else if (i8 != 1) {
                        i7 = i8 != 2 ? 0 : f.f5215b;
                    } else {
                        i7 = f.f5214a;
                    }
                    if (i7 == 0) {
                        throw null;
                    }
                    int i9 = i7 - 1;
                    if (i9 == 0) {
                        if (bVar instanceof com.google.android.libraries.navigation.internal.qx.d) {
                            ((com.google.android.libraries.navigation.internal.qx.d) bVar).n(i8 == 1 ? (l) gVar2.f5221c : l.f10436a);
                        }
                    } else if (i9 == 1 && (bVar instanceof com.google.android.libraries.navigation.internal.qx.c)) {
                        ((com.google.android.libraries.navigation.internal.qx.c) bVar).m(i8 == 2 ? (j) gVar2.f5221c : j.f10433a);
                    }
                }
            });
        } catch (cc unused) {
            ((com.google.android.libraries.navigation.internal.ye.h) com.google.android.libraries.navigation.internal.ye.j.f40274b.F((char) 1330)).p("Invalid protobuf received from JNI");
        }
    }
}
