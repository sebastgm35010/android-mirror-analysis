package com.google.android.libraries.navigation.internal.aex;

import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
public class c extends f implements RandomAccess {
    private static final long serialVersionUID = -107070782945191929L;

    public c(an anVar, int i7, int i8) {
        super(anVar, i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.aex.f, com.google.android.libraries.navigation.internal.aex.h
    /* JADX INFO: renamed from: k */
    public final an subList(int i7, int i8) {
        D(i7);
        D(i8);
        if (i7 <= i8) {
            return new c(this, i7, i8);
        }
        throw new IllegalArgumentException(com.google.android.libraries.navigation.internal.b.b.k(i8, i7, "Start index (", ") is greater than end index (", ")"));
    }

    @Override // com.google.android.libraries.navigation.internal.aex.f, com.google.android.libraries.navigation.internal.aex.h, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i7, int i8) {
        return subList(i7, i8);
    }
}
