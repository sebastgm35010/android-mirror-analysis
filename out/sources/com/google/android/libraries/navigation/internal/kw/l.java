package com.google.android.libraries.navigation.internal.kw;

import android.os.DeadObjectException;
import android.os.RemoteException;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public abstract class l extends q implements m {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected l(@NonNull com.google.android.libraries.navigation.internal.kv.k kVar, @NonNull com.google.android.libraries.navigation.internal.kv.s sVar) {
        super(sVar);
        com.google.android.libraries.navigation.internal.kz.ba.k(sVar, "GoogleApiClient must not be null");
        com.google.android.libraries.navigation.internal.kz.ba.k(kVar, "Api must not be null");
    }

    private final void b(@NonNull RemoteException remoteException) {
        e(new com.google.android.libraries.navigation.internal.kv.ac(8, remoteException.getLocalizedMessage(), null));
    }

    protected abstract void c(@NonNull com.google.android.libraries.navigation.internal.kv.b bVar) throws RemoteException;

    public final void d(@NonNull com.google.android.libraries.navigation.internal.kv.b bVar) throws DeadObjectException {
        try {
            c(bVar);
        } catch (DeadObjectException e7) {
            b(e7);
            throw e7;
        } catch (RemoteException e8) {
            b(e8);
        }
    }

    public final void e(@NonNull com.google.android.libraries.navigation.internal.kv.ac acVar) {
        com.google.android.libraries.navigation.internal.kz.ba.b(!acVar.b(), "Failed result must not be success");
        i(a(acVar));
    }

    @Override // com.google.android.libraries.navigation.internal.kw.m
    public final /* bridge */ /* synthetic */ void f() {
        throw null;
    }
}
