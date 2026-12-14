package com.google.android.libraries.navigation.internal.ln;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import androidx.collection.SimpleArrayMap;
import com.google.android.libraries.navigation.internal.kw.au;

/* JADX INFO: loaded from: classes4.dex */
public final class ah extends com.google.android.libraries.navigation.internal.kz.ab {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final SimpleArrayMap f28417t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final SimpleArrayMap f28418u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final SimpleArrayMap f28419v;

    public ah(Context context, Looper looper, com.google.android.libraries.navigation.internal.kz.p pVar, com.google.android.libraries.navigation.internal.kw.r rVar, au auVar) {
        super(context, looper, 23, pVar, rVar, auVar);
        this.f28419v = new SimpleArrayMap();
        this.f28417t = new SimpleArrayMap();
        this.f28418u = new SimpleArrayMap();
        new SimpleArrayMap();
    }

    @Override // com.google.android.libraries.navigation.internal.kz.k
    public final boolean A() {
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.kz.k
    public final void E() {
        synchronized (this.f28419v) {
            this.f28419v.clear();
        }
        synchronized (this.f28417t) {
            this.f28417t.clear();
        }
        synchronized (this.f28418u) {
            this.f28418u.clear();
        }
    }

    public final boolean G(com.google.android.libraries.navigation.internal.ku.d dVar) {
        com.google.android.libraries.navigation.internal.ku.d dVar2;
        com.google.android.libraries.navigation.internal.ku.d[] dVarArrO = o();
        if (dVarArrO != null) {
            int i7 = 0;
            while (true) {
                if (i7 >= dVarArrO.length) {
                    dVar2 = null;
                    break;
                }
                dVar2 = dVarArrO[i7];
                if (dVar.f27865a.equals(dVar2.f27865a)) {
                    break;
                }
                i7++;
            }
            if (dVar2 != null && dVar2.a() >= dVar.a()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.kz.k
    public final com.google.android.libraries.navigation.internal.ku.d[] J() {
        return com.google.android.libraries.navigation.internal.lm.l.f28375p;
    }

    @Override // com.google.android.libraries.navigation.internal.kz.ab, com.google.android.libraries.navigation.internal.kz.k, com.google.android.libraries.navigation.internal.kv.i
    public final int a() {
        return 11717000;
    }

    @Override // com.google.android.libraries.navigation.internal.kz.k
    protected final /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return iInterfaceQueryLocalInterface instanceof l ? (l) iInterfaceQueryLocalInterface : new k(iBinder);
    }

    @Override // com.google.android.libraries.navigation.internal.kz.k
    protected final String c() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // com.google.android.libraries.navigation.internal.kz.k
    protected final String d() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }
}
