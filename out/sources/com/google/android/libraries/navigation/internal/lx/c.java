package com.google.android.libraries.navigation.internal.lx;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.kz.az;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<c> CREATOR;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f28606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f28607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f28608c;

    static {
        new c(null, false, false);
        CREATOR = new d();
    }

    public c(@Nullable List list, boolean z6, boolean z7) {
        this.f28608c = list == null ? new ArrayList(0) : new ArrayList(list);
        this.f28606a = z6;
        this.f28607b = z7;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return az.a(this.f28608c, cVar.f28608c) && az.a(Boolean.valueOf(this.f28606a), Boolean.valueOf(cVar.f28606a));
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f28608c, Boolean.valueOf(this.f28606a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.v(parcel, 1, new ArrayList(this.f28608c));
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 2, this.f28606a);
        com.google.android.libraries.navigation.internal.la.d.d(parcel, 3, this.f28607b);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
