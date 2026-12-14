package com.google.android.libraries.navigation.internal.afa;

import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
public class k extends n implements RandomAccess {
    private static final long serialVersionUID = -107070782945191929L;

    public k(er erVar, int i7, int i8) {
        super(erVar, i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.afa.n, com.google.android.libraries.navigation.internal.afa.o, com.google.android.libraries.navigation.internal.afa.er
    /* JADX INFO: renamed from: m */
    public final er subList(int i7, int i8) {
        F(i7);
        F(i8);
        if (i7 <= i8) {
            return new k(this, i7, i8);
        }
        throw new IllegalArgumentException(com.google.android.libraries.navigation.internal.b.b.k(i8, i7, "Start index (", ") is greater than end index (", ")"));
    }

    @Override // com.google.android.libraries.navigation.internal.afa.n, com.google.android.libraries.navigation.internal.afa.o, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i7, int i8) {
        return subList(i7, i8);
    }
}
