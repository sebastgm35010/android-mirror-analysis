package com.google.android.libraries.navigation.internal.ln;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class am extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<am> CREATOR = new an();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final ak f28427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final PendingIntent f28428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final String f28429d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private final com.google.android.libraries.navigation.internal.lm.u f28430e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private final com.google.android.libraries.navigation.internal.lm.s f28431f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private final j f28432g;

    public am(int i7, @Nullable ak akVar, @Nullable IBinder iBinder, @Nullable IBinder iBinder2, @Nullable PendingIntent pendingIntent, @Nullable IBinder iBinder3, @Nullable String str) {
        com.google.android.libraries.navigation.internal.lm.u tVar;
        com.google.android.libraries.navigation.internal.lm.s qVar;
        this.f28426a = i7;
        this.f28427b = akVar;
        j hVar = null;
        if (iBinder != null) {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.ILocationListener");
            tVar = iInterfaceQueryLocalInterface instanceof com.google.android.libraries.navigation.internal.lm.u ? (com.google.android.libraries.navigation.internal.lm.u) iInterfaceQueryLocalInterface : new com.google.android.libraries.navigation.internal.lm.t(iBinder);
        } else {
            tVar = null;
        }
        this.f28430e = tVar;
        this.f28428c = pendingIntent;
        if (iBinder2 != null) {
            IInterface iInterfaceQueryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
            qVar = iInterfaceQueryLocalInterface2 instanceof com.google.android.libraries.navigation.internal.lm.s ? (com.google.android.libraries.navigation.internal.lm.s) iInterfaceQueryLocalInterface2 : new com.google.android.libraries.navigation.internal.lm.q(iBinder2);
        } else {
            qVar = null;
        }
        this.f28431f = qVar;
        if (iBinder3 != null) {
            IInterface iInterfaceQueryLocalInterface3 = iBinder3.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            hVar = iInterfaceQueryLocalInterface3 instanceof j ? (j) iInterfaceQueryLocalInterface3 : new h(iBinder3);
        }
        this.f28432g = hVar;
        this.f28429d = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int i8 = this.f28426a;
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 1, i8);
        com.google.android.libraries.navigation.internal.la.d.q(parcel, 2, this.f28427b, i7);
        com.google.android.libraries.navigation.internal.lm.u uVar = this.f28430e;
        com.google.android.libraries.navigation.internal.la.d.n(parcel, 3, uVar == null ? null : uVar.asBinder());
        com.google.android.libraries.navigation.internal.la.d.q(parcel, 4, this.f28428c, i7);
        com.google.android.libraries.navigation.internal.lm.s sVar = this.f28431f;
        com.google.android.libraries.navigation.internal.la.d.n(parcel, 5, sVar == null ? null : sVar.asBinder());
        j jVar = this.f28432g;
        com.google.android.libraries.navigation.internal.la.d.n(parcel, 6, jVar != null ? jVar.asBinder() : null);
        com.google.android.libraries.navigation.internal.la.d.r(parcel, 8, this.f28429d);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
