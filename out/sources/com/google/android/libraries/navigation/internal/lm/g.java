package com.google.android.libraries.navigation.internal.lm;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class g implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iG = com.google.android.libraries.navigation.internal.la.c.g(parcel);
        float fC = 0.0f;
        float fC2 = 0.0f;
        float fC3 = 0.0f;
        float fC4 = 0.0f;
        byte bA = 0;
        long jH = 0;
        while (true) {
            float[] fArr = null;
            while (true) {
                if (parcel.dataPosition() >= iG) {
                    com.google.android.libraries.navigation.internal.la.c.q(parcel, iG);
                    return new f(fArr, fC, fC2, jH, bA, fC3, fC4);
                }
                int i7 = parcel.readInt();
                int iD = com.google.android.libraries.navigation.internal.la.c.d(i7);
                if (iD != 1) {
                    switch (iD) {
                        case 4:
                            fC = com.google.android.libraries.navigation.internal.la.c.c(parcel, i7);
                            break;
                        case 5:
                            fC2 = com.google.android.libraries.navigation.internal.la.c.c(parcel, i7);
                            break;
                        case 6:
                            jH = com.google.android.libraries.navigation.internal.la.c.h(parcel, i7);
                            break;
                        case 7:
                            bA = com.google.android.libraries.navigation.internal.la.c.a(parcel, i7);
                            break;
                        case 8:
                            fC3 = com.google.android.libraries.navigation.internal.la.c.c(parcel, i7);
                            break;
                        case 9:
                            fC4 = com.google.android.libraries.navigation.internal.la.c.c(parcel, i7);
                            break;
                        default:
                            com.google.android.libraries.navigation.internal.la.c.r(parcel, i7);
                            break;
                    }
                } else {
                    int iF = com.google.android.libraries.navigation.internal.la.c.f(parcel, i7);
                    int iDataPosition = parcel.dataPosition();
                    if (iF == 0) {
                        break;
                    }
                    float[] fArrCreateFloatArray = parcel.createFloatArray();
                    parcel.setDataPosition(iDataPosition + iF);
                    fArr = fArrCreateFloatArray;
                }
            }
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new f[i7];
    }
}
