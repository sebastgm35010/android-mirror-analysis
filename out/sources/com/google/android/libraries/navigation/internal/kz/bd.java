package com.google.android.libraries.navigation.internal.kz;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class bd extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<bd> CREATOR = new be();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f28151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    final IBinder f28152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ku.a f28153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f28154d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f28155e;

    public bd(int i7, @Nullable IBinder iBinder, com.google.android.libraries.navigation.internal.ku.a aVar, boolean z6, boolean z7) {
        this.f28151a = i7;
        this.f28152b = iBinder;
        this.f28153c = aVar;
        this.f28154d = z6;
        this.f28155e = z7;
    }

    @Nullable
    public final al a() {
        IBinder iBinder = this.f28152b;
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
        return iInterfaceQueryLocalInterface instanceof al ? (al) iInterfaceQueryLocalInterface : new ak(iBinder);
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bd)) {
            return false;
        }
        bd bdVar = (bd) obj;
        return this.f28153c.equals(bdVar.f28153c) && az.a(a(), bdVar.a());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 1, this.f28151a);
        com.google.android.libraries.navigation.internal.la.d.n(parcel, 2, this.f28152b);
        com.google.android.libraries.navigation.internal.la.d.q(parcel, 3, this.f28153c, i7);
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 4, this.f28154d);
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 5, this.f28155e);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
