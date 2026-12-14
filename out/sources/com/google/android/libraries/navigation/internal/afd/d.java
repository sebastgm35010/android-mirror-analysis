package com.google.android.libraries.navigation.internal.afd;

import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
public class d extends g implements RandomAccess {
    private static final long serialVersionUID = -107070782945191929L;

    public d(am amVar, int i7, int i8) {
        super(amVar, i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.afd.g, com.google.android.libraries.navigation.internal.afd.h
    /* JADX INFO: renamed from: j */
    public final am subList(int i7, int i8) {
        C(i7);
        C(i8);
        if (i7 <= i8) {
            return new d(this, i7, i8);
        }
        throw new IllegalArgumentException(com.google.android.libraries.navigation.internal.b.b.k(i8, i7, "Start index (", ") is greater than end index (", ")"));
    }

    @Override // com.google.android.libraries.navigation.internal.afd.g, com.google.android.libraries.navigation.internal.afd.h, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i7, int i8) {
        return subList(i7, i8);
    }
}
