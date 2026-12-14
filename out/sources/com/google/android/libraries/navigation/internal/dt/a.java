package com.google.android.libraries.navigation.internal.dt;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.navigation.internal.abb.kz;
import com.google.android.libraries.navigation.internal.adh.ar;
import com.google.android.libraries.navigation.internal.adh.bi;
import com.google.android.libraries.navigation.internal.adh.cc;
import com.google.android.libraries.navigation.internal.adh.di;
import com.google.android.libraries.navigation.internal.du.d;

/* JADX INFO: loaded from: classes4.dex */
final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        byte[] bArrCreateByteArray;
        com.google.android.libraries.navigation.internal.du.b bVar = null;
        if (parcel.dataAvail() != 0 && (bArrCreateByteArray = parcel.createByteArray()) != null) {
            try {
                com.google.android.libraries.navigation.internal.du.b bVar2 = com.google.android.libraries.navigation.internal.du.b.f23144a;
                int length = bArrCreateByteArray.length;
                ar arVar = ar.f15069a;
                di diVar = di.f15213a;
                bi biVarV = bi.v(bVar2, bArrCreateByteArray, 0, length, ar.f15069a);
                bi.I(biVarV);
                bVar = (com.google.android.libraries.navigation.internal.du.b) biVarV;
            } catch (cc unused) {
            }
        }
        if (bVar == null) {
            bVar = com.google.android.libraries.navigation.internal.du.b.f23144a;
        }
        int iA = d.a(bVar.f23147c);
        if (iA == 0) {
            iA = d.f23151a;
        }
        kz kzVar = bVar.f23148d;
        if (kzVar == null) {
            kzVar = kz.f9280a;
        }
        if ((kzVar.f9282b & 1) != 0 && iA == d.f23151a) {
            iA = d.f23152b;
        }
        kz kzVar2 = bVar.f23148d;
        if (kzVar2 == null) {
            kzVar2 = kz.f9280a;
        }
        return new b(iA, kzVar2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new b[i7];
    }
}
