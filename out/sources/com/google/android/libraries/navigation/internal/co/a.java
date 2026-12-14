package com.google.android.libraries.navigation.internal.co;

import androidx.exifinterface.media.ExifInterface;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.android.libraries.navigation.internal.acv.al;
import com.google.android.libraries.navigation.internal.ya.bj;
import com.google.android.libraries.navigation.internal.yc.er;
import com.google.android.libraries.navigation.internal.yc.ez;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    static {
        bj.e(",");
        er.r(",", MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        ez.l("N", 1, ExifInterface.LATITUDE_SOUTH, -1);
        ez.l(ExifInterface.LONGITUDE_EAST, 1, ExifInterface.LONGITUDE_WEST, -1);
    }

    public static String a(al alVar) {
        if (alVar == null) {
            return null;
        }
        int iOrdinal = alVar.ordinal();
        if (iOrdinal == 1) {
            return "b";
        }
        if (iOrdinal == 2) {
            return "w";
        }
        if (iOrdinal == 3) {
            return "r";
        }
        if (iOrdinal != 5) {
            return iOrdinal != 7 ? "d" : "x";
        }
        return "l";
    }
}
