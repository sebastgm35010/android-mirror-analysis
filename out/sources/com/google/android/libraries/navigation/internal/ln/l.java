package com.google.android.libraries.navigation.internal.ln;

import android.app.PendingIntent;
import android.os.IInterface;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public interface l extends IInterface {
    void e(ai aiVar, com.google.android.libraries.navigation.internal.lm.z zVar, com.google.android.libraries.navigation.internal.kw.al alVar) throws RemoteException;

    void f(PendingIntent pendingIntent) throws RemoteException;

    void g(ai aiVar, com.google.android.libraries.navigation.internal.kw.al alVar) throws RemoteException;

    void h(d dVar) throws RemoteException;

    @Deprecated
    void i(am amVar) throws RemoteException;
}
