package com.google.android.libraries.navigation.internal.lx;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class x extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<x> CREATOR = new y();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f28634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f28635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f28636d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f28637e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f28638f;

    @VisibleForTesting
    public x(int i7, boolean z6, List list, int i8, String str, boolean z7) {
        ArrayList arrayList = new ArrayList();
        this.f28635c = arrayList;
        this.f28633a = i7;
        this.f28634b = z6;
        if (list != null) {
            arrayList.addAll(list);
        }
        this.f28636d = i8;
        this.f28637e = str;
        this.f28638f = z7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 2, this.f28633a);
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 3, this.f28634b);
        com.google.android.libraries.navigation.internal.la.d.t(parcel, 4, this.f28635c);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 5, this.f28636d);
        com.google.android.libraries.navigation.internal.la.d.r(parcel, 6, this.f28637e);
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 7, this.f28638f);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
