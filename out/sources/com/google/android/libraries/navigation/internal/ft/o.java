package com.google.android.libraries.navigation.internal.ft;

import com.google.android.libraries.navigation.internal.bs.al;

/* JADX INFO: loaded from: classes4.dex */
public final class o {
    public static double a(al alVar, double d7) {
        int iRound = (int) Math.round(Math.ceil(d7));
        double dB = alVar.b(iRound - 1);
        double dB2 = alVar.b(iRound);
        return dB2 + ((dB - dB2) * (((double) iRound) - d7));
    }
}
