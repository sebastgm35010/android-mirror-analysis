package com.google.android.libraries.navigation.internal.kw;

import android.os.DeadObjectException;
import android.os.RemoteException;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public abstract class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f28054c;

    public g(int i7) {
        this.f28054c = i7;
    }

    public static com.google.android.libraries.navigation.internal.kv.ac h(RemoteException remoteException) {
        return new com.google.android.libraries.navigation.internal.kv.ac(19, remoteException.getClass().getSimpleName() + ": " + remoteException.getLocalizedMessage());
    }

    public abstract void d(@NonNull com.google.android.libraries.navigation.internal.kv.ac acVar);

    public abstract void e(@NonNull Exception exc);

    public abstract void f(ae aeVar) throws DeadObjectException;

    public abstract void g(@NonNull u uVar, boolean z6);
}
