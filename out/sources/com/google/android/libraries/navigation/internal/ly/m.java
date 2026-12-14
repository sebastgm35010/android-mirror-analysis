package com.google.android.libraries.navigation.internal.ly;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.kv.q;
import com.google.android.libraries.navigation.internal.kv.r;
import com.google.android.libraries.navigation.internal.kz.ab;
import com.google.android.libraries.navigation.internal.kz.p;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class m extends ab {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final AtomicReference f28645t;

    public m(Context context, Looper looper, p pVar, q qVar, r rVar) {
        super(context, looper, 41, pVar, qVar, rVar);
        this.f28645t = new AtomicReference();
    }

    @Override // com.google.android.libraries.navigation.internal.kz.k
    public final boolean A() {
        return true;
    }

    public final void G(@Nullable l lVar, @Nullable l lVar2, com.google.android.libraries.navigation.internal.kw.m mVar) throws RemoteException {
        j jVar = new j((f) u(), mVar, lVar2);
        if (lVar != null) {
            ((f) u()).h(lVar, jVar);
        } else if (lVar2 == null) {
            mVar.f();
        } else {
            ((f) u()).f(lVar2, jVar);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.kz.k
    public final com.google.android.libraries.navigation.internal.ku.d[] J() {
        return com.google.android.libraries.navigation.internal.lx.g.f28615e;
    }

    @Override // com.google.android.libraries.navigation.internal.kz.ab, com.google.android.libraries.navigation.internal.kz.k, com.google.android.libraries.navigation.internal.kv.i
    public final int a() {
        return 12600000;
    }

    @Override // com.google.android.libraries.navigation.internal.kz.k
    protected final /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.usagereporting.internal.IUsageReportingService");
        return iInterfaceQueryLocalInterface instanceof f ? (f) iInterfaceQueryLocalInterface : new e(iBinder);
    }

    @Override // com.google.android.libraries.navigation.internal.kz.k
    protected final String c() {
        return "com.google.android.gms.usagereporting.internal.IUsageReportingService";
    }

    @Override // com.google.android.libraries.navigation.internal.kz.k
    protected final String d() {
        return "com.google.android.gms.usagereporting.service.START";
    }

    @Override // com.google.android.libraries.navigation.internal.kz.k, com.google.android.libraries.navigation.internal.kv.i
    public final void i() {
        try {
            l lVar = (l) this.f28645t.getAndSet(null);
            if (lVar != null) {
                ((f) u()).g(lVar, new i());
            }
        } catch (RemoteException unused) {
        }
        super.i();
    }
}
