package com.google.android.libraries.navigation.internal.kw;

import android.os.DeadObjectException;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final l f28048a;

    public c(l lVar) {
        super(2);
        this.f28048a = lVar;
    }

    @Override // com.google.android.libraries.navigation.internal.kw.g
    public final void d(@NonNull com.google.android.libraries.navigation.internal.kv.ac acVar) {
        try {
            this.f28048a.e(acVar);
        } catch (IllegalStateException unused) {
        }
    }

    @Override // com.google.android.libraries.navigation.internal.kw.g
    public final void e(@NonNull Exception exc) {
        try {
            this.f28048a.e(new com.google.android.libraries.navigation.internal.kv.ac(10, exc.getClass().getSimpleName() + ": " + exc.getLocalizedMessage()));
        } catch (IllegalStateException unused) {
        }
    }

    @Override // com.google.android.libraries.navigation.internal.kw.g
    public final void f(ae aeVar) throws DeadObjectException {
        try {
            this.f28048a.d(aeVar.f27945b);
        } catch (RuntimeException e7) {
            e(e7);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.kw.g
    public final void g(@NonNull u uVar, boolean z6) {
        l lVar = this.f28048a;
        uVar.f28077a.put(lVar, Boolean.valueOf(z6));
        s sVar = new s(uVar, lVar);
        com.google.android.libraries.navigation.internal.kz.ba.b(true, "Callback cannot be null.");
        synchronized (lVar.f28066c) {
            try {
                if (lVar.j()) {
                    sVar.a();
                } else {
                    lVar.f28067d.add(sVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
