package com.google.android.libraries.navigation.internal.lv;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.kv.ac;
import com.google.android.libraries.navigation.internal.kv.y;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends com.google.android.libraries.navigation.internal.la.a implements y {
    public static final Parcelable.Creator<h> CREATOR = new i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f28558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f28559b;

    public h(List list, @Nullable String str) {
        this.f28558a = list;
        this.f28559b = str;
    }

    @Override // com.google.android.libraries.navigation.internal.kv.y
    public final ac a() {
        throw null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        List list = this.f28558a;
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.t(parcel, 1, list);
        com.google.android.libraries.navigation.internal.la.d.r(parcel, 2, this.f28559b);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
