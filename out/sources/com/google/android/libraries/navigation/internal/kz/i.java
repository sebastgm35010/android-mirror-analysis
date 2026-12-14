package com.google.android.libraries.navigation.internal.kz;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.BinderThread;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final IBinder f28177g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ k f28178h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @BinderThread
    public i(k kVar, @Nullable int i7, @Nullable IBinder iBinder, Bundle bundle) {
        super(kVar, i7, bundle);
        this.f28178h = kVar;
        this.f28177g = iBinder;
    }

    @Override // com.google.android.libraries.navigation.internal.kz.b
    protected final void a(com.google.android.libraries.navigation.internal.ku.a aVar) {
        aa aaVar = this.f28178h.f28198r;
        if (aaVar != null) {
            aaVar.a(aVar);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.kz.b
    protected final boolean c() {
        IInterface iInterfaceB;
        try {
            IBinder iBinder = this.f28177g;
            ba.j(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            k kVar = this.f28178h;
            if (!kVar.c().equals(interfaceDescriptor) || (iInterfaceB = kVar.b(this.f28177g)) == null) {
                return false;
            }
            if (!this.f28178h.x(2, 4, iInterfaceB) && !this.f28178h.x(3, 4, iInterfaceB)) {
                return false;
            }
            k kVar2 = this.f28178h;
            kVar2.f28193m = null;
            z zVar = kVar2.f28197q;
            if (zVar != null) {
                zVar.f28250a.b();
            }
            return true;
        } catch (RemoteException unused) {
            return false;
        }
    }
}
