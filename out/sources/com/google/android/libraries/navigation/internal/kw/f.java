package com.google.android.libraries.navigation.internal.kw;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ao f28053b;

    public f(ao aoVar, com.google.android.libraries.navigation.internal.lw.r rVar) {
        super(4, rVar);
        this.f28053b = aoVar;
    }

    @Override // com.google.android.libraries.navigation.internal.kw.a
    public final boolean a(ae aeVar) {
        ax axVar = (ax) aeVar.f27947d.get(this.f28053b);
        return axVar != null && axVar.f28012a.f28010c;
    }

    @Override // com.google.android.libraries.navigation.internal.kw.a
    @Nullable
    public final com.google.android.libraries.navigation.internal.ku.d[] b(ae aeVar) {
        ax axVar = (ax) aeVar.f27947d.get(this.f28053b);
        if (axVar == null) {
            return null;
        }
        return axVar.f28012a.f28009b;
    }

    @Override // com.google.android.libraries.navigation.internal.kw.b
    public final void c(ae aeVar) throws RemoteException {
        ax axVar = (ax) aeVar.f27947d.remove(this.f28053b);
        if (axVar != null) {
            ((ba) axVar.f28013b).f28017a.f28019b.a(aeVar.f27945b, this.f28016a);
            axVar.f28012a.f28008a.a();
            return;
        }
        com.google.android.libraries.navigation.internal.lw.u uVar = this.f28016a.f28592a;
        Object obj = uVar.f28595a;
        Boolean bool = Boolean.FALSE;
        synchronized (obj) {
            try {
                if (uVar.f28597c) {
                    return;
                }
                uVar.f28597c = true;
                uVar.f28599e = bool;
                uVar.f28596b.b(uVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.kw.b, com.google.android.libraries.navigation.internal.kw.g
    public final /* bridge */ /* synthetic */ void g(@NonNull u uVar, boolean z6) {
    }
}
