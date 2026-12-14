package com.google.android.libraries.navigation.internal.yc;

import java.util.Comparator;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes4.dex */
final class mo {
    public static boolean a(Comparator comparator, Iterable iterable) {
        Comparator comparator2;
        com.google.android.libraries.navigation.internal.ya.ar.q(comparator);
        com.google.android.libraries.navigation.internal.ya.ar.q(iterable);
        if (iterable instanceof SortedSet) {
            comparator2 = ((SortedSet) iterable).comparator();
            if (comparator2 == null) {
                comparator2 = lc.f40119a;
            }
        } else {
            if (!(iterable instanceof mn)) {
                return false;
            }
            comparator2 = ((mn) iterable).comparator();
        }
        return comparator.equals(comparator2);
    }
}
