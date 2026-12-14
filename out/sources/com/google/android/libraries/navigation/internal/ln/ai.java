package com.google.android.libraries.navigation.internal.ln;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class ai extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<ai> CREATOR = new aj();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final IBinder f28421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final IBinder f28422c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final PendingIntent f28423d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final String f28424e;

    public ai(int i7, @Nullable IBinder iBinder, @Nullable IBinder iBinder2, @Nullable PendingIntent pendingIntent, @Nullable String str) {
        this.f28420a = i7;
        this.f28421b = iBinder;
        this.f28422c = iBinder2;
        this.f28423d = pendingIntent;
        this.f28424e = str;
    }

    public static ai a(@Nullable IInterface iInterface, com.google.android.libraries.navigation.internal.lm.s sVar, String str) {
        return new ai(2, iInterface != null ? iInterface.asBinder() : null, sVar.asBinder(), null, str);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int i8 = this.f28420a;
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 1, i8);
        com.google.android.libraries.navigation.internal.la.d.n(parcel, 2, this.f28421b);
        com.google.android.libraries.navigation.internal.la.d.n(parcel, 3, this.f28422c);
        com.google.android.libraries.navigation.internal.la.d.q(parcel, 4, this.f28423d, i7);
        com.google.android.libraries.navigation.internal.la.d.r(parcel, 6, this.f28424e);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
