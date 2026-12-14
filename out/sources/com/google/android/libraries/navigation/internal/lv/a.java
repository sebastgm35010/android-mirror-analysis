package com.google.android.libraries.navigation.internal.lv;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.kv.ac;
import com.google.android.libraries.navigation.internal.kv.y;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends com.google.android.libraries.navigation.internal.la.a implements y {
    public static final Parcelable.Creator<a> CREATOR = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f28555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f28556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public Intent f28557c;

    public a(int i7, int i8, @Nullable Intent intent) {
        this.f28555a = i7;
        this.f28556b = i8;
        this.f28557c = intent;
    }

    @Override // com.google.android.libraries.navigation.internal.kv.y
    public final ac a() {
        throw null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 1, this.f28555a);
        com.google.android.libraries.navigation.internal.la.d.h(parcel, 2, this.f28556b);
        com.google.android.libraries.navigation.internal.la.d.q(parcel, 3, this.f28557c, i7);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }

    public a() {
        this(2, 0, null);
    }
}
