package com.google.android.libraries.navigation.internal.lt;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.libraries.navigation.internal.kv.q;
import com.google.android.libraries.navigation.internal.kv.r;
import com.google.android.libraries.navigation.internal.kz.ab;
import com.google.android.libraries.navigation.internal.kz.p;
import com.google.android.libraries.navigation.internal.ls.n;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends ab {
    public i(Context context, Looper looper, p pVar, q qVar, r rVar) {
        super(context, looper, 51, pVar, qVar, rVar);
    }

    @Override // com.google.android.libraries.navigation.internal.kz.k
    public final com.google.android.libraries.navigation.internal.ku.d[] J() {
        return n.f28518i;
    }

    @Override // com.google.android.libraries.navigation.internal.kz.ab, com.google.android.libraries.navigation.internal.kz.k, com.google.android.libraries.navigation.internal.kv.i
    public final int a() {
        return 9410000;
    }

    @Override // com.google.android.libraries.navigation.internal.kz.k
    protected final /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.phenotype.internal.IPhenotypeService");
        return iInterfaceQueryLocalInterface instanceof h ? (h) iInterfaceQueryLocalInterface : new g(iBinder);
    }

    @Override // com.google.android.libraries.navigation.internal.kz.k
    protected final String c() {
        return "com.google.android.gms.phenotype.internal.IPhenotypeService";
    }

    @Override // com.google.android.libraries.navigation.internal.kz.k
    protected final String d() {
        return "com.google.android.gms.phenotype.service.START";
    }
}
