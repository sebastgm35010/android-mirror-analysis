package com.google.android.libraries.navigation.internal.ael;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public static int a(int i7) {
        if (i7 < 3) {
            return i7 + 1;
        }
        if (i7 < 1073741824) {
            return (int) ((i7 / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static LinkedHashMap b(int i7) {
        return new LinkedHashMap(a(i7));
    }

    public static List c(int i7) {
        return i7 == 0 ? Collections.emptyList() : new ArrayList(i7);
    }
}
