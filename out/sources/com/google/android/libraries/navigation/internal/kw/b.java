package com.google.android.libraries.navigation.internal.kw;

import android.os.DeadObjectException;
import android.os.RemoteException;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
abstract class b extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final com.google.android.libraries.navigation.internal.lw.r f28016a;

    public b(int i7, com.google.android.libraries.navigation.internal.lw.r rVar) {
        super(i7);
        this.f28016a = rVar;
    }

    protected abstract void c(ae aeVar) throws RemoteException;

    @Override // com.google.android.libraries.navigation.internal.kw.g
    public final void d(@NonNull com.google.android.libraries.navigation.internal.kv.ac acVar) {
        this.f28016a.c(new com.google.android.libraries.navigation.internal.kv.l(acVar));
    }

    @Override // com.google.android.libraries.navigation.internal.kw.g
    public final void e(@NonNull Exception exc) {
        this.f28016a.c(exc);
    }

    @Override // com.google.android.libraries.navigation.internal.kw.g
    public final void f(ae aeVar) throws DeadObjectException {
        try {
            c(aeVar);
        } catch (DeadObjectException e7) {
            d(g.h(e7));
            throw e7;
        } catch (RemoteException e8) {
            d(g.h(e8));
        } catch (RuntimeException e9) {
            e(e9);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.kw.g
    public void g(@NonNull u uVar, boolean z6) {
    }
}
