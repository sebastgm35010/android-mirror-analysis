package com.google.android.libraries.navigation.internal.kz;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class y implements Parcelable.Creator {
    static void a(x xVar, Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 1, xVar.f28236c);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 2, xVar.f28237d);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 3, xVar.f28238e);
        com.google.android.libraries.navigation.internal.la.d.r(parcel, 4, xVar.f28239f);
        com.google.android.libraries.navigation.internal.la.d.n(parcel, 5, xVar.f28240g);
        com.google.android.libraries.navigation.internal.la.d.u(parcel, 6, xVar.f28241h, i7);
        com.google.android.libraries.navigation.internal.la.d.j(parcel, 7, xVar.f28242i);
        com.google.android.libraries.navigation.internal.la.d.q(parcel, 8, xVar.f28243j, i7);
        com.google.android.libraries.navigation.internal.la.d.u(parcel, 10, xVar.f28244k, i7);
        com.google.android.libraries.navigation.internal.la.d.u(parcel, 11, xVar.f28245l, i7);
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 12, xVar.f28246m);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 13, xVar.f28247n);
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 14, xVar.f28248o);
        com.google.android.libraries.navigation.internal.la.d.r(parcel, 15, xVar.f28249p);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iG = com.google.android.libraries.navigation.internal.la.c.g(parcel);
        com.google.android.libraries.navigation.internal.kv.aa[] aaVarArr = x.f28234a;
        Bundle bundle = new Bundle();
        com.google.android.libraries.navigation.internal.ku.d[] dVarArr = x.f28235b;
        com.google.android.libraries.navigation.internal.ku.d[] dVarArr2 = dVarArr;
        String strN = null;
        IBinder iBinderJ = null;
        Account account = null;
        String strN2 = null;
        int iE = 0;
        int iE2 = 0;
        int iE3 = 0;
        boolean zS = false;
        int iE4 = 0;
        boolean zS2 = false;
        while (parcel.dataPosition() < iG) {
            int i7 = parcel.readInt();
            switch (com.google.android.libraries.navigation.internal.la.c.d(i7)) {
                case 1:
                    iE = com.google.android.libraries.navigation.internal.la.c.e(parcel, i7);
                    break;
                case 2:
                    iE2 = com.google.android.libraries.navigation.internal.la.c.e(parcel, i7);
                    break;
                case 3:
                    iE3 = com.google.android.libraries.navigation.internal.la.c.e(parcel, i7);
                    break;
                case 4:
                    strN = com.google.android.libraries.navigation.internal.la.c.n(parcel, i7);
                    break;
                case 5:
                    iBinderJ = com.google.android.libraries.navigation.internal.la.c.j(parcel, i7);
                    break;
                case 6:
                    aaVarArr = (com.google.android.libraries.navigation.internal.kv.aa[]) com.google.android.libraries.navigation.internal.la.c.v(parcel, i7, com.google.android.libraries.navigation.internal.kv.aa.CREATOR);
                    break;
                case 7:
                    bundle = com.google.android.libraries.navigation.internal.la.c.i(parcel, i7);
                    break;
                case 8:
                    account = (Account) com.google.android.libraries.navigation.internal.la.c.k(parcel, i7, Account.CREATOR);
                    break;
                case 9:
                default:
                    com.google.android.libraries.navigation.internal.la.c.r(parcel, i7);
                    break;
                case 10:
                    dVarArr = (com.google.android.libraries.navigation.internal.ku.d[]) com.google.android.libraries.navigation.internal.la.c.v(parcel, i7, com.google.android.libraries.navigation.internal.ku.d.CREATOR);
                    break;
                case 11:
                    dVarArr2 = (com.google.android.libraries.navigation.internal.ku.d[]) com.google.android.libraries.navigation.internal.la.c.v(parcel, i7, com.google.android.libraries.navigation.internal.ku.d.CREATOR);
                    break;
                case 12:
                    zS = com.google.android.libraries.navigation.internal.la.c.s(parcel, i7);
                    break;
                case 13:
                    iE4 = com.google.android.libraries.navigation.internal.la.c.e(parcel, i7);
                    break;
                case 14:
                    zS2 = com.google.android.libraries.navigation.internal.la.c.s(parcel, i7);
                    break;
                case 15:
                    strN2 = com.google.android.libraries.navigation.internal.la.c.n(parcel, i7);
                    break;
            }
        }
        com.google.android.libraries.navigation.internal.la.c.q(parcel, iG);
        return new x(iE, iE2, iE3, strN, iBinderJ, aaVarArr, bundle, account, dVarArr, dVarArr2, zS, iE4, zS2, strN2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new x[i7];
    }
}
