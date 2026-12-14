package com.google.android.libraries.navigation.internal.afc;

import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
public class af extends ai implements RandomAccess {
    private static final long serialVersionUID = -107070782945191929L;

    public af(la laVar, int i7, int i8) {
        super(laVar, i7, i8);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ai, com.google.android.libraries.navigation.internal.afc.aj
    /* JADX INFO: renamed from: c */
    public final la subList(int i7, int i8) {
        j(i7);
        j(i8);
        if (i7 <= i8) {
            return new af(this, i7, i8);
        }
        throw new IllegalArgumentException(com.google.android.libraries.navigation.internal.b.b.k(i8, i7, "Start index (", ") is greater than end index (", ")"));
    }

    @Override // com.google.android.libraries.navigation.internal.afc.ai, com.google.android.libraries.navigation.internal.afc.aj, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i7, int i8) {
        return subList(i7, i8);
    }
}
