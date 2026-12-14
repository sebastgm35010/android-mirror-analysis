package com.google.android.libraries.navigation.internal.qy;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static int a(int i7, List list) {
        int iBinarySearch = Collections.binarySearch(list, Integer.valueOf(i7));
        return iBinarySearch < 0 ? Math.abs(iBinarySearch + 1) - 1 : iBinarySearch;
    }
}
