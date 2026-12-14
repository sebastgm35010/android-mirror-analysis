package com.google.android.libraries.navigation.internal.kw;

import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ax f28049b;

    public d(ax axVar, com.google.android.libraries.navigation.internal.lw.r rVar) {
        super(3, rVar);
        this.f28049b = axVar;
    }

    @Override // com.google.android.libraries.navigation.internal.kw.a
    public final boolean a(ae aeVar) {
        return this.f28049b.f28012a.f28010c;
    }

    @Override // com.google.android.libraries.navigation.internal.kw.a
    @Nullable
    public final com.google.android.libraries.navigation.internal.ku.d[] b(ae aeVar) {
        return this.f28049b.f28012a.f28009b;
    }

    @Override // com.google.android.libraries.navigation.internal.kw.b
    public final void c(ae aeVar) throws RemoteException {
        this.f28049b.f28012a.b(aeVar.f27945b, this.f28016a);
        ao aoVarA = this.f28049b.f28012a.a();
        if (aoVarA != null) {
            aeVar.f27947d.put(aoVarA, this.f28049b);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.kw.b, com.google.android.libraries.navigation.internal.kw.g
    public final /* bridge */ /* synthetic */ void g(@NonNull u uVar, boolean z6) {
    }
}
