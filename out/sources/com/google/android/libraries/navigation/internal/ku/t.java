package com.google.android.libraries.navigation.internal.ku;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class t extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<t> CREATOR = new u();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f27891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f27892c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f27893d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f27894e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Context f27895f;

    public t(String str, boolean z6, boolean z7, IBinder iBinder, boolean z8, boolean z9) {
        com.google.android.libraries.navigation.internal.lg.l jVar;
        this.f27890a = str;
        this.f27891b = z6;
        this.f27892c = z7;
        if (iBinder == null) {
            jVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
            jVar = iInterfaceQueryLocalInterface instanceof com.google.android.libraries.navigation.internal.lg.l ? (com.google.android.libraries.navigation.internal.lg.l) iInterfaceQueryLocalInterface : new com.google.android.libraries.navigation.internal.lg.j(iBinder);
        }
        this.f27895f = (Context) com.google.android.libraries.navigation.internal.lg.n.a(jVar);
        this.f27893d = z8;
        this.f27894e = z9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        String str = this.f27890a;
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.r(parcel, 1, str);
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 2, this.f27891b);
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 3, this.f27892c);
        com.google.android.libraries.navigation.internal.la.d.n(parcel, 4, new com.google.android.libraries.navigation.internal.lg.n(this.f27895f));
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 5, this.f27893d);
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 6, this.f27894e);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
