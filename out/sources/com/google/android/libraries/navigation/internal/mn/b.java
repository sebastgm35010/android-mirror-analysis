package com.google.android.libraries.navigation.internal.mn;

import com.google.android.libraries.navigation.internal.mk.bw;
import com.google.android.libraries.navigation.internal.mk.cs;
import com.google.android.libraries.navigation.internal.ya.ak;
import com.google.android.libraries.navigation.internal.ya.al;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends a {
    public b(String str, Throwable th) {
        super(str, th);
    }

    public static b a(Exception exc, bw bwVar, cs csVar) {
        ak akVarB = al.b(bwVar);
        akVarB.g("property", bwVar);
        akVarB.g("viewModel", csVar);
        return new b(akVarB.toString(), exc);
    }
}
