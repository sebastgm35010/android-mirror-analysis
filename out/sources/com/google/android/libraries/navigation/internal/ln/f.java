package com.google.android.libraries.navigation.internal.ln;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends com.google.android.libraries.navigation.internal.la.a implements com.google.android.libraries.navigation.internal.kv.y {
    public static final Parcelable.Creator<f> CREATOR = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.libraries.navigation.internal.kv.ac f28439a;

    public f(com.google.android.libraries.navigation.internal.kv.ac acVar) {
        this.f28439a = acVar;
    }

    @Override // com.google.android.libraries.navigation.internal.kv.y
    public final com.google.android.libraries.navigation.internal.kv.ac a() {
        throw null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        com.google.android.libraries.navigation.internal.kv.ac acVar = this.f28439a;
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.q(parcel, 1, acVar, i7);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
