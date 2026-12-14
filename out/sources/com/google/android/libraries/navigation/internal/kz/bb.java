package com.google.android.libraries.navigation.internal.kz;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class bb extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<bb> CREATOR = new bc();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f28147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Account f28148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f28149c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final com.google.android.libraries.navigation.internal.ko.a f28150d;

    public bb(int i7, Account account, int i8, @Nullable com.google.android.libraries.navigation.internal.ko.a aVar) {
        this.f28147a = i7;
        this.f28148b = account;
        this.f28149c = i8;
        this.f28150d = aVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 1, this.f28147a);
        com.google.android.libraries.navigation.internal.la.d.q(parcel, 2, this.f28148b, i7);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 3, this.f28149c);
        com.google.android.libraries.navigation.internal.la.d.q(parcel, 4, this.f28150d, i7);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
