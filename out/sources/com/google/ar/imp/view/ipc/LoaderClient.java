package com.google.ar.imp.view.ipc;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.UsedByNative;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;

/* JADX INFO: loaded from: classes5.dex */
@UsedByNative
public class LoaderClient implements ServiceConnection {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f42859d = "imp_view_jni";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public com.google.android.libraries.navigation.internal.xy.c f42860a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f42862c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final Context f42863e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f42864f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    private CompletableFuture f42866h;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f42865g = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f42861b = 0;

    @UsedByNative
    LoaderClient(@NonNull Context context) {
        this.f42863e = context;
        this.f42862c = f42859d;
        try {
            this.f42862c = (String) Class.forName("com.google.ar.imp.test.Constants").getMethod("getNativeLibName", new Class[0]).invoke(null, new Object[0]);
        } catch (ClassCastException e7) {
            e = e7;
            e.getMessage();
            throw new IllegalStateException(e);
        } catch (ClassNotFoundException unused) {
        } catch (IllegalAccessException e8) {
            e = e8;
            e.getMessage();
            throw new IllegalStateException(e);
        } catch (NoSuchMethodException e9) {
            e = e9;
            e.getMessage();
            throw new IllegalStateException(e);
        } catch (InvocationTargetException e10) {
            e = e10;
            e.getMessage();
            throw new IllegalStateException(e);
        }
    }

    private final void a() {
        synchronized (this) {
            this.f42860a = null;
        }
        nHandleDisconnect(this.f42864f);
    }

    private static native void nHandleClose(long j7);

    private static native void nHandleDisconnect(long j7);

    @UsedByNative
    public void close() {
        long j7 = this.f42864f;
        if (j7 != 0) {
            nHandleClose(j7);
        }
        synchronized (this) {
            com.google.android.libraries.navigation.internal.xy.c cVar = this.f42860a;
            if (cVar != null) {
                try {
                    cVar.close();
                } catch (RemoteException unused) {
                }
            }
        }
    }

    @UsedByNative
    public void disconnect() {
        boolean z6;
        a();
        synchronized (this) {
            z6 = this.f42865g;
            this.f42865g = false;
        }
        if (z6) {
            this.f42863e.unbindService(this);
        }
    }

    @UsedByNative
    int getClientSocketFileDescriptor() {
        return this.f42861b;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this) {
            try {
                this.f42860a = com.google.android.libraries.navigation.internal.xy.b.asInterface(iBinder);
                CompletableFuture completableFuture = this.f42866h;
                if (completableFuture != null) {
                    completableFuture.complete(null);
                    this.f42866h = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        a();
    }

    @UsedByNative
    void setNativeHandler(long j7) {
        this.f42864f = j7;
    }

    @UsedByNative
    public CompletableFuture<Boolean> startLoaderService() {
        CompletableFuture completableFuture = new CompletableFuture();
        synchronized (this) {
            try {
                CompletableFuture completableFuture2 = this.f42866h;
                if (completableFuture2 != null) {
                    completableFuture = completableFuture2;
                } else {
                    this.f42866h = completableFuture;
                    this.f42863e.bindService(new Intent(this.f42863e, (Class<?>) LoaderService.class), this, 193);
                    synchronized (this) {
                        this.f42865g = true;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        CompletableFuture<Boolean> completableFutureThenApplyAsync = completableFuture.thenApplyAsync(new Function() { // from class: com.google.ar.imp.view.ipc.a
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                LoaderClient loaderClient = this.f42870a;
                try {
                    ParcelFileDescriptor[] parcelFileDescriptorArrCreateSocketPair = ParcelFileDescriptor.createSocketPair();
                    loaderClient.f42861b = 0;
                    synchronized (loaderClient) {
                        com.google.android.libraries.navigation.internal.xy.c cVar = loaderClient.f42860a;
                        if (cVar == null) {
                            throw new IOException("Service connection lost");
                        }
                        cVar.create(parcelFileDescriptorArrCreateSocketPair[1], loaderClient.f42862c);
                        loaderClient.f42861b = parcelFileDescriptorArrCreateSocketPair[0].detachFd();
                        parcelFileDescriptorArrCreateSocketPair[1].detachFd();
                    }
                    return Boolean.TRUE;
                } catch (RemoteException | IOException e7) {
                    e7.getMessage();
                    throw new IllegalStateException(e7);
                }
            }
        });
        completableFutureThenApplyAsync.exceptionally(new Function() { // from class: com.google.ar.imp.view.ipc.b
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                throw new IllegalStateException((Throwable) obj);
            }
        });
        return completableFutureThenApplyAsync;
    }
}
