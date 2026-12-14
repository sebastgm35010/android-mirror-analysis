package com.google.android.libraries.navigation.internal.aae;

import android.os.IInterface;
import android.os.RemoteException;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c implements Callable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ d f6130c;

    public c(d dVar) {
        this.f6130c = dVar;
    }

    public abstract void a(IInterface iInterface) throws RemoteException;

    @Override // java.util.concurrent.Callable
    public final Object call() throws RemoteException {
        IInterface iInterface;
        synchronized (this.f6130c.f6137j) {
            iInterface = this.f6130c.f6138k;
        }
        if (iInterface == null) {
            throw new RemoteException("Service was closed in the middle of the execution.");
        }
        a(iInterface);
        return null;
    }
}
