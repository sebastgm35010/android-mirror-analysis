package com.google.android.libraries.navigation.internal.afb;

import java.util.function.LongPredicate;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ge {
    @Deprecated
    public static boolean a(gf gfVar, final Predicate predicate) {
        return gfVar.i(predicate instanceof LongPredicate ? (LongPredicate) predicate : new LongPredicate() { // from class: com.google.android.libraries.navigation.internal.afb.gc
            @Override // java.util.function.LongPredicate
            public final boolean test(long j7) {
                return predicate.test(Long.valueOf(j7));
            }
        });
    }
}
