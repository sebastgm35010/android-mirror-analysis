package com.google.android.libraries.navigation.internal.ku;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.libraries.navigation.internal.kz.am;
import com.google.android.libraries.navigation.internal.kz.ao;

/* JADX INFO: loaded from: classes4.dex */
public final class x extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<x> CREATOR = new y();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f27901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f27902c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final o f27903d;

    public x(String str, o oVar, boolean z6, boolean z7) {
        this.f27900a = str;
        this.f27903d = oVar;
        this.f27901b = z6;
        this.f27902c = z7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        String str = this.f27900a;
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.r(parcel, 1, str);
        o oVar = this.f27903d;
        if (oVar == null) {
            oVar = null;
        }
        com.google.android.libraries.navigation.internal.la.d.n(parcel, 2, oVar);
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 3, this.f27901b);
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 4, this.f27902c);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }

    public x(String str, IBinder iBinder, boolean z6, boolean z7) {
        this.f27900a = str;
        p pVar = null;
        if (iBinder != null) {
            try {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ICertData");
                com.google.android.libraries.navigation.internal.lg.l lVarC = (iInterfaceQueryLocalInterface instanceof ao ? (ao) iInterfaceQueryLocalInterface : new am(iBinder)).c();
                byte[] bArr = lVarC == null ? null : (byte[]) com.google.android.libraries.navigation.internal.lg.n.a(lVarC);
                if (bArr != null) {
                    pVar = new p(bArr);
                }
            } catch (RemoteException unused) {
            }
        }
        this.f27903d = pVar;
        this.f27901b = z6;
        this.f27902c = z7;
    }
}
