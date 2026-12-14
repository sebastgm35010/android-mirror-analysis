package com.google.android.libraries.navigation.internal.lx;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.libraries.navigation.internal.kz.az;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends com.google.android.libraries.navigation.internal.la.a {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f28604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f28605c;

    public b(String str, byte[] bArr, @Nullable List list) {
        this.f28603a = str;
        this.f28604b = bArr;
        this.f28605c = list == null ? new ArrayList(0) : new ArrayList(list);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return az.a(this.f28603a, bVar.f28603a) && az.a(this.f28604b, bVar.f28604b) && az.a(this.f28605c, bVar.f28605c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f28603a, this.f28604b, this.f28605c});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        String str = this.f28603a;
        int iA = com.google.android.libraries.navigation.internal.la.d.a(parcel);
        com.google.android.libraries.navigation.internal.la.d.r(parcel, 1, str);
        com.google.android.libraries.navigation.internal.la.d.k(parcel, 2, this.f28604b);
        ArrayList arrayList = new ArrayList(this.f28605c);
        int iB = com.google.android.libraries.navigation.internal.la.d.b(parcel, 3);
        int size = arrayList.size();
        parcel.writeInt(size);
        for (int i8 = 0; i8 < size; i8++) {
            parcel.writeInt(((Integer) arrayList.get(i8)).intValue());
        }
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iB);
        com.google.android.libraries.navigation.internal.la.d.c(parcel, iA);
    }
}
