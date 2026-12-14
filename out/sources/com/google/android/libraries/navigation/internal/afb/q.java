package com.google.android.libraries.navigation.internal.afb;

import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
public class q extends t implements RandomAccess {
    private static final long serialVersionUID = -107070782945191929L;

    public q(gy gyVar, int i7, int i8) {
        super(gyVar, i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.afb.t, com.google.android.libraries.navigation.internal.afb.u
    /* JADX INFO: renamed from: l */
    public final gy subList(int i7, int i8) {
        E(i7);
        E(i8);
        if (i7 <= i8) {
            return new q(this, i7, i8);
        }
        throw new IllegalArgumentException(com.google.android.libraries.navigation.internal.b.b.k(i8, i7, "Start index (", ") is greater than end index (", ")"));
    }

    @Override // com.google.android.libraries.navigation.internal.afb.t, com.google.android.libraries.navigation.internal.afb.u, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i7, int i8) {
        return subList(i7, i8);
    }
}
