package com.google.android.libraries.navigation.internal.ks;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.libraries.navigation.internal.kq.am;
import com.google.android.libraries.navigation.internal.kz.ab;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends ab {
    public i(Context context, Looper looper, com.google.android.libraries.navigation.internal.kz.p pVar, com.google.android.libraries.navigation.internal.kv.q qVar, com.google.android.libraries.navigation.internal.kv.r rVar) {
        super(context, looper, 40, pVar, qVar, rVar);
    }

    @Override // com.google.android.libraries.navigation.internal.kz.k
    public final com.google.android.libraries.navigation.internal.ku.d[] J() {
        return am.f27721b;
    }

    @Override // com.google.android.libraries.navigation.internal.kz.ab, com.google.android.libraries.navigation.internal.kz.k, com.google.android.libraries.navigation.internal.kv.i
    public final int a() {
        return 11925000;
    }

    @Override // com.google.android.libraries.navigation.internal.kz.k
    protected final /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.clearcut.internal.IClearcutLoggerService");
        return iInterfaceQueryLocalInterface instanceof q ? (q) iInterfaceQueryLocalInterface : new p(iBinder);
    }

    @Override // com.google.android.libraries.navigation.internal.kz.k
    protected final String c() {
        return "com.google.android.gms.clearcut.internal.IClearcutLoggerService";
    }

    @Override // com.google.android.libraries.navigation.internal.kz.k
    protected final String d() {
        return "com.google.android.gms.clearcut.service.START";
    }
}
