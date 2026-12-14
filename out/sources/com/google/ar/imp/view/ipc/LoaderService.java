package com.google.ar.imp.view.ipc;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.ParcelFileDescriptor;
import com.google.android.libraries.navigation.UsedByNative;

/* JADX INFO: loaded from: classes5.dex */
@UsedByNative
public class LoaderService extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f42867a = "LoaderService";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LoaderServiceImpl f42868b = new LoaderServiceImpl();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f42869c;

    private class LoaderServiceImpl extends com.google.android.libraries.navigation.internal.xy.b {
        @Override // com.google.android.libraries.navigation.internal.xy.c
        public void close() {
            LoaderService.this.a();
        }

        @Override // com.google.android.libraries.navigation.internal.xy.c
        public void create(ParcelFileDescriptor parcelFileDescriptor, String str) {
            LoaderService.this.create(parcelFileDescriptor, str);
        }

        private LoaderServiceImpl() {
        }
    }

    private static native long nCreate(int i7);

    private static native void nDestroy(long j7);

    public final void a() {
        long j7 = this.f42869c;
        if (j7 != 0) {
            nDestroy(j7);
        }
        this.f42869c = 0L;
    }

    @UsedByNative
    public void create(ParcelFileDescriptor parcelFileDescriptor, String str) {
        System.loadLibrary(str);
        long j7 = this.f42869c;
        if (j7 != 0) {
            nDestroy(j7);
        }
        this.f42869c = nCreate(parcelFileDescriptor.detachFd());
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.f42868b;
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        a();
        return false;
    }
}
