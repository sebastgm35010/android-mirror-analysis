package com.google.android.apps.gmm.offline.settings.dataview;

import com.google.android.apps.gmm.jni.util.NativeHelper;
import com.google.android.libraries.navigation.UsedByNative;
import com.google.android.libraries.navigation.internal.ya.br;
import com.google.android.libraries.navigation.internal.ze.bh;

/* JADX INFO: loaded from: classes3.dex */
public final class OfflineDataViewProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f2730a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final bh f2731b = NativeHelper.a(new Runnable() { // from class: com.google.android.apps.gmm.offline.settings.dataview.b
        @Override // java.lang.Runnable
        public final void run() {
            OfflineDataViewProvider.nativeInitClass();
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f2732c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final br f2733d;

    public OfflineDataViewProvider(br brVar) {
        this.f2733d = brVar;
        NativeHelper.b(f2731b);
        this.f2732c = nativeInitDataViewProvider();
    }

    private static native void nativeDestroyDataViewProvider(long j7);

    public static native boolean nativeInitClass();

    private native long nativeInitDataViewProvider();

    public final synchronized long a() {
        return this.f2732c;
    }

    public final synchronized void b() {
        long j7 = this.f2732c;
        if (j7 != 0) {
            nativeDestroyDataViewProvider(j7);
            this.f2732c = 0L;
        }
    }

    @UsedByNative
    public byte[] getActiveDataViewInfoBytes() {
        com.google.android.libraries.navigation.internal.abo.b bVar = ((a) this.f2733d).f2734a.f24196c;
        if (bVar == null) {
            bVar = com.google.android.libraries.navigation.internal.abo.b.f10811a;
        }
        return bVar.m();
    }
}
