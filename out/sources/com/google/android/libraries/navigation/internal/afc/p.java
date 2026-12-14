package com.google.android.libraries.navigation.internal.afc;

import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
public class p extends s implements RandomAccess {
    private static final long serialVersionUID = -107070782945191929L;

    public p(gu guVar, int i7, int i8) {
        super(guVar, i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.s, com.google.android.libraries.navigation.internal.afc.t
    /* JADX INFO: renamed from: a */
    public final gu subList(int i7, int i8) {
        k(i7);
        k(i8);
        if (i7 <= i8) {
            return new p(this, i7, i8);
        }
        throw new IllegalArgumentException(com.google.android.libraries.navigation.internal.b.b.k(i8, i7, "Start index (", ") is greater than end index (", ")"));
    }

    @Override // com.google.android.libraries.navigation.internal.afc.s, com.google.android.libraries.navigation.internal.afc.t, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i7, int i8) {
        return subList(i7, i8);
    }
}
