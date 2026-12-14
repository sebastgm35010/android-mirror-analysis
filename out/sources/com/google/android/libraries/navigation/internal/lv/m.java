package com.google.android.libraries.navigation.internal.lv;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.kz.bd;

/* JADX INFO: loaded from: classes4.dex */
public final class m extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<m> CREATOR = new n();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f28566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.ku.a f28567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final bd f28568c;

    public m(int i7, com.google.android.libraries.navigation.internal.ku.a aVar, @Nullable bd bdVar) {
        this.f28566a = i7;
        this.f28567b = aVar;
        this.f28568c = bdVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 1, this.f28566a);
        com.google.android.libraries.navigation.internal.la.d.q(parcel, 2, this.f28567b, i7);
        com.google.android.libraries.navigation.internal.la.d.q(parcel, 3, this.f28568c, i7);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
