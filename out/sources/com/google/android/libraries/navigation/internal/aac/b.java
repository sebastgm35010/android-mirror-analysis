package com.google.android.libraries.navigation.internal.aac;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.libraries.navigation.internal.aad.p;

/* JADX INFO: loaded from: classes4.dex */
final class b extends com.google.android.libraries.navigation.internal.aae.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ g f6035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ c f6036b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, g gVar) {
        super(cVar);
        this.f6035a = gVar;
        this.f6036b = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.navigation.internal.aae.c
    public final /* bridge */ /* synthetic */ void a(IInterface iInterface) throws RemoteException {
        try {
            try {
                p.f(c.f6037a, 4);
                c cVar = this.f6036b;
                Bundle bundle = new Bundle(4);
                bundle.putString("PACKAGE_NAME", cVar.f6039c);
                bundle.putString("API_KEY", cVar.f6038b);
                bundle.putBoolean("IS_GMM10_RENDERER", true);
                bundle.putInt("CLIENT_TYPE", 5);
                this.f6036b.c(iInterface.e(bundle), this.f6035a);
            } catch (RemoteException | RuntimeException unused) {
                p.f(c.f6037a, 6);
                ((f) this.f6035a).d();
            }
        } finally {
            this.f6036b.d();
        }
    }
}
