package com.google.android.libraries.navigation.internal.kz;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class r extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<r> CREATOR = new s();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Bundle f28222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    com.google.android.libraries.navigation.internal.ku.d[] f28223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f28224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public t f28225d;

    public r() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.j(parcel, 1, this.f28222a);
        com.google.android.libraries.navigation.internal.la.d.u(parcel, 2, this.f28223b, i7);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 3, this.f28224c);
        com.google.android.libraries.navigation.internal.la.d.q(parcel, 4, this.f28225d, i7);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }

    public r(Bundle bundle, com.google.android.libraries.navigation.internal.ku.d[] dVarArr, int i7, @Nullable t tVar) {
        this.f28222a = bundle;
        this.f28223b = dVarArr;
        this.f28224c = i7;
        this.f28225d = tVar;
    }
}
