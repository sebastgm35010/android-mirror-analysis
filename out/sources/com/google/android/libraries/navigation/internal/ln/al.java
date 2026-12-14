package com.google.android.libraries.navigation.internal.ln;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class al implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iG = com.google.android.libraries.navigation.internal.la.c.g(parcel);
        long jH = Long.MAX_VALUE;
        boolean zS = false;
        boolean zS2 = false;
        boolean zS3 = false;
        boolean zS4 = false;
        com.google.android.libraries.navigation.internal.lm.z zVar = null;
        ArrayList arrayListP = null;
        while (parcel.dataPosition() < iG) {
            int i7 = parcel.readInt();
            int iD = com.google.android.libraries.navigation.internal.la.c.d(i7);
            if (iD == 1) {
                zVar = (com.google.android.libraries.navigation.internal.lm.z) com.google.android.libraries.navigation.internal.la.c.k(parcel, i7, com.google.android.libraries.navigation.internal.lm.z.CREATOR);
            } else if (iD == 5) {
                arrayListP = com.google.android.libraries.navigation.internal.la.c.p(parcel, i7, com.google.android.libraries.navigation.internal.kz.l.CREATOR);
            } else if (iD == 8) {
                zS = com.google.android.libraries.navigation.internal.la.c.s(parcel, i7);
            } else if (iD != 9) {
                switch (iD) {
                    case 11:
                        zS3 = com.google.android.libraries.navigation.internal.la.c.s(parcel, i7);
                        break;
                    case 12:
                        zS4 = com.google.android.libraries.navigation.internal.la.c.s(parcel, i7);
                        break;
                    case 13:
                        com.google.android.libraries.navigation.internal.la.c.n(parcel, i7);
                        break;
                    case 14:
                        jH = com.google.android.libraries.navigation.internal.la.c.h(parcel, i7);
                        break;
                    default:
                        com.google.android.libraries.navigation.internal.la.c.r(parcel, i7);
                        break;
                }
            } else {
                zS2 = com.google.android.libraries.navigation.internal.la.c.s(parcel, i7);
            }
        }
        com.google.android.libraries.navigation.internal.la.c.q(parcel, iG);
        return new ak(zVar, arrayListP, zS, zS2, zS3, zS4, jH);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new ak[i7];
    }
}
