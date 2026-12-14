package com.google.android.libraries.navigation.internal.afa;

import java.util.function.IntPredicate;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class dn {
    @Deprecated
    public static boolean a(Cdo cdo, final Predicate predicate) {
        return cdo.j(predicate instanceof IntPredicate ? (IntPredicate) predicate : new IntPredicate() { // from class: com.google.android.libraries.navigation.internal.afa.dl
            @Override // java.util.function.IntPredicate
            public final boolean test(int i7) {
                return predicate.test(Integer.valueOf(i7));
            }
        });
    }
}
