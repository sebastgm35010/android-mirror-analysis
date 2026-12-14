package com.google.android.libraries.navigation.internal.ln;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<d> CREATOR = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f28435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    final b f28436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    final com.google.android.libraries.navigation.internal.lm.p f28437c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    final j f28438d;

    public d(int i7, @Nullable b bVar, IBinder iBinder, @Nullable IBinder iBinder2) {
        com.google.android.libraries.navigation.internal.lm.p nVar;
        this.f28435a = i7;
        this.f28436b = bVar;
        j hVar = null;
        if (iBinder == null) {
            nVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.IDeviceOrientationListener");
            nVar = iInterfaceQueryLocalInterface instanceof com.google.android.libraries.navigation.internal.lm.p ? (com.google.android.libraries.navigation.internal.lm.p) iInterfaceQueryLocalInterface : new com.google.android.libraries.navigation.internal.lm.n(iBinder);
        }
        this.f28437c = nVar;
        if (iBinder2 != null) {
            IInterface iInterfaceQueryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            hVar = iInterfaceQueryLocalInterface2 instanceof j ? (j) iInterfaceQueryLocalInterface2 : new h(iBinder2);
        }
        this.f28438d = hVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 1, this.f28435a);
        com.google.android.libraries.navigation.internal.la.d.q(parcel, 2, this.f28436b, i7);
        com.google.android.libraries.navigation.internal.lm.p pVar = this.f28437c;
        com.google.android.libraries.navigation.internal.la.d.n(parcel, 3, pVar == null ? null : pVar.asBinder());
        j jVar = this.f28438d;
        com.google.android.libraries.navigation.internal.la.d.n(parcel, 4, jVar != null ? jVar.asBinder() : null);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
