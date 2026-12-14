package com.google.android.libraries.navigation.internal.kx;

import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iG = com.google.android.libraries.navigation.internal.la.c.g(parcel);
        int i7 = 0;
        String[] strArrW = null;
        CursorWindow[] cursorWindowArr = null;
        Bundle bundleI = null;
        int iE = 0;
        int iE2 = 0;
        while (parcel.dataPosition() < iG) {
            int i8 = parcel.readInt();
            int iD = com.google.android.libraries.navigation.internal.la.c.d(i8);
            if (iD == 1) {
                strArrW = com.google.android.libraries.navigation.internal.la.c.w(parcel, i8);
            } else if (iD == 2) {
                cursorWindowArr = (CursorWindow[]) com.google.android.libraries.navigation.internal.la.c.v(parcel, i8, CursorWindow.CREATOR);
            } else if (iD == 3) {
                iE2 = com.google.android.libraries.navigation.internal.la.c.e(parcel, i8);
            } else if (iD == 4) {
                bundleI = com.google.android.libraries.navigation.internal.la.c.i(parcel, i8);
            } else if (iD != 1000) {
                com.google.android.libraries.navigation.internal.la.c.r(parcel, i8);
            } else {
                iE = com.google.android.libraries.navigation.internal.la.c.e(parcel, i8);
            }
        }
        com.google.android.libraries.navigation.internal.la.c.q(parcel, iG);
        b bVar = new b(iE, strArrW, cursorWindowArr, iE2, bundleI);
        bVar.f28083c = new Bundle();
        int i9 = 0;
        while (true) {
            String[] strArr = bVar.f28082b;
            if (i9 >= strArr.length) {
                break;
            }
            bVar.f28083c.putInt(strArr[i9], i9);
            i9++;
        }
        bVar.f28087g = new int[bVar.f28084d.length];
        int numRows = 0;
        while (true) {
            CursorWindow[] cursorWindowArr2 = bVar.f28084d;
            if (i7 >= cursorWindowArr2.length) {
                return bVar;
            }
            bVar.f28087g[i7] = numRows;
            numRows += bVar.f28084d[i7].getNumRows() - (numRows - cursorWindowArr2[i7].getStartPosition());
            i7++;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new b[i7];
    }
}
